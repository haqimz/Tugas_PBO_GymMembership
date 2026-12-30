/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servlet;

/**
 *
 * @author Safira
 */
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import model.Member;
import repository.MemberRepository;
import service.MembershipService;

@WebServlet("/membership")
public class MembershipServlet extends HttpServlet {
    private MemberRepository getRepo() {
        MemberRepository repo = (MemberRepository) getServletContext().getAttribute("memberRepository");
        if (repo == null) {
            repo = new MemberRepository();
            getServletContext().setAttribute("memberRepository", repo);
        }
        return repo;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("members", getRepo().findAllMembers());
        req.getRequestDispatcher("/WEB-INF/views/membership/register.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        MembershipService service = new MembershipService(getRepo());

        try {
            if ("renew".equals(action)) {
                String memberId = req.getParameter("memberId");
                int months = parseInt(req.getParameter("months"), 1);
                Member m = service.renewMembership(memberId, months);
                if (m == null) throw new IllegalArgumentException("Member tidak ditemukan.");
                req.setAttribute("successMessage", "Keanggotaan " + m.getId() + " berhasil diperpanjang.");
                req.setAttribute("member", m);
            } else if ("upgrade".equals(action)) {
                String memberId = req.getParameter("memberId");
                String targetPlan = req.getParameter("targetPlan");
                double discount = parseDouble(req.getParameter("discountPct"), 15.0);
                Member m = service.upgradePlan(memberId, targetPlan, discount);
                if (m == null) throw new IllegalArgumentException("Member tidak ditemukan.");
                req.setAttribute("successMessage", "Paket " + m.getId() + " berhasil di-upgrade ke " + targetPlan + ".");
                req.setAttribute("member", m);
            } else {
                Member m = service.registerMembership(
                        req.getParameter("fullName"),
                        req.getParameter("username"),
                        req.getParameter("email"),
                        req.getParameter("phoneNumber"),
                        req.getParameter("planType"),
                        parseInt(req.getParameter("months"), 1),
                        parseDouble(req.getParameter("discountPct"), 15.0)
                );
                req.setAttribute("successMessage", "Pendaftaran berhasil! ID Member: " + m.getId());
                req.setAttribute("member", m);
            }
            req.setAttribute("members", getRepo().findAllMembers());
            req.getRequestDispatcher("/WEB-INF/views/membership/status.jsp").forward(req, resp);
        } catch (Exception e) {
            req.setAttribute("errorMessage", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/common/error.jsp").forward(req, resp);
        }
    }

    private int parseInt(String val, int def) {
        try { 
            return Integer.parseInt(val); 
        } 
        catch (Exception e) { 
            return def; 
        }
    }

    private double parseDouble(String val, double def) {
        try { 
            return Double.parseDouble(val); 
        } 
        catch (Exception e) { 
            return def; 
        }
    }
}
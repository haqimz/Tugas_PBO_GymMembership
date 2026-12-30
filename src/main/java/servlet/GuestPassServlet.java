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
import model.GuestMember;
import model.Member;
import repository.MemberRepository;
import service.MembershipService;

@WebServlet("/guest/pass")
public class GuestPassServlet extends HttpServlet {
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
        req.setAttribute("guests", getRepo().findAllGuests());
        req.getRequestDispatcher("/WEB-INF/views/guest/dayPass.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        MembershipService service = new MembershipService(getRepo());

        try {
            if ("convert".equals(action)) {
                Member converted = service.convertGuestToMember(req.getParameter("guestId"));
                if (converted == null) throw new IllegalArgumentException("Data tamu tidak ditemukan.");
                req.setAttribute("successMessage", "Tamu berhasil dikonversi menjadi member: " + converted.getId());
                req.setAttribute("member", converted);
                req.setAttribute("members", getRepo().findAllMembers());
                req.getRequestDispatcher("/WEB-INF/views/membership/status.jsp").forward(req, resp);
                return;
            }

            GuestMember guest = service.createGuestPass(
                    req.getParameter("fullName"),
                    req.getParameter("email"),
                    req.getParameter("phoneNumber"),
                    parseDouble(req.getParameter("visitorFee"), 50000.0)
            );
            req.setAttribute("successMessage", "Day Pass tercatat! ID Tamu: " + guest.getId());
            req.setAttribute("guests", getRepo().findAllGuests());
            req.getRequestDispatcher("/WEB-INF/views/guest/dayPass.jsp").forward(req, resp);
        } catch (Exception e) {
            req.setAttribute("errorMessage", e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/common/error.jsp").forward(req, resp);
        }
    }

    private double parseDouble(String val, double def) {
        try { return Double.parseDouble(val); } catch (Exception e) { return def; }
    }
}

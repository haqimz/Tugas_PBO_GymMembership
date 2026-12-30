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

@WebServlet("/membership/status")
public class MemberStatusServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        MemberRepository repo = (MemberRepository) getServletContext().getAttribute("memberRepository");
        if (repo == null) {
            repo = new MemberRepository();
            getServletContext().setAttribute("memberRepository", repo);
        }

        String memberId = req.getParameter("memberId");
        Member selected = (memberId != null && !memberId.isBlank())
                ? repo.findByMemberId(memberId)
                : (repo.findAllMembers().isEmpty() ? null : repo.findAllMembers().get(0));

        req.setAttribute("member", selected);
        req.setAttribute("members", repo.findAllMembers());
        req.getRequestDispatcher("/WEB-INF/views/membership/status.jsp").forward(req, resp);
    }
}
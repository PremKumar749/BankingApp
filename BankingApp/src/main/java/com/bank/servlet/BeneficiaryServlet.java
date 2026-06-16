package com.bank.servlet;

import com.bank.dao.BeneficiaryDAO;
import com.bank.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import java.util.Map;

@WebServlet("/beneficiary")
public class BeneficiaryServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.html"); return;
        }
        User user = (User) session.getAttribute("user");
        List<Map<String,String>> list = new BeneficiaryDAO().getBeneficiaries(user.getUserId());
        req.setAttribute("benList", list);
        req.getRequestDispatcher("beneficiary.jsp").forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            res.sendRedirect("login.html"); return;
        }
        User user   = (User) session.getAttribute("user");
        String action = req.getParameter("action");
        BeneficiaryDAO dao = new BeneficiaryDAO();

        if ("add".equals(action)) {
            String name  = req.getParameter("name");
            String accNo = req.getParameter("accountNo");
            String bank  = req.getParameter("bankName");
            dao.addBeneficiary(user.getUserId(), name, accNo,
                    (bank == null || bank.isEmpty()) ? "SecureBank" : bank);
            res.sendRedirect("beneficiary?msg=added");
        } else if ("delete".equals(action)) {
            int benId = Integer.parseInt(req.getParameter("benId"));
            dao.deleteBeneficiary(benId, user.getUserId());
            res.sendRedirect("beneficiary?msg=deleted");
        }
    }
}

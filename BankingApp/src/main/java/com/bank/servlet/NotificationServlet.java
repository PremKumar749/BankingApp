package com.bank.servlet;

import com.bank.dao.NotificationDAO;
import com.bank.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/notifications")
public class NotificationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws IOException {

        try {

            HttpSession session = req.getSession(false);

            User user = (User) session.getAttribute("user");

            NotificationDAO dao = new NotificationDAO();

            req.setAttribute(
                "list",
                dao.getNotifications(user.getUserId())
            );

            req.getRequestDispatcher("notifications.jsp")
               .forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
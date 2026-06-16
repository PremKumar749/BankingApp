package com.bank.servlet;

import com.bank.dao.UpiDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;

@WebServlet("/upi-pay")
public class UPIServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
			throws IOException {

		String fromAcc = req.getParameter("accountNo");
		String toUpiId = req.getParameter("toUpiId");
		String amtStr  = req.getParameter("amount");

		try {
			BigDecimal amount = new BigDecimal(amtStr);
			UpiDAO dao = new UpiDAO();
			String result = dao.upiPay(fromAcc, toUpiId, amount);
			if ("success".equals(result)) {
				res.sendRedirect("upi.html?msg=ok");
			} else {
				res.sendRedirect("upi.html?error=" + URLEncoder.encode(result, "UTF-8"));
			}
		} catch (Exception e) {
			res.sendRedirect("upi.html?error=invalid+amount");
		}
	}
}

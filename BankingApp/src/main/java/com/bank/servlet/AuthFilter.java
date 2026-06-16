package com.bank.servlet;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = {
    "/dashboard", "/transaction", "/transactions",
    "/balance", "/statement", "/profile", "/changepass",
    "/beneficiary", "/loan", "/upi-pay", "/verify-upi"
})
public class AuthFilter implements Filter {
	@Override
	public void doFilter(ServletRequest request, ServletResponse response,
	                     FilterChain chain) throws IOException, ServletException {

	    HttpServletRequest  req = (HttpServletRequest)  request;
	    HttpServletResponse res = (HttpServletResponse) response;

	    String uri = req.getRequestURI();

	    // ✅ Allow static files & public pages
	    if (uri.endsWith("login.html") ||
	        uri.endsWith("register.html") ||
	        uri.contains("/css/") ||
	        uri.contains("/js/") ||
	        uri.contains("/images/")) {

	        chain.doFilter(request, response);
	        return;
	    }

	    HttpSession session  = req.getSession(false);
	    boolean loggedIn = (session != null && session.getAttribute("user") != null);

	    if (loggedIn) {
	        chain.doFilter(request, response);
	    } else {
	        res.sendRedirect(req.getContextPath() + "/login.html");
	    }
	}
    @Override public void init(FilterConfig fc) throws ServletException {}
    @Override public void destroy() {}
}

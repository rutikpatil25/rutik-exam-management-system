package com.exam.filter;

import com.exam.model.User;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;
import java.io.IOException;

/** Session-based access control: /admin/* for ADMIN, /student/* for STUDENT. */
@WebFilter({"/admin/*", "/student/*"})
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest rq, ServletResponse rs, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) rq;
        HttpServletResponse res = (HttpServletResponse) rs;
        String ctx = req.getContextPath();

        // Don't let the browser cache protected pages (back button after logout)
        res.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
        res.setHeader("Pragma", "no-cache");
        res.setDateHeader("Expires", 0);

        HttpSession session = req.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("user");
        if (user == null) {
            res.sendRedirect(ctx + "/login");
            return;
        }
        String path = req.getServletPath();
        if (path.startsWith("/admin") && !user.isAdmin()) {
            res.sendRedirect(ctx + "/student/dashboard");
            return;
        }
        if (path.startsWith("/student") && user.isAdmin()) {
            res.sendRedirect(ctx + "/admin/questions");
            return;
        }
        chain.doFilter(rq, rs);
    }
}

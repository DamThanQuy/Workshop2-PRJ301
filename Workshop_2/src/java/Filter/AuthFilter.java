package Filter;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;

/**
 * Bộ lọc xác thực toàn cục. Áp dụng cho mọi URL ("/*").
 * Bỏ qua các tài nguyên công cộng như trang login, file CSS/JS tĩnh, v.v.
 * Nếu người dùng chưa đăng nhập, sẽ chuyển hướng tới trang login.
 */
@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // No initialization needed for this simple filter.
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res,
                         FilterChain chain) throws IOException, ServletException {
        HttpServletRequest  request  = (HttpServletRequest)  req;
        HttpServletResponse response = (HttpServletResponse) res;

        String contextPath = request.getContextPath(); // ví dụ "/Workshop_2"
        String uri         = request.getRequestURI();   // URI đầy đủ
        String path        = uri.substring(contextPath.length()); // đường dẫn sau context

        // -----------------------------------------------------------------
        // 1.  Bỏ qua các trang công cộng và tài nguyên tĩnh (không cần kiểm tra xác thực)
        // -----------------------------------------------------------------
        String actionParam = request.getParameter("action");

        if (path.equals("/login.jsp") || path.equals("/login")
                || path.equals("/register.jsp") || path.equals("/register")
                || path.startsWith("/css/")
                || path.startsWith("/js/")
                || path.startsWith("/images/")
                || path.startsWith("/resources/")
                || (path.equals("/MainController")
                    && actionParam != null
                    && actionParam.equalsIgnoreCase("login"))) {
            chain.doFilter(request, response);
            return;
        }

        // ---------------------------------------------------------------
        // 2.  Kiểm tra session người dùng – thuộc tính "user" được đặt sau khi đăng nhập
        // ---------------------------------------------------------------
        HttpSession session = request.getSession(false); // không tạo session mới
        boolean loggedIn = (session != null && session.getAttribute("user") != null);

        if (!loggedIn) {
            // Chưa đăng nhập → chuyển hướng tới trang login
            response.sendRedirect(contextPath + "/login.jsp");
            return; // stop further processing
        }

        // ---------------------------------------------------------------
        // 3.  Người dùng đã đăng nhập – tiếp tục tới controller/JSP được yêu cầu
        // ---------------------------------------------------------------
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // Không có tài nguyên nào cần giải phóng.
    }
}

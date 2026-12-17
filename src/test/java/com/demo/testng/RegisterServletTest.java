
package com.demo.testng;

import com.demo.service.AuthService;
import com.demo.servlet.RegisterServlet;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.testng.annotations.Test;

import static org.mockito.Mockito.*;

public class RegisterServletTest {

    @Test(groups = {"regression"})
    public void TC_NG_04_RegisterSuccess() throws Exception {
        AuthService authService = mock(AuthService.class);
        RegisterServlet servlet = new RegisterServlet(authService);

        HttpServletRequest req = mock(HttpServletRequest.class);
        HttpServletResponse resp = mock(HttpServletResponse.class);

        when(req.getParameter("username")).thenReturn("user_test");
        when(req.getParameter("email")).thenReturn("user_test@clinic.vn");
        when(req.getParameter("password")).thenReturn("User123");
        when(req.getParameter("confirmPassword")).thenReturn("User123");
        when(req.getContextPath()).thenReturn("");

        servlet.doPost(req, resp);

        verify(authService).register(
                "user_test",
                "user_test@clinic.vn",
                "User123",
                "User123"
        );

        verify(resp).sendRedirect("/login?registered=true");
    }

    @Test(groups = {"regression"})
    public void TC_NG_05_RegisterInvalidData() throws Exception {
        AuthService authService = mock(AuthService.class);
        RegisterServlet servlet = new RegisterServlet(authService);

        HttpServletRequest req = mock(HttpServletRequest.class);
        HttpServletResponse resp = mock(HttpServletResponse.class);
        RequestDispatcher dispatcher = mock(RequestDispatcher.class);

        when(req.getParameter("username")).thenReturn("ab");
        when(req.getParameter("email")).thenReturn("invalid-email");
        when(req.getParameter("password")).thenReturn("123");
        when(req.getParameter("confirmPassword")).thenReturn("456");

        when(req.getRequestDispatcher("/WEB-INF/views/register.jsp"))
                .thenReturn(dispatcher);

        doThrow(new IllegalArgumentException("Dữ liệu đăng ký không hợp lệ"))
                .when(authService)
                .register("ab", "invalid-email", "123", "456");

        servlet.doPost(req, resp);

        verify(req).setAttribute(eq("error"), anyString());
        verify(dispatcher).forward(req, resp);
        verify(resp, never()).sendRedirect(anyString());
    }
}

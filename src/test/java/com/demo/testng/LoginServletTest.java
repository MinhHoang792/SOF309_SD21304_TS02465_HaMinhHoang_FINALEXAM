
package com.demo.testng;

import com.demo.model.User;
import com.demo.service.AuthService;
import com.demo.servlet.LoginServlet;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.testng.annotations.Test;

import static org.mockito.Mockito.*;

public class LoginServletTest {

    @Test(groups = {"smoke"})
    public void TC_NG_01_GetLoginPage() throws Exception {
        LoginServlet servlet = new LoginServlet(mock(AuthService.class));
        HttpServletRequest req = mock(HttpServletRequest.class);
        HttpServletResponse resp = mock(HttpServletResponse.class);
        RequestDispatcher dispatcher = mock(RequestDispatcher.class);

        when(req.getSession(false)).thenReturn(null);
        when(req.getRequestDispatcher("/WEB-INF/views/login.jsp"))
                .thenReturn(dispatcher);

        servlet.doGet(req, resp);

        verify(dispatcher).forward(req, resp);
    }

    @Test(groups = {"smoke"})
    public void TC_NG_02_LoginSuccess() throws Exception {
        AuthService authService = mock(AuthService.class);
        LoginServlet servlet = new LoginServlet(authService);

        HttpServletRequest req = mock(HttpServletRequest.class);
        HttpServletResponse resp = mock(HttpServletResponse.class);
        HttpSession session = mock(HttpSession.class);
        User user = new User(1, "admin", "admin@clinic.vn",
                "Admin123", "ADMIN", true);

        when(req.getParameter("username")).thenReturn("admin");
        when(req.getParameter("password")).thenReturn("Admin123");
        when(req.getContextPath()).thenReturn("");
        when(req.getSession(true)).thenReturn(session);
        when(authService.login("admin", "Admin123")).thenReturn(user);

        servlet.doPost(req, resp);

        verify(session).setAttribute("currentUser", user);
        verify(resp).sendRedirect("/services");
    }

    @Test(groups = {"regression"})
    public void TC_NG_03_LoginInvalidCredentials() throws Exception {
        AuthService authService = mock(AuthService.class);
        LoginServlet servlet = new LoginServlet(authService);

        HttpServletRequest req = mock(HttpServletRequest.class);
        HttpServletResponse resp = mock(HttpServletResponse.class);
        RequestDispatcher dispatcher = mock(RequestDispatcher.class);

        when(req.getParameter("username")).thenReturn("unknown");
        when(req.getParameter("password")).thenReturn("wrong");
        when(req.getRequestDispatcher("/WEB-INF/views/login.jsp"))
                .thenReturn(dispatcher);
        when(authService.login("unknown", "wrong")).thenReturn(null);

        servlet.doPost(req, resp);

        verify(req).setAttribute(eq("error"), anyString());
        verify(dispatcher).forward(req, resp);
        verify(resp, never()).sendRedirect(anyString());
    }
}

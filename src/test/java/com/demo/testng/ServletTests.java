
package com.demo.testng;

import com.demo.model.User;
import com.demo.service.AuthService;
import com.demo.service.ClinicService;
import com.demo.servlet.LoginServlet;
import com.demo.servlet.LogoutServlet;
import com.demo.servlet.RegisterServlet;
import com.demo.servlet.ServiceServlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

public class ServletTests {

    private HttpServletRequest req;
    private HttpServletResponse resp;
    private HttpSession session;
    private RequestDispatcher dispatcher;

@BeforeMethod(alwaysRun = true)
public void setUp() {
    req = mock(HttpServletRequest.class);
    resp = mock(HttpServletResponse.class);
    session = mock(HttpSession.class);
    dispatcher = mock(RequestDispatcher.class);

    when(req.getContextPath()).thenReturn("");
    when(req.getRequestDispatcher(anyString()))
            .thenReturn(dispatcher);
}

    // TC_NG_01 - Login GET
    @Test(groups = {"smoke"})
    public void testLoginGetForwardToLoginPage() throws Exception {

        when(req.getSession(false)).thenReturn(null);

        new LoginServlet(mock(AuthService.class))
                .doGet(req, resp);

        verify(dispatcher).forward(req, resp);
        verify(req).getRequestDispatcher(
                "/WEB-INF/views/login.jsp");
    }

    // TC_NG_02 - Login thành công
    @Test(groups = {"smoke"})
    public void testLoginSuccess() throws Exception {

        AuthService authService = mock(AuthService.class);
        User user = mock(User.class);

        when(req.getParameter("username")).thenReturn("admin");
        when(req.getParameter("password")).thenReturn("Admin123");
        when(authService.login("admin", "Admin123"))
                .thenReturn(user);
        when(req.getSession(true)).thenReturn(session);

        new LoginServlet(authService).doPost(req, resp);

        verify(session).setAttribute("currentUser", user);
        verify(resp).sendRedirect("/services");
    }

    // TC_NG_03 - Login thất bại
    @Test(groups = {"regression"})
    public void testLoginInvalidCredentials() throws Exception {

        AuthService authService = mock(AuthService.class);

        when(req.getParameter("username")).thenReturn("wrong");
        when(req.getParameter("password")).thenReturn("wrong");
        when(authService.login("wrong", "wrong")).thenReturn(null);

        new LoginServlet(authService).doPost(req, resp);

        verify(req).setAttribute(
                eq("error"),
                eq("Tên đăng nhập hoặc mật khẩu không đúng"));

        verify(dispatcher).forward(req, resp);
    }

    // TC_NG_04 - Register thành công
    @Test(groups = {"regression"})
    public void testRegisterSuccess() throws Exception {

        AuthService authService = mock(AuthService.class);

        when(req.getParameter("username")).thenReturn("user123");
        when(req.getParameter("email")).thenReturn("user@gmail.com");
        when(req.getParameter("password")).thenReturn("User123");
        when(req.getParameter("confirmPassword")).thenReturn("User123");

        new RegisterServlet(authService).doPost(req, resp);

        verify(authService).register(
                "user123",
                "user@gmail.com",
                "User123",
                "User123");

        verify(resp).sendRedirect("/login?registered=true");
    }


// TC_NG_05 - Register thất bại
@Test(groups = {"regression"})
public void testRegisterInvalidData() throws Exception {

    AuthService authService = mock(AuthService.class);

    when(req.getParameter("username")).thenReturn("ab");
    when(req.getParameter("email")).thenReturn("invalid-email");
    when(req.getParameter("password")).thenReturn("123");
    when(req.getParameter("confirmPassword")).thenReturn("123");

    // any() chấp nhận cả giá trị null
    when(authService.register(any(), any(), any(), any()))
            .thenThrow(new IllegalArgumentException(
                    "Tên đăng nhập không hợp lệ"));

    when(req.getRequestDispatcher("/WEB-INF/views/register.jsp"))
            .thenReturn(dispatcher);

    new RegisterServlet(authService).doPost(req, resp);

    verify(req).setAttribute(
            eq("error"),
            eq("Tên đăng nhập không hợp lệ"));

    verify(dispatcher).forward(req, resp);
    verify(resp, never()).sendRedirect(anyString());
}

    // TC_NG_06 - Logout
    @Test(groups = {"smoke"})
    public void testLogoutInvalidatesSession() throws Exception {

        when(req.getSession(false)).thenReturn(session);

        new LogoutServlet().doGet(req, resp);

        verify(session).invalidate();
        verify(resp).sendRedirect("/login");
    }

    // TC_NG_07 - Truy cập Services khi chưa đăng nhập
    @Test(groups = {"smoke"})
    public void testServiceGetWithoutLogin() throws Exception {

        when(req.getSession(false)).thenReturn(null);

        new ServiceServlet(mock(ClinicService.class))
                .doGet(req, resp);

        verify(resp).sendRedirect("/login");
    }

    // TC_NG_08 - POST Services khi chưa đăng nhập
    // Test này phát hiện Seeded Bug #2
    @Test(groups = {"regression"})
    public void testServicePostWithoutLogin() throws Exception {

        ClinicService clinicService = mock(ClinicService.class);

        when(req.getSession(false)).thenReturn(null);

        new ServiceServlet(clinicService).doPost(req, resp);

        // Kết quả mong đợi: chặn truy cập và chuyển về login.
        verify(resp).sendRedirect("/login");

        // Không được thực hiện thao tác CRUD.
        verify(clinicService, never()).create(
                anyString(), anyString(), anyDouble(),
                anyInt(), anyString());
    }
}

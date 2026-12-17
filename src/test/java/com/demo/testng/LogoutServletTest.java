
package com.demo.testng;

import com.demo.servlet.LogoutServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.testng.annotations.Test;

import static org.mockito.Mockito.*;

public class LogoutServletTest {

    @Test(groups = {"smoke"})
    public void TC_NG_06_LogoutWithSession() throws Exception {
        LogoutServlet servlet = new LogoutServlet();

        HttpServletRequest req = mock(HttpServletRequest.class);
        HttpServletResponse resp = mock(HttpServletResponse.class);
        HttpSession session = mock(HttpSession.class);

        when(req.getSession(false)).thenReturn(session);
        when(req.getContextPath()).thenReturn("");

        servlet.doGet(req, resp);

        verify(session).invalidate();
        verify(resp).sendRedirect("/login");
    }
}

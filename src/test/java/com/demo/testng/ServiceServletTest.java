
package com.demo.testng;

import com.demo.service.ClinicService;
import com.demo.servlet.ServiceServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.testng.annotations.Test;

import static org.mockito.Mockito.*;

public class ServiceServletTest {

    @Test(groups = {"smoke"})
    public void TC_NG_07_GetServicesWithoutLogin() throws Exception {
        ClinicService clinicService = mock(ClinicService.class);
        ServiceServlet servlet = new ServiceServlet(clinicService);

        HttpServletRequest req = mock(HttpServletRequest.class);
        HttpServletResponse resp = mock(HttpServletResponse.class);

        when(req.getSession(false)).thenReturn(null);
        when(req.getContextPath()).thenReturn("");

        servlet.doGet(req, resp);

        verify(resp).sendRedirect("/login");
        verify(clinicService, never()).findAll();
        verify(clinicService, never()).search(anyString());
    }

    @Test(groups = {"regression"})
    public void TC_NG_08_PostServicesWithoutLogin() throws Exception {
        ClinicService clinicService = mock(ClinicService.class);
        ServiceServlet servlet = new ServiceServlet(clinicService);

        HttpServletRequest req = mock(HttpServletRequest.class);
        HttpServletResponse resp = mock(HttpServletResponse.class);
        HttpSession session = mock(HttpSession.class);

        when(req.getSession(false)).thenReturn(session);
        when(session.getAttribute("currentUser")).thenReturn(null);
        when(req.getContextPath()).thenReturn("");

        servlet.doPost(req, resp);

        // Yêu cầu nghiệp vụ: phải từ chối CRUD nếu chưa đăng nhập.
        verify(resp).sendRedirect("/login");

        // Không được phép thêm dịch vụ khi chưa đăng nhập.
        verify(clinicService, never()).create(
                anyString(), anyString(), anyDouble(),
                anyInt(), anyString()
        );
    }
}

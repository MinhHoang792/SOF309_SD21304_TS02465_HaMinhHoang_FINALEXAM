
package com.demo.junit;

import com.demo.model.MedicalService;
import com.demo.repository.DataStore;
import com.demo.service.ClinicService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ClinicServiceTest {

    private DataStore dataStore;
    private ClinicService clinicService;

    @BeforeEach
    void setUp() {
        dataStore = mock(DataStore.class);
        clinicService = new ClinicService(dataStore);
    }

    @Test
    void testFindAllServices() {
        List<MedicalService> services = Arrays.asList(
                mock(MedicalService.class),
                mock(MedicalService.class)
        );

        when(dataStore.findAllServices()).thenReturn(services);

        assertEquals(2, clinicService.findAll().size());
    }

    @Test
    void testSearchEmptyKeywordReturnsAll() {
        List<MedicalService> services =
                Collections.singletonList(mock(MedicalService.class));

        when(dataStore.findAllServices()).thenReturn(services);

        assertEquals(services, clinicService.search(" "));
        verify(dataStore).findAllServices();
    }

    @Test
    void testSearchByServiceName() {
        MedicalService service = mock(MedicalService.class);

        when(service.getCode()).thenReturn("SRV01");
        when(service.getName()).thenReturn("Xet nghiem mau");
        when(service.getDepartment()).thenReturn("Noi tong quat");

        when(dataStore.findAllServices())
                .thenReturn(Collections.singletonList(service));

        List<MedicalService> result = clinicService.search("xet nghiem");

        assertEquals(1, result.size());
        assertEquals(service, result.get(0));
    }

    @Test
    void testCreateServiceSuccess() {
        MedicalService savedService = mock(MedicalService.class);

        when(dataStore.findServiceByCode("SRV01")).thenReturn(null);
        when(dataStore.saveService(any(MedicalService.class)))
                .thenReturn(savedService);

        MedicalService result = clinicService.create(
                " srv01 ", " Xet nghiem mau ",
                100_000, 10, " Noi tong quat ");

        assertNotNull(result);
        verify(dataStore).saveService(any(MedicalService.class));
    }

    @Test
    void testCreateServiceInvalidFee() {
        assertThrows(IllegalArgumentException.class,
                () -> clinicService.create(
                        "SRV01", "Xet nghiem mau",
                        0, 10, "Noi tong quat"));

        verify(dataStore, never()).saveService(any(MedicalService.class));
    }

    @Test
    void testUpdateServiceNotFound() {
        when(dataStore.findServiceById(999)).thenReturn(null);

        assertThrows(IllegalArgumentException.class,
                () -> clinicService.update(
                        999, "SRV01", "Xet nghiem mau",
                        100_000, 10, "Noi tong quat"));
    }

    @Test
    void testDeleteServiceNotFound() {
        when(dataStore.deleteService(999)).thenReturn(false);

        assertThrows(IllegalArgumentException.class,
                () -> clinicService.delete(999));
    }
}

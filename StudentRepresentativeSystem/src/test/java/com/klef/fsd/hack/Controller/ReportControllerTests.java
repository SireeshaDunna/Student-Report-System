package com.klef.fsd.hack.Controller;

import com.klef.fsd.hack.Service.ReportService;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ReportControllerTests {
    private final ReportService service = mock(ReportService.class);
    private final MockMvc mvc = MockMvcBuilders.standaloneSetup(new ReportController(service)).build();
    private MockHttpSession login(String role, Long studentId) {
        MockHttpSession session = new MockHttpSession();
        session.setAttribute("portalUser", new PortalSession(role, studentId));
        return session;
    }
    @Test void anonymousListRequiresLogin() throws Exception {
        mvc.perform(get("/reports")).andExpect(status().isUnauthorized());
        verifyNoInteractions(service);
    }
    @Test void studentListUsesSessionOwner() throws Exception {
        mvc.perform(get("/reports?studentId=99").session(login("Student", 7L))).andExpect(status().isOk());
        verify(service).list(7L);
    }
    @Test void studentsCannotReview() throws Exception {
        mvc.perform(patch("/reports/1/status").session(login("Student", 7L))
            .contentType("application/json").content("{\"status\":\"RESOLVED\"}")).andExpect(status().isForbidden());
        verifyNoInteractions(service);
    }
    @Test void submissionUsesSessionOwner() throws Exception {
        mvc.perform(post("/reports").session(login("Student", 7L)).contentType("application/json")
            .content("{\"title\":\"Library\",\"description\":\"Extend opening hours\"}")).andExpect(status().isCreated());
        verify(service).submit(7L, "Library", "Extend opening hours");
    }
}

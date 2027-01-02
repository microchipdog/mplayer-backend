package com.microchipdog.mplayer.auth;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = "youtube.api.key=test-key")
@AutoConfigureMockMvc
class AuthTest {

    @Autowired
    private MockMvc mvc;

    @Test
    void login_registeredUser_grantsAccessToProfile() throws Exception {
        String credentials = """
            {"username":"listener","password":"test-password"}
            """;
        mvc.perform(post("/api/v1/auth/register").contentType(MediaType.APPLICATION_JSON).content(credentials))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.accessToken").isNotEmpty());

        String response = mvc.perform(post("/api/v1/auth/login").contentType(MediaType.APPLICATION_JSON).content(credentials))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.expiresIn").value(900))
            .andReturn().getResponse().getContentAsString();
        String token = com.jayway.jsonpath.JsonPath.read(response, "$.accessToken");

        mvc.perform(get("/api/v1/users/me").header("Authorization", "Bearer " + token))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.username").value("listener"))
            .andExpect(jsonPath("$.passwordHash").doesNotExist());
    }

    @Test
    void register_duplicateUsername_returnsConflict() throws Exception {
        String credentials = """
            {"username":"duplicate","password":"test-password"}
            """;
        mvc.perform(post("/api/v1/auth/register").contentType(MediaType.APPLICATION_JSON).content(credentials))
            .andExpect(status().isCreated());

        mvc.perform(post("/api/v1/auth/register").contentType(MediaType.APPLICATION_JSON).content(credentials))
            .andExpect(status().isConflict());
    }

    @Test
    void login_wrongPassword_returnsUnauthorized() throws Exception {
        mvc.perform(post("/api/v1/auth/register").contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"username":"tester","password":"test-password"}
                    """))
            .andExpect(status().isCreated());

        mvc.perform(post("/api/v1/auth/login").contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"username":"tester","password":"wrong-password"}
                    """))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void me_missingToken_returnsUnauthorized() throws Exception {
        mvc.perform(get("/api/v1/users/me")).andExpect(status().isUnauthorized());
    }

    @Test
    void me_invalidToken_returnsUnauthorized() throws Exception {
        mvc.perform(get("/api/v1/users/me").header("Authorization", "Bearer invalid"))
            .andExpect(status().isUnauthorized());
    }

    @Test
    void search_withoutToken_reachesValidation() throws Exception {
        mvc.perform(get("/api/v1/search?provider=YOUTUBE")).andExpect(status().isBadRequest());
    }

    @Test
    void updateUsername_validToken_changesUsernameAndKeepsToken() throws Exception {
        String credentials = """
            {"username":"oldname","password":"test-password"}
            """;
        mvc.perform(post("/api/v1/auth/register").contentType(MediaType.APPLICATION_JSON).content(credentials))
            .andExpect(status().isCreated());

        String response = mvc.perform(post("/api/v1/auth/login").contentType(MediaType.APPLICATION_JSON).content(credentials))
            .andExpect(status().isOk())
            .andReturn().getResponse().getContentAsString();
        String token = com.jayway.jsonpath.JsonPath.read(response, "$.accessToken");

        mvc.perform(patch("/api/v1/users/me/username")
                .header("Authorization", "Bearer " + token)
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"username":"newname"}
                    """))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.username").value("newname"));

        mvc.perform(get("/api/v1/users/me").header("Authorization", "Bearer " + token))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.username").value("newname"))
            .andExpect(jsonPath("$.displayName").value("oldname"));
    }
}

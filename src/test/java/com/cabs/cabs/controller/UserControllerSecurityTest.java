package com.cabs.cabs.controller;

import com.cabs.cabs.entity.User;
import com.cabs.cabs.service.UserService;
import com.cabs.cabs.service.impl.AuthUserDetails;
import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class UserControllerSecurityTest {

    private final UserService service = mock(UserService.class);
    private final UserController controller = new UserController(service);

    @Test
    void rejectsProfileAndPasswordChangesForAnotherAccount() {
        UUID otherId = UUID.randomUUID();
        var actor = new AuthUserDetails(user(UUID.randomUUID()));
        var update = new UserController.UpdateUserRequest("New name", "test@example.test", null);
        var password = new UserController.ChangePasswordRequest("old", "new");

        assertThat(controller.updateUser(otherId, update, actor).getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);
        assertThat(controller.changePassword(otherId, password, actor).getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);
        verifyNoInteractions(service);
    }

    @Test
    void permitsTheOwnerAndOmitsPasswordsFromJson() throws Exception {
        UUID id = UUID.randomUUID();
        User user = user(id);
        var actor = new AuthUserDetails(user);
        var update = new UserController.UpdateUserRequest("New name", "test@example.test", null);
        when(service.updateUser(id, update.fullName(), update.email(), null)).thenReturn(Optional.of(user));
        when(service.changePassword(id, "old", "new")).thenReturn(true);

        var profile = controller.updateUser(id, update, actor);
        assertThat(profile.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(new ObjectMapper().writeValueAsString(profile.getBody())).doesNotContain("password", "stored-hash");
        assertThat(controller.changePassword(id, new UserController.ChangePasswordRequest("old", "new"), actor)
                .getStatusCode()).isEqualTo(HttpStatus.OK);
    }

    private static User user(UUID id) {
        User user = new User("Fixture", "test@example.test", "stored-hash", null);
        user.setId(id);
        return user;
    }
}

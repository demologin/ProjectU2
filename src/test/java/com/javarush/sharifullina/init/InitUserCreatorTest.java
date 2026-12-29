package com.javarush.sharifullina.init;

import com.javarush.sharifullina.entity.Role;
import com.javarush.sharifullina.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InitUsersCreatorTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private InitUsersCreator initUsersCreator;

    @Test
    void createUsersShouldCreateAllFourDefaultUsersWithExpectedFields() {
        initUsersCreator.createUsers();

        verify(userService).createUser("Alisa", "qwerty", Role.USER, 15);
        verify(userService).createUser("Bob", "", Role.GUEST, 5);
        verify(userService).createUser("Carl", "admin", Role.ADMIN, 100);
        verify(userService).createUser("Khmelov", "admin", Role.ADMIN, 3);
        verifyNoMoreInteractions(userService);
    }

}

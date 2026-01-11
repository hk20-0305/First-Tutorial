package com.harish.journal.service;
import com.harish.journal.repository.UserRepo;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

import static  org.mockito.Mockito.*;


public class UserDetailServiceImplTest {


    @InjectMocks
    private UserDetailServiceImpl userDetailService;

    @Mock
   private UserRepo userRepo;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void loadUserByUsernameTest(){
        // create ENTITY user (Mongo User)
        com.harish.journal.entity.User entityUser =
                new com.harish.journal.entity.User();

        entityUser.setUserName("Ram12");
        entityUser.setPassword("xyz");
        entityUser.setRoles(List.of("USER"));
        Mockito.when(userRepo.findByUserName(anyString())).thenReturn(entityUser);
        UserDetails user = userDetailService.loadUserByUsername("Ram12");
        Assertions.assertNotNull(user);

    }
}

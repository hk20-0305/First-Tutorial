package com.harish.journal.service;

import com.harish.journal.entity.User;
import com.harish.journal.repository.UserRepo;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class UserServiceTests {

    @Autowired
   private  UserRepo userRepo;

//    @BeforeEach
//    void setUp(){
//
//    }
//    @BeforeAll
//    @AfterAll


    @ParameterizedTest
    @CsvSource({
            "Ram12",
            "harish",
            "krish"
    })
    public void testFindByUserName(String name){
        assertNotNull(userRepo.findByUserName(name),"failed for"+name);

    }

    @Disabled
    @ParameterizedTest
    @CsvSource({
            "1,1,2",
            "2,2,3"
    })
    public void test(int a,int b,int c){
        assertEquals(c,a+b);
    }
}

package com.core.user;

import com.core.notification.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

@Service
@Scope("prototype")
public class UserService {
    private NotificationService notificationService;
    private String username;
    private int age;

    @Autowired
    public UserService(@Qualifier("smsNotificationService")NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void notifyUser(){
        notificationService.send("Welcom "+ username+ ",Your age is "+ age + "!");
    }

    @Value("Ahmed")
    public void setUsername(String username) {
        this.username = username;
    }

    @Value("25")
    public void setAge(int age) {
        this.age = age;
    }

    @PostConstruct
    public void init(){
        System.out.println("UserService Initialized");
    }
    @PreDestroy
    public void destroy(){
        System.out.println("UserService Destroyed");
    }
}

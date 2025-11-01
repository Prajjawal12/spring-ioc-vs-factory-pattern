package com.example.notificationservice.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

@Service("pushNotification")
@Scope("prototype")
public class PushNotification  implements  NotificationService {
    public PushNotification() {
        System.out.println("PushNotification Bean Created");
    }
    @Override
    public void sendMessage(String message) {
        System.out.println("[PUSH] Sending notifications via Push Method :" + message);
    }

    @PostConstruct
    public void init()

    {
        System.out.println("pushNotification Bean Initialized!!");
    }


    @PreDestroy
    public void destroy() {
        System.out.println("pushNotifications Bean Destroyed!!");
    }

}

/*
* @Scope("singleton") → only one bean per container (default).

@Scope("prototype") → new instance created every time it’s injected or requested.

@PostConstruct → runs right after bean creation.

@PreDestroy → runs right before destruction (only for singletons).
* */

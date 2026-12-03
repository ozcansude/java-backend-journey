package com.ozcansude.springbasics.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class MessageService {
    private final String appName;
    public MessageService( @Qualifier("appName") String appName){
        this.appName = appName;
    }

    public String getMessage() {
        return "Spring Boot is running";
    }

    public String getPersonalMessage(String name){
        return "Hello "+name+"!";
    }
    public String getGreeting(String name){
        return "Welcome "+ name;
    }
    public String toUppercase(String text){
        return text.toUpperCase();
    }
    public int getLength(String text){
        return text.length();
    }
    public String getInfo(){
        return appName;
    }
}

package com.example.action;

import org.apache.struts2.ActionSupport;

public class HelloWorldAction extends ActionSupport {
    private String message;

    public String execute() {
        message = "Hello World from Struts 2!";
        return SUCCESS;
    }

    public String getMessage() {
        return message;
    }
}
package com.lougon.emailservice.core.models;

public record EmailRequest(String to, String subject, String body) {

}
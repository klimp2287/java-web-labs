package com.example.weblab2.dto;

public record TaskResponse(Long id, String title, int priority, boolean done) {
}
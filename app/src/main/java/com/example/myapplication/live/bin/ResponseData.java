package com.example.myapplication.live.bin;

public class ResponseData {
    private int status;
    private int random;
    private String body; // 我们将body作为字符串，稍后单独解析

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getRandom() {
        return random;
    }

    public void setRandom(int random) {
        this.random = random;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }
// Getters and setters
}

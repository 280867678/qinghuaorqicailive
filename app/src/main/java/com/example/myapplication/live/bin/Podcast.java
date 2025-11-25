package com.example.myapplication.live.bin;

public class Podcast {
    private int ban_time;
    private String short_msg_fail_resaon;
    private String short_msg;
    private String signature;
    private int switch_ctl;
    private String card_contact; // 字符串形式的JSON
    private long create_time;
    private long id;
    private int short_msg_status;
    private int is_pay_podcast;
    private int card_price;
    private int short_msg_open;

    // Getters and setters

    public int getBan_time() {
        return ban_time;
    }

    public void setBan_time(int ban_time) {
        this.ban_time = ban_time;
    }

    public String getShort_msg_fail_resaon() {
        return short_msg_fail_resaon;
    }

    public void setShort_msg_fail_resaon(String short_msg_fail_resaon) {
        this.short_msg_fail_resaon = short_msg_fail_resaon;
    }

    public String getShort_msg() {
        return short_msg;
    }

    public void setShort_msg(String short_msg) {
        this.short_msg = short_msg;
    }

    public String getSignature() {
        return signature;
    }

    public void setSignature(String signature) {
        this.signature = signature;
    }

    public int getSwitch_ctl() {
        return switch_ctl;
    }

    public void setSwitch_ctl(int switch_ctl) {
        this.switch_ctl = switch_ctl;
    }

    public String getCard_contact() {
        return card_contact;
    }

    public void setCard_contact(String card_contact) {
        this.card_contact = card_contact;
    }

    public long getCreate_time() {
        return create_time;
    }

    public void setCreate_time(long create_time) {
        this.create_time = create_time;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getShort_msg_status() {
        return short_msg_status;
    }

    public void setShort_msg_status(int short_msg_status) {
        this.short_msg_status = short_msg_status;
    }

    public int getIs_pay_podcast() {
        return is_pay_podcast;
    }

    public void setIs_pay_podcast(int is_pay_podcast) {
        this.is_pay_podcast = is_pay_podcast;
    }

    public int getCard_price() {
        return card_price;
    }

    public void setCard_price(int card_price) {
        this.card_price = card_price;
    }

    public int getShort_msg_open() {
        return short_msg_open;
    }

    public void setShort_msg_open(int short_msg_open) {
        this.short_msg_open = short_msg_open;
    }
}

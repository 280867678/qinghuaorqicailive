package com.example.myapplication.live.bin;

public class RoomPlayer {
    private int weight;
    private int car_id;
    private int user_defend;
    private int level;
    private long id;
    private String avatar;
    private String nickname;
    private long room_id;
    private int is_admin;
    private int vip_level;
    private int sex;
    private int mystery_man;
    private int menu_id;

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public int getCar_id() {
        return car_id;
    }

    public void setCar_id(int car_id) {
        this.car_id = car_id;
    }

    public int getUser_defend() {
        return user_defend;
    }

    public void setUser_defend(int user_defend) {
        this.user_defend = user_defend;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public long getRoom_id() {
        return room_id;
    }

    public void setRoom_id(long room_id) {
        this.room_id = room_id;
    }

    public int getIs_admin() {
        return is_admin;
    }

    public void setIs_admin(int is_admin) {
        this.is_admin = is_admin;
    }

    public int getVip_level() {
        return vip_level;
    }

    public void setVip_level(int vip_level) {
        this.vip_level = vip_level;
    }

    public int getSex() {
        return sex;
    }

    public void setSex(int sex) {
        this.sex = sex;
    }

    public int getMystery_man() {
        return mystery_man;
    }

    public void setMystery_man(int mystery_man) {
        this.mystery_man = mystery_man;
    }

    public int getMenu_id() {
        return menu_id;
    }

    public void setMenu_id(int menu_id) {
        this.menu_id = menu_id;
    }

    public int getRoom_admin() {
        return room_admin;
    }

    public void setRoom_admin(int room_admin) {
        this.room_admin = room_admin;
    }

    public Object getLuck_num() {
        return luck_num;
    }

    public void setLuck_num(Object luck_num) {
        this.luck_num = luck_num;
    }

    private int room_admin;
    private Object luck_num; // 可能是null

    // Getters and setters
}

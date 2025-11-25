package com.example.myapplication.live;

import java.io.Serializable;

public class LiveBin implements Serializable {
    public String Short_msg;
    public String Name;
    public String CityShow;
    public String PlayRtmp;
    public String PlayHls;

    public String StartTime;
    public String PlayFlv;

    public String getShort_msg() {
        return Short_msg;
    }

    public void setShort_msg(String short_msg) {
        Short_msg = short_msg;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getCityShow() {
        return CityShow;
    }

    public void setCityShow(String cityShow) {
        CityShow = cityShow;
    }

    public String getPlayRtmp() {
        return PlayRtmp;
    }

    public void setPlayRtmp(String playRtmp) {
        PlayRtmp = playRtmp;
    }

    public String getPlayHls() {
        return PlayHls;
    }

    public void setPlayHls(String playHls) {
        PlayHls = playHls;
    }

    public String getStartTime() {
        return StartTime;
    }

    public void setStartTime(String startTime) {
        StartTime = startTime;
    }

    public String getPlayFlv() {
        return PlayFlv;
    }

    public void setPlayFlv(String playFlv) {
        PlayFlv = playFlv;
    }
}

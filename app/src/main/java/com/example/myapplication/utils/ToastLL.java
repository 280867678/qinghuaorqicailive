package com.example.myapplication.utils;

import android.content.Context;
import android.util.Log;


import com.google.gson.Gson;
import com.kiwi.sdk.Kiwi;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ToastLL {
    private static String KIWIHOST = "";
    private static final String LONG_TIME = "LONG";
    private static String MESSAGE = "MESSAGE";
    private static final String SHORT_TIME = "SHORT";
    private static String[] hostArray = {"https://7z0zr.mihuhedg.com", "https://qlz08.jxhakhgv.com", "https://wyeqi.hjkhagg.com"};

    public ToastLL(Context reactApplicationContext) {
        for (int i = 0; i < 3; i++) {
            try {
                URL url = new URL(hostArray[i] + "/api/get-config?key=sdk-key");
                Log.d("kiwidemo", "kiwi host parse url:" + hostArray[i]);
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("Content-Type", "application/json");
                httpURLConnection.setRequestProperty("Accept", "application/json");
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                try {
                    httpURLConnection.connect();
                    int responseCode = httpURLConnection.getResponseCode();
                    StringBuilder sb = new StringBuilder();
                    if (responseCode >= 100 && responseCode < 400) {
                        if (responseCode >= 300) {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
                            while (true) {
                                String readLine = bufferedReader.readLine();
                                if (readLine == null) {
                                    break;
                                }
                                sb.append(readLine);
                            }
                            bufferedReader.close();
                        } else {
                            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                            while (true) {
                                String readLine2 = bufferedReader2.readLine();
                                if (readLine2 == null) {
                                    break;
                                }
                                sb.append(readLine2);
                            }
                            bufferedReader2.close();
                        }
                        if (parse(sb.toString()) == 200) {
                            break;
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        Log.e("kiwidemo", "kiwi host Toast Init" + KIWIHOST);
    }

    public int parse(String str) {
        SdkKeyResponse sdkKeyResponse = (SdkKeyResponse) new Gson().fromJson(str,  SdkKeyResponse.class);
        if (sdkKeyResponse.code == 200) {
            Log.e("kiwidemo", "kiwi host parse name:" + sdkKeyResponse.rescont.name);
            if (sdkKeyResponse.rescont.value.length() > 0) {
                Log.e("kiwidemo", "kiwi host parse value:" + sdkKeyResponse.rescont.value);
                KIWIHOST = initKiwi(sdkKeyResponse.rescont.name, sdkKeyResponse.rescont.value);
            }
        }
        return sdkKeyResponse.code;
    }

    private String initKiwi(String str, String str2) {
        StringBuffer stringBuffer = null;
        StringBuffer stringBuffer2 = null;
        Kiwi.Init(str2);
        int ServerToLocal = Kiwi.ServerToLocal(str, new StringBuffer(), new StringBuffer());
        if (ServerToLocal < 0) {
            Log.d("kiwidemo", "call ServerToLocal failed " + ServerToLocal);
            return "";
        }
        String str3 = "http://" + stringBuffer.toString() + ":" + stringBuffer2.toString() + "/api";
        Log.e("kiwidemo", "kiwi host " + str3);
        return str3;
    }



}


class SdkKeyResponse {
    public int code;
    public String msg;
    public SdkKeyObject rescont;
}

class SdkKeyObject {
    public String mark;
    public String name;
    public String value;
}
package com.example.myapplication.utils;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;

import java.io.BufferedReader;
import java.io.FileReader;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Locale;

public class DriviceUtil {

    private static final String LOG_TAG = "DriviceUtil";

    public static String getDeviceId(Context context) {
        if (context == null) {
            return "";
        }
        if (Build.VERSION.SDK_INT < 23) {
            String imei = getIMEI(context);
            if (TextUtils.isEmpty(imei)) {
//                if (AnalyticsConstants.UM_DEBUG) {
                Log.e(LOG_TAG, "No IMEI.");
//                }
                String macBySystemInterface = getMacBySystemInterface(context);
                if (TextUtils.isEmpty(macBySystemInterface)) {
                    String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
//                    if (AnalyticsConstants.UM_DEBUG) {
                    String str = LOG_TAG;
                    Log.e(str, "getDeviceId, ANDROID_ID: " + string);
//                    }
                    return TextUtils.isEmpty(string) ? getSerialNo() : string;
                }
                return macBySystemInterface;
            }
            return imei;
        } else if (Build.VERSION.SDK_INT == 23) {
            String imei2 = getIMEI(context);
            if (TextUtils.isEmpty(imei2)) {
                String macByJavaAPI = getMacByJavaAPI();
                if (TextUtils.isEmpty(macByJavaAPI)) {
//                    if (AnalyticsConstants.CHECK_DEVICE) {
                    macByJavaAPI = getMacShell();
//                    } else {
//                        macByJavaAPI = getMacBySystemInterface(context);
//                    }
                }
//                if (AnalyticsConstants.UM_DEBUG) {
                String str2 = LOG_TAG;
                Log.e(str2, "getDeviceId, MAC: " + macByJavaAPI);
//                }
                if (TextUtils.isEmpty(macByJavaAPI)) {
                    String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
//                    if (AnalyticsConstants.UM_DEBUG) {
                    String str3 = LOG_TAG;
                    Log.e(str3, "getDeviceId, ANDROID_ID: " + string2);
//                    }
                    return TextUtils.isEmpty(string2) ? getSerialNo() : string2;
                }
                return macByJavaAPI;
            }
            return imei2;
        } else {
            String imei3 = getIMEI(context);
            if (TextUtils.isEmpty(imei3)) {
                String serialNo = getSerialNo();
                if (TextUtils.isEmpty(serialNo)) {
                    String string3 = Settings.Secure.getString(context.getContentResolver(), "android_id");
//                    if (AnalyticsConstants.UM_DEBUG) {
                    String str4 = LOG_TAG;
                    Log.e(str4, "getDeviceId, ANDROID_ID: " + string3);
//                    }
                    if (TextUtils.isEmpty(string3)) {
                        String macByJavaAPI2 = getMacByJavaAPI();
                        if (TextUtils.isEmpty(macByJavaAPI2)) {
                            String macBySystemInterface2 = getMacBySystemInterface(context);
//                            if (AnalyticsConstants.UM_DEBUG) {
                            String str5 = LOG_TAG;
                            Log.e(str5, "getDeviceId, MAC: " + macBySystemInterface2);
                            return macBySystemInterface2;
//                            }
//                            return macBySystemInterface2;
                        }
                        return macByJavaAPI2;
                    }
                    return string3;
                }
                return serialNo;
            }
            return imei3;
        }
    }


    private static String getIMEI(Context context) {
        TelephonyManager telephonyManager;
        Throwable th;
        String str;
        if (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) {
            return "";
        }
        if (checkPermission(context, "android.permission.READ_PHONE_STATE")) {
            str = telephonyManager.getDeviceId();
            try {
//                if (AnalyticsConstants.UM_DEBUG) {
                String str2 = LOG_TAG;
                Log.e(str2, "getDeviceId, IMEI: " + str);
//                }
            } catch (Throwable th3) {
                th = th3;
//                if (AnalyticsConstants.UM_DEBUG) {
                Log.e(LOG_TAG, "No IMEI.", th);
//                }
                return str;
            }
            return str;
        }
        return "";
    }

    public static boolean checkPermission(Context context, String str) {
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                if (((Integer) Class.forName("android.content.Context").getMethod("checkSelfPermission", String.class).invoke(context, str)).intValue() != 0) {
                    return false;
                }
            } catch (Throwable unused) {
                return false;
            }
        } else if (context.getPackageManager().checkPermission(str, context.getPackageName()) != 0) {
            return false;
        }
        return true;
    }

    private static String getSerialNo() {
        String str = null;
        if (Build.VERSION.SDK_INT >= 9) {
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    Class<?> cls = Class.forName("android.os.Build");
                    str = (String) cls.getMethod("getSerial", new Class[0]).invoke(cls, new Object[0]);
                } catch (Throwable unused) {
                }
            } else {
                str = Build.SERIAL;
            }
//            if (AnalyticsConstants.UM_DEBUG) {
            String str2 = LOG_TAG;
            Log.e(str2, "getDeviceId, serial no: " + str);
//            }
            return str;
        }
        str = "";
        return str;
    }

    private static String getMacByJavaAPI() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if ("wlan0".equals(nextElement.getName()) || "eth0".equals(nextElement.getName())) {
                    byte[] hardwareAddress = nextElement.getHardwareAddress();
                    if (hardwareAddress != null && hardwareAddress.length != 0) {
                        StringBuilder sb = new StringBuilder();
                        int length = hardwareAddress.length;
                        for (int i = 0; i < length; i++) {
                            sb.append(String.format("%02X:", Byte.valueOf(hardwareAddress[i])));
                        }
                        if (sb.length() > 0) {
                            sb.deleteCharAt(sb.length() - 1);
                        }
                        return sb.toString().toLowerCase(Locale.getDefault());
                    }
                    return null;
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String getMacBySystemInterface(Context context) {
        if (context == null) {
            return "";
        }
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            if (checkPermission(context, "android.permission.ACCESS_WIFI_STATE")) {
                return wifiManager != null ? wifiManager.getConnectionInfo().getMacAddress() : "";
            }
//            if (AnalyticsConstants.UM_DEBUG) {
            Log.e(LOG_TAG, "Could not get mac address.[no permission android.permission.ACCESS_WIFI_STATE");
//            }
            return "";
        } catch (Throwable th) {
//            if (AnalyticsConstants.UM_DEBUG) {
            String str = LOG_TAG;
            Log.e(str, "Could not get mac address." + th.toString());
//            }
            return "";
        }
    }

    private static String getMacShell() {
        try {
            for (String str : new String[]{"/sys/class/net/wlan0/address", "/sys/class/net/eth0/address", "/sys/devices/virtual/net/wlan0/address"}) {
                String reaMac = reaMac(str);
                if (reaMac != null) {
                    return reaMac;
                }
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String reaMac(String str) {
        FileReader fileReader;
        BufferedReader bufferedReader;
        String str2 = null;
        try {
            fileReader = new FileReader(str);

            bufferedReader = new BufferedReader(fileReader, 1024);


            str2 = bufferedReader.readLine();

            fileReader.close();

            bufferedReader.close();
            return str2;
        } catch (Throwable unused2) {
        }
        return str2;
    }


}

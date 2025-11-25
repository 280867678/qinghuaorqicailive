package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.myapplication.utils.DriviceUtil;
import com.example.myapplication.utils.ToastLL;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import okhttp3.Call;

public class MainActivity extends AppCompatActivity {
    TextView textView;
    @SuppressLint("NewApi")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


          textView = findViewById(R.id.textView);

        findViewById(R.id.button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                Toast.makeText(MainActivity.this,"网络不可用，请检查网络连接", Toast.LENGTH_LONG).show();
                OkGo.<String>get("http://v.xiaodutv.com/commonapi/tvplay2level/?filter=true&channel=tvplay&pn=1&order=hot")

                        .execute(new StringCallback() {
                            @Override
                            public void onSuccess(Response<String> response) {
                                Log.e("sss:::",response.body());
                                textView.setText(response.body());
                            }




                });
            }
        });

        ImageView imageView = findViewById(R.id.image);


        String imgurl="https://bpic.588ku.com/element_origin_min_pic/23/07/11/d32dabe266d10da8b21bd640a2e9b611.jpg";
        findViewById(R.id.button2).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Glide.with(MainActivity.this)
                        .load("https://llbsphvo.zhannanjk4.com/liulian/videocover/other/img.swtuchuang5.com/upload/vod/20230830-1/c005dcf225512124e8836caea71d5472")
                        .into(imageView);
            }
        });






        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            String[] permissions = {
                    Manifest.permission.READ_EXTERNAL_STORAGE,
                    Manifest.permission.WRITE_EXTERNAL_STORAGE
            };
            requestPermissions(permissions, 100);
        }

        if (!Environment.isExternalStorageManager()) {
            Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
            intent.setData(Uri.parse("package:" + getPackageName()));
            startActivityForResult(intent, 1024);
        }
        List<String> permissions = new ArrayList<>();
//        if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
//            permissions.add(Manifest.permission.READ_MEDIA_IMAGES);
//        }
        if (!permissions.isEmpty()) {
            requestPermissions(permissions.toArray(new String[0]), 100);
        }


        new Thread(new Runnable() {
            @Override
            public void run() {
                ToastLL toastLL = new ToastLL(MainActivity.this);
            }
        }).start();

       domains();
    }




    @SuppressLint("NewApi")
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1024 && Environment.isExternalStorageManager()) {
            // 授权成功
        }
    }
    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (requestCode == 100) {
            for (int result : grantResults) {
                if (result != PackageManager.PERMISSION_GRANTED) {
                    // 权限被拒绝
                }
            }
        }
    }








    private void domains() {
//        https://cewoicjief.com/api/v2/domains?time=1759417028&uuid=b790ad4382038962&device=0&signature=14860be75b7c19eddb130b49c59aa0cf
//
//        device=0&key=KTak4PD30WQm8k0KS5M3RlWyZ1Owy$o%24o%25&time=1759417028&token=Bearer&uuid=b790ad4382038962
//        eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJpc3MiOiJodHRwczpcL1wvY2V3b2ljamllZi5jb21cL2FwaVwvYXBwbG9naW4iLCJpYXQiOjE3NTk0MDczODUsIm5iZiI6MTc1OTQwNzM4NSwianRpIjoiUU9XdnVUQk1MYVdmM0FkViIsInN1YiI6MzU5MjI1OTYsInBydiI6Ijg3ZTBhZjFlZjlmZDE1ODEyZmRlYzk3MTUzYTE0ZTBiMDQ3NTQ2YWEiLCJhcHAiOiJsaXVsaWFuIiwibmFtZSI6ImxsXzQ1dDJ3bjB5In0.vBdYCnzz_ygBfK1cs2a65QO6irR6JLVSqzUmKNZ0C4E
//        &uuid=b790ad4382038962
//        device=0&key=KTak4PD30WQm8k0KS5M3RlWyZ1Owy%24o%25&time=1759417028&token=Bearer&uuid=b790ad4382038962

                String key = "KTak4PD30WQm8k0KS5M3RlWyZ1Owy$o%";//"KTak4PD30WQm8k0KS5M3RlWyZ1Owy%24o%25";
            long time = System.currentTimeMillis()/1000;
            String token = "Bearer";
            String uuid = DriviceUtil.getDeviceId(MainActivity.this);  //"176d55325496b4ca";//
        String paramString = "device=" + 0 + "&key=" + URLEncoder.encode(key) + "&time=" + time + "&uuid=" + uuid;


//        // 1. 构建参数字典
//        Map<String, String> params = new HashMap<>();
//        params.put("device", "0"); // Android
//        params.put("key", key);
//        params.put("time", String.valueOf(time));
//        params.put("token", token);



        // 2. 生成签名（示例，需根据实际规则调整）
        String signature = generateSignature(paramString);
//        params.put("signature", signature);

        Log.e("签名文本：",paramString);
        Log.e("签名后文本：",signature);

        String url = "https://cewoicjief.com/api/v2/domains"+ "?time=" + time + "&uuid=" + uuid + "&device=" + 0 + "&signature=" + signature;
        Log.e("网络请求链接：",url);

            OkGo.<String>get(url)
                    .headers("Authorization", token) // 根据实际Token填写
                    .headers("version", "8.0.5")
                    .headers("user-agent", "okhttp/3.12.1")

//                    .headers("accept-encoding", "gzip")
                    .execute(new StringCallback() {
                        @Override
                        public void onSuccess(Response<String> response) {
// 请求成功，处理响应数据
                            String responseData = response.body();
                            Log.e("API_Response", responseData);
                            textView.setText(response.body());
                            // 这里可以解析JSON数据
                            // 例如：判断code是否为200，检查返回的domain列表等
                        }

                        @Override
                        public void onError(Response<String> response) {
                            // 请求失败处理
                            Log.e("API_Error", "Error: " + response.code() + ", " + response.message());
                            // 可以根据HTTP状态码或错误信息进行特定处理
                            textView.setText(response.body());
                        }



                    });

    }



    /**
     * 生成签名示例方法
     * 注意：此方法为示例，务必根据你的实际API签名规则实现
     */
    private static String generateSignature(String str) {
        try {
            // 1. 按规则拼接参数（常见规则：按参数名ASCII排序后拼接）
//            String paramString = "device=" + device + "&key=" + API_SECRET + "&time=" + time + "&uuid=" + uuid;
            // 2. 进行MD5哈希（根据API文档可能使用其他算法，如SHA256）
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
            byte[] digest = md.digest(str.getBytes("UTF-8"));
            // 3. 将字节数组转换为十六进制字符串
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }



}
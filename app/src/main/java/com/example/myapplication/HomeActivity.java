package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.example.myapplication.live.LiveBin;
import com.example.myapplication.live.bin.ApiResponse;
import com.example.myapplication.live.bin.CardContact;
import com.example.myapplication.live.bin.Podcast;
import com.example.myapplication.live.bin.ResponseBody;
import com.example.myapplication.live.bin.ResponseData;
import com.example.myapplication.live.bin.Room;
import com.example.myapplication.live.bin.Video;
import com.example.myapplication.live2.ActivityTikTok;
import com.example.myapplication.utils.Utils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;


import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import xyz.doikki.videoplayer.exo.ExoMediaPlayerFactory;
import xyz.doikki.videoplayer.ijk.IjkPlayerFactory;
import xyz.doikki.videoplayer.player.AndroidMediaPlayerFactory;
import xyz.doikki.videoplayer.player.PlayerFactory;
import xyz.doikki.videoplayer.player.VideoViewConfig;
import xyz.doikki.videoplayer.player.VideoViewManager;
import xyz.xxin.fileselector.FileSelector;
import xyz.xxin.fileselector.beans.FileBean;
import xyz.xxin.fileselector.enums.SortRule;
import xyz.xxin.fileselector.interfaces.OnResultCallbackListener;

public class HomeActivity extends AppCompatActivity {
    List<LiveBin> mVideoList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);


        // 检测当前使用的播放器
        Object currentPlayerFactory = Utils.getCurrentPlayerFactory();
        if (currentPlayerFactory instanceof ExoMediaPlayerFactory) {
            setTitle(getResources().getString(R.string.app_name) + " (ExoPlayer)");
        } else if (currentPlayerFactory instanceof IjkPlayerFactory) {
            setTitle(getResources().getString(R.string.app_name) + " (IjkPlayer)");
        } else if (currentPlayerFactory instanceof AndroidMediaPlayerFactory) {
            setTitle(getResources().getString(R.string.app_name) + " (MediaPlayer)");
        } else {
            setTitle(getResources().getString(R.string.app_name) + " (unknown)");
        }


//        startActivity(new Intent(HomeActivity.this,LiveActivity.class));
        TextView textView = findViewById(R.id.textView2);
        findViewById(R.id.button3).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FileSelector.create(HomeActivity.this)
                        .setSortRule(SortRule.Time, true) // 设置排序规则，并进行逆序
                        .addDisplayType("txt", "text", "log")    // 仅显示指定类型文件
                        .setInitPath(Environment.getExternalStorageDirectory().getAbsolutePath())   // 设置起始路径
                        .forResult(new OnResultCallbackListener() {
                            @Override
                            public void onResult(List<FileBean> result) {
                                // 文件处理逻辑

                                for (FileBean f : result) {
                                    Log.e("你选择的文件是：", f.getFile().getAbsolutePath());
                                    textView.setText("你选择的文件是：" + f.getFile().getAbsolutePath()+"\n\n");

                                    try {
                                        FileInputStream fis = new FileInputStream(f.getFile().getAbsolutePath());
                                        DataInputStream dis = new DataInputStream(fis);
                                        BufferedReader br = new BufferedReader(new InputStreamReader(dis));
                                        StringBuilder sb = new StringBuilder();
                                        String line;
                                        while ((line = br.readLine()) != null) {
                                            sb.append(line).append("\n");
                                        }
                                        String content = sb.toString();




                                        String[] str = content.split("\n");
                                        for (int i = 0; i < str.length; i++) {
                                            Log.e("这是第" + (i + 1) + "条数据：", str[i]);

                                            textView.append("这是第" + (i + 1) + "条数据："+str[i]+"\n\n\n");

                                            if(str[i].contains("play_rtmp")){
                                                String json = str[i].replaceAll("\\\\","");
                                                try {


//                                                    // 解析JSON响应
//                                                    JSONObject root = new JSONObject(json);
//                                                    JSONObject data = root.getJSONObject("data");
////                                                    JSONObject body = new JSONObject(data.getString("body"));
//// 获取body字符串
//                                                    String bodyString = data.getString("body");
//
//                                                    // 直接解析这个字符串
//                                                    JSONObject body = new JSONObject(bodyString);
//
//                                                    // 提取podcast对象中的short_msg
//                                                    JSONObject podcast = body.getJSONObject("podcast");
//                                                    String shortMsg = podcast.getString("short_msg");
//
//                                                    // 提取room对象中的name和city_show
//                                                    JSONObject room = body.getJSONObject("room");
//                                                    String name = room.getString("name");
//                                                    String cityShow = room.getString("city_show");
//
//                                                    // 提取video对象中的play_rtmp、play_hls、pay_start_time和play_flv
//                                                    JSONObject video = body.getJSONObject("video");
//                                                    String playRtmp = video.getString("play_rtmp");
//                                                    String playHls = video.getString("play_hls");
//                                                    long StartTime = video.getLong("start_time");
//                                                    String playFlv = video.getString("play_flv");
//
//                                                    // 转换时间戳为可读格式
//                                                    String formattedTime = convertUnixTimestamp(StartTime);
//                                                    // 打印解析结果
//                                                    System.out.println("short_msg: " + shortMsg);
//                                                    System.out.println("name: " + name);
//                                                    System.out.println("city_show: " + cityShow);
//                                                    System.out.println("play_rtmp: " + playRtmp);
//                                                    System.out.println("play_hls: " + playHls);
//                                                    System.out.println("start_time (原始): " + StartTime);
//                                                    System.out.println("start_time (格式化): " + formattedTime);
//                                                    System.out.println("play_flv: " + playFlv);
//                                                    LiveBin liveBin = new LiveBin();
//                                                    liveBin.setShort_msg(shortMsg);
//                                                    liveBin.setCityShow(cityShow);
//                                                    liveBin.setPlayFlv(playFlv);
//                                                    liveBin.setPlayHls(playHls);
//                                                    liveBin.setStartTime(formattedTime);
//                                                    liveBin.setPlayRtmp(playRtmp);
//                                                    liveBin.setName(name);
//                                                    mVideoList.add(liveBin);














                                                    Gson gson = new GsonBuilder().create();

                                                    // 1. 解析顶层结构
                                                    ApiResponse apiResponse = gson.fromJson(str[i].replaceAll("\\\\",""), ApiResponse.class);
                                                    ResponseData data = apiResponse.getData();

                                                    // 2. 解析body字符串
                                                    ResponseBody body = gson.fromJson(data.getBody(), ResponseBody.class);

                                                    // 3. 解析card_contact字符串
                                                    Podcast podcast = body.getPodcast();
                                                    CardContact cardContact = gson.fromJson(podcast.getCard_contact(), CardContact.class);

                                                    // 4. 提取所需数据
                                                    Room room = body.getRoom();
                                                    Video video = body.getVideo();

                                                    String shortMsg = podcast.getShort_msg();
                                                    String name = room.getName();
                                                    String cityShow = room.getCity_show();
                                                    String playRtmp = video.getPlay_rtmp();
                                                    String playHls = video.getPlay_hls();
                                                    long startTime = video.getStart_time();
                                                    String playFlv = video.getPlay_flv();

                                                    // 转换时间戳为可读格式
                                                    String formattedTime = convertUnixTimestamp(startTime);

                                                    // 创建LiveBin对象并添加到列表
                                                    LiveBin liveBin = new LiveBin();
                                                    liveBin.setShort_msg(shortMsg);
                                                    liveBin.setCityShow(cityShow);
                                                    liveBin.setPlayFlv(playFlv);
                                                    liveBin.setPlayHls(playHls);
                                                    liveBin.setStartTime(formattedTime);
                                                    liveBin.setPlayRtmp(playRtmp);
                                                    liveBin.setName(name);

                                                    // 如果需要，可以添加联系人信息
//                                                    liveBin.setContactType(cardContact.getType());
//                                                    liveBin.setContactAccount(cardContact.getAccount());

                                                    mVideoList.add(liveBin);





                                                } catch (Exception e) {
                                                    e.printStackTrace();
                                                    Log.e("JSON_ERROR", "解析失败: " + e.getMessage());
                                                    Log.e("JSON_ERROR", "问题数据: " + str[i]);
                                                    e.printStackTrace();
                                                }
                                            }else {
                                                LiveBin liveBin = new LiveBin();
                                                liveBin.setShort_msg("");
                                                liveBin.setCityShow("");
                                                liveBin.setPlayFlv("");
                                                liveBin.setPlayHls("");
                                                liveBin.setStartTime("");
                                                liveBin.setPlayRtmp(str[i].replaceAll("\\\\",""));
                                                liveBin.setName("");
                                                mVideoList.add(liveBin);
                                            }


                                        }
                                        Toast.makeText(HomeActivity.this, "读取到" + str.length + "条", Toast.LENGTH_SHORT).show();
                                        textView.append("\n读取到" + str.length + "条数据");


//                                        mVideoList = Arrays.asList(str);

                                        // 处理读取到的内容
                                    } catch (IOException e) {
                                        e.printStackTrace();

                                    }


                                }

                            }

                            @Override
                            public void onCancel() {
                                // 未选择处理逻辑
                            }
                        });
            }
        });





        findViewById(R.id.button4).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mVideoList != null && mVideoList.size() != 0) {
                    Intent intent = new Intent(HomeActivity.this, TikTokActivity.class);
                    intent.putExtra("list", (Serializable) mVideoList);
                    startActivity(intent);
                } else {
                    Toast.makeText(HomeActivity.this, "列表为空！", Toast.LENGTH_SHORT).show();
                }
            }
        });

        findViewById(R.id.button5).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mVideoList != null && mVideoList.size() != 0) {
                    Intent intent = new Intent(HomeActivity.this, ActivityTikTok.class);
                    intent.putExtra("list", (Serializable) mVideoList);
                    startActivity(intent);
                } else {
                    Toast.makeText(HomeActivity.this, "列表为空！", Toast.LENGTH_SHORT).show();
                }
            }
        });


        findViewById(R.id.button6).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 引导用户前往系统设置开启权限
                Intent intent = new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                startActivity(intent);
            }
        });


        // 检查是否已拥有权限
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            if (!Environment.isExternalStorageManager()) {
                // 引导用户前往系统设置开启权限
                Intent intent = new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                startActivity(intent);
            } else {
                // 已有权限，可以进行文件操作
            }
        }


//        String json = "{\"opt\":\"http\",\"data\":{\"random\":108,\"body\":\"{\\\"pay_type_error\\\":0,\\\"my_idol\\\":0,\\\"code\\\":0,\\\"m_room_player\\\":{\\\"id\\\":269638666,\\\"luck_num\\\":null,\\\"is_admin\\\":0,\\\"user_defend\\\":0,\\\"weight\\\":101,\\\"vip_level\\\":0,\\\"sex\\\":1,\\\"room_admin\\\":0,\\\"mystery_man\\\":0,\\\"car_id\\\":0,\\\"menu_id\\\":93,\\\"room_id\\\":10003764,\\\"level\\\":1,\\\"nickname\\\":\\\"可怕蒲公英_ugydjw\\\",\\\"avatar\\\":\\\"\\\\\\/static\\\\\\/upload\\\\\\/avatar\\\\\\/system_v3\\\\\\/01_17_2904_38_45_00_0024_20250321_j143_2736.jpg\\\"},\\\"room\\\":{\\\"id\\\":10003764,\\\"menu_id\\\":101,\\\"live_pay_type\\\":2,\\\"title_id\\\":12,\\\"on_air\\\":1,\\\"attachment_url\\\":\\\"\\\\\\/static\\\\\\/upload\\\\\\/head\\\\\\/27436387f09fd8b9b04646de1272c42843952.jpg\\\",\\\"attachment\\\":12566671,\\\"sex\\\":2,\\\"name\\\":\\\"高颜黑丝女神\uD83D\uDC97\\\",\\\"city\\\":\\\"44\\\",\\\"has_guang_nian\\\":3,\\\"live_in\\\":1,\\\"chess_id\\\":3,\\\"city_show\\\":\\\"深圳市\\\",\\\"live_fee\\\":10},\\\"podcast_room_player\\\":{\\\"id\\\":10003764,\\\"weight\\\":101,\\\"is_admin\\\":0,\\\"mystery_man\\\":0,\\\"user_defend\\\":0,\\\"menu_id\\\":101,\\\"room_admin\\\":0,\\\"sex\\\":2,\\\"car_id\\\":0,\\\"signature\\\":\\\"\\\",\\\"luck_num\\\":null,\\\"avatar\\\":\\\"\\\\\\/static\\\\\\/upload\\\\\\/head\\\\\\/9b358e12b0c49c1f31253d37f489488c62859.jpg\\\",\\\"room_id\\\":10003764,\\\"level\\\":1,\\\"nickname\\\":\\\"高颜黑丝女神\uD83D\uDC97\\\",\\\"vip_level\\\":0},\\\"podcast\\\":{\\\"id\\\":10003764,\\\"short_msg_status\\\":1,\\\"card_contact\\\":\\\"{\\\\\\\"type\\\\\\\":2,\\\\\\\"account\\\\\\\":\\\\\\\"3189\\\\\\\"}\\\",\\\"switch_ctl\\\":0,\\\"short_msg\\\":\\\"邻居家的萝莉四姐妹，精品1V4。\\\",\\\"is_pay_podcast\\\":1,\\\"signature\\\":\\\"解锁私信送福利视频，可约可一一！\\\",\\\"create_time\\\":1620577472,\\\"ban_time\\\":0,\\\"short_msg_open\\\":1,\\\"short_msg_fail_resaon\\\":\\\"\\\",\\\"card_price\\\":1888},\\\"video\\\":{\\\"id\\\":10003764,\\\"seq\\\":12433,\\\"stream_id\\\":139,\\\"pay_scene_count\\\":3997,\\\"defend_count\\\":2,\\\"private_key\\\":\\\"\\\",\\\"live_fee\\\":0,\\\"total_ticket\\\":0,\\\"city\\\":\\\"100\\\",\\\"start_time\\\":1759787573,\\\"name\\\":\\\"高颜黑丝女神\uD83D\uDC97\\\",\\\"open_type\\\":1,\\\"tipoff_times\\\":1,\\\"push_group\\\":\\\"\\\",\\\"player_count\\\":70614,\\\"end_time\\\":0,\\\"vip_count\\\":0,\\\"push_rtmp\\\":\\\"rtmp:\\\\\\/\\\\\\/7au37h4e7srs9897.wrsg40awy4t2.sourcelandchina.com\\\\\\/live\\\\\\/10003764?token=30a9160deda91081dec24b6a42023f92&t=1759873019\\\",\\\"on_air\\\":1,\\\"play_hls\\\":\\\"http:\\\\\\/\\\\\\/yltd86u3tgevaznq.0csp7bqtxeaj.sourcelandchina.com\\\\\\/hls\\\\\\/10003764.m3u8?token=629b275e4b4711e5a04c9fd46d473e83&t=1759895846\\\",\\\"play_flv\\\":\\\"http:\\\\\\/\\\\\\/yltd86u3tgevaznq.0csp7bqtxeaj.sourcelandchina.com\\\\\\/live\\\\\\/flv?app=live&stream=10003764&token=629b275e4b4711e5a04c9fd46d473e83&t=1759895846\\\",\\\"create_time\\\":1621009251,\\\"sort_weight\\\":0,\\\"agora_chan\\\":\\\"\\\",\\\"ticket\\\":41504,\\\"is_agora\\\":1,\\\"play_rtmp\\\":\\\"rtmp:\\\\\\/\\\\\\/yltd86u3tgevaznq.0csp7bqtxeaj.sourcelandchina.com\\\\\\/live\\\\\\/10003764?token=629b275e4b4711e5a04c9fd46d473e83&t=1759895846\\\",\\\"pay_start_time\\\":1759787571,\\\"max_player_count\\\":0,\\\"is_top_weight\\\":0}}\",\"status\":200}}\n";
//
//
//        try {
//            // 解析JSON响应
//            JSONObject root = new JSONObject(json);
//            JSONObject data = root.getJSONObject("data");
//            JSONObject body = new JSONObject(data.getString("body"));
//
//            // 提取podcast对象中的short_msg
//            JSONObject podcast = body.getJSONObject("podcast");
//            String shortMsg = podcast.getString("short_msg");
//
//            // 提取room对象中的name和city_show
//            JSONObject room = body.getJSONObject("room");
//            String name = room.getString("name");
//            String cityShow = room.getString("city_show");
//
//            // 提取video对象中的play_rtmp、play_hls、pay_start_time和play_flv
//            JSONObject video = body.getJSONObject("video");
//            String playRtmp = video.getString("play_rtmp");
//            String playHls = video.getString("play_hls");
//            long StartTime = video.getLong("start_time");
//            String playFlv = video.getString("play_flv");
//
//            // 转换时间戳为可读格式
//            String formattedTime = convertUnixTimestamp(StartTime);
//            // 打印解析结果
//            System.out.println("short_msg: " + shortMsg);
//            System.out.println("name: " + name);
//            System.out.println("city_show: " + cityShow);
//            System.out.println("play_rtmp: " + playRtmp);
//            System.out.println("play_hls: " + playHls);
//            System.out.println("start_time (原始): " + StartTime);
//            System.out.println("start_time (格式化): " + formattedTime);
//            System.out.println("play_flv: " + playFlv);
//
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }


    }

    // 将Unix时间戳转换为可读格式
    private static String convertUnixTimestamp(long timestamp) {
        try {
            // Unix时间戳通常是秒，但Java的Date使用毫秒，所以需要乘以1000
            Date date = new Date(timestamp * 1000L);

            // 创建日期格式化器
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

            // 设置时区（如果需要特定时区）
//            sdf.setTimeZone(TimeZone.getTimeZone("GMT+8")); // 例如，设置为东八区

            // 格式化日期
            return sdf.format(date);
        } catch (Exception e) {
            e.printStackTrace();
            return "时间转换失败";
        }
    }


    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int itemId = item.getItemId();
        if (itemId == R.id.close_float_window) {

            return true;
        } else if (itemId == R.id.clear_cache) {
//            if (ProxyVideoCacheManager.clearAllCache(this)) {
//                Toast.makeText(this, "清除缓存成功", Toast.LENGTH_SHORT).show();
//            }
            return true;
        } else if (itemId == R.id.cpu_info) {
//            CpuInfoActivity.start(this);
            return true;
        }

        if (itemId == R.id.ijk || itemId == R.id.exo || itemId == R.id.media) {
            VideoViewConfig config = VideoViewManager.getConfig();
            try {
                java.lang.reflect.Field mPlayerFactoryField = config.getClass().getDeclaredField("mPlayerFactory");
                mPlayerFactoryField.setAccessible(true);
                PlayerFactory<?> playerFactory = null;
                if (itemId == R.id.ijk) {
                    playerFactory = IjkPlayerFactory.create();
                    setTitle(getResources().getString(R.string.app_name) + " (IjkPlayer)");
                } else if (itemId == R.id.exo) {
                    playerFactory = ExoMediaPlayerFactory.create();
                    setTitle(getResources().getString(R.string.app_name) + " (ExoPlayer)");
                } else if (itemId == R.id.media) {
                    playerFactory = AndroidMediaPlayerFactory.create();
                    setTitle(getResources().getString(R.string.app_name) + " (MediaPlayer)");
                }
                mPlayerFactoryField.set(config, playerFactory);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return super.onOptionsItemSelected(item);
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }


}
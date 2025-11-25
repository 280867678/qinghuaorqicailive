package com.example.myapplication.live;


import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;


import java.util.List;

@Deprecated
public class TikTokAdapter extends RecyclerView.Adapter<TikTokAdapter.VideoHolder> {

    private List<LiveBin> videos;

    public TikTokAdapter(List<LiveBin> videos) {
        this.videos = videos;
    }

    private static final String TAG = "TikTokAdapter";

    @Override
    public VideoHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Log.d(TAG, "onCreateViewHolder: ");
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tik_tok, parent, false);
        return new VideoHolder(itemView);
    }

    @Override
    public void onBindViewHolder(final VideoHolder holder, int position) {
        Log.d(TAG, "onBindViewHolder: " + position);
        LiveBin item = videos.get(position);
//        Glide.with(holder.thumb.getContext())
//                .load(item.coverImgUrl)
//                .placeholder(android.R.color.white)
//                .into(holder.thumb);
        holder.mPosition = position;
        holder.mMessage.setText(item.getShort_msg()+"\n"+item.getStartTime());
        holder.mMessage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(holder.itemView.getContext(), "点击了标题", Toast.LENGTH_SHORT).show();
            }
        });

        holder.mTitle.setText(item.getName()+" - "+item.getCityShow());


//        PreloadManager.getInstance(holder.itemView.getContext()).addPreloadTask(item, position);
    }

    @Override
    public void onViewDetachedFromWindow(@NonNull VideoHolder holder) {
        super.onViewDetachedFromWindow(holder);
//        String item = videos.get(holder.mPosition);
//        PreloadManager.getInstance(holder.itemView.getContext()).removePreloadTask(item);
    }

    @Override
    public int getItemCount() {
        return videos.size();
    }

    public static class VideoHolder extends RecyclerView.ViewHolder {

        private ImageView thumb;
        public TikTokView mTikTokView;
        public int mPosition;
        public FrameLayout mPlayerContainer;
        public TextView mTitle;//标题
        public TextView mMessage;//标题

        VideoHolder(View itemView) {
            super(itemView);
            mTikTokView = itemView.findViewById(R.id.tiktok_View);
            thumb = mTikTokView.findViewById(R.id.iv_thumb);
            mTitle = mTikTokView.findViewById(R.id.tv_title);
            mMessage = mTikTokView.findViewById(R.id.tv_message);
            mPlayerContainer = itemView.findViewById(R.id.container);
            itemView.setTag(this);
        }
    }
}

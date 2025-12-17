package com.example.listview;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    ListView chatList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        chatList = findViewById(R.id.chat_list);

        List<Map<String, Object>> data = new ArrayList<>();

        // Пример данных
        for (int i = 1; i <= 10; i++) {
            Map<String, Object> item = new HashMap<>();
            item.put("avatar", R.drawable.avatar_placeholder); // или 0
            item.put("name", "Чат " + i);
            item.put("last_message", "Привет! Это сообщение " + i);
            item.put("time", "14:" + (10+i));
            item.put("unread_count", i % 3); // 0-2
            item.put("is_sent", i % 2 == 0);
            item.put("is_read", i % 2 == 0);
            data.add(item);
        }

        String[] from = {"avatar", "name", "last_message", "time", "unread_count", "is_sent", "is_read"};
        int[] to = {R.id.avatar, R.id.name, R.id.last_message, R.id.time, R.id.unread_count, 0, 0};

        SimpleAdapter adapter = new SimpleAdapter(this, data, R.layout.item_chat, from, to) {
            @Override
            public void setViewText(TextView v, String text) {
                super.setViewText(v, text);
            }

            @Override
            public void setViewImage(ImageView v, int value) {
                super.setViewImage(v, value);
            }

            @Override
            public View getView(int position, View convertView, android.view.ViewGroup parent) {
                View view = super.getView(position, convertView, parent);

                Map<String, Object> item = data.get(position);

                ImageView avatar = view.findViewById(R.id.avatar);
                TextView unreadCount = view.findViewById(R.id.unread_count);
                ImageView status = view.findViewById(R.id.message_status);
                TextView lastMessage = view.findViewById(R.id.last_message);

                // Непрочитанные сообщения
                int count = (int) item.get("unread_count");
                if (count > 0) {
                    unreadCount.setText(String.valueOf(count));
                    unreadCount.setVisibility(View.VISIBLE);
                    status.setVisibility(View.GONE);
                } else {
                    unreadCount.setVisibility(View.GONE);
                    status.setVisibility(View.VISIBLE);

                    boolean isSent = (boolean) item.get("is_sent");
                    boolean isRead = (boolean) item.get("is_read");

                    if (isSent) {
                        if (isRead) {
                            status.setImageResource(R.drawable.ic_double_check);
                        } else {
                            status.setImageResource(R.drawable.ic_check);
                        }
                    } else {
                        status.setVisibility(View.GONE);
                    }
                }

                return view;
            }
        };

        chatList.setAdapter(adapter);
    }
}

package com.example.customadapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Collections;

public class UserListAdapter extends BaseAdapter {
    Context ctx; ArrayList<User> users;
    public User selected = null;

    public UserListAdapter(Context ctx, ArrayList<User> users) {
        this.ctx = ctx;
        this.users = users;
    }

    @Override
    public int getCount() {
        return users.size();
    }

    @Override
    public Object getItem(int position) {
        return users.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        User u = users.get(position);

        convertView = LayoutInflater.from(ctx).
                inflate(R.layout.useritem, parent, false);

        if (u == selected)
            convertView.setBackgroundColor(Color.parseColor("#ff6750a4"));
        else
            convertView.setBackgroundColor(Color.TRANSPARENT);

        ImageView ivUserpic = convertView.findViewById(R.id.userpic);
        TextView tvName = convertView.findViewById(R.id.name);
        TextView tvPhone = convertView.findViewById(R.id.phone);

        tvName.setText(u.name);
        tvPhone.setText(u.phoneNumber);

        switch (u.sex) {
            case MAN: ivUserpic.setImageResource(R.drawable.user_man); break;
            case WOMAN: ivUserpic.setImageResource(R.drawable.user_woman); break;
            case UNKNOWN: ivUserpic.setImageResource(R.drawable.user_unknown); break;
            case CAT: ivUserpic.setImageResource(R.drawable.user_cat); break;
            case PENGUIN: ivUserpic.setImageResource(R.drawable.user_penguin); break;
        }

        return convertView;
    }

    public void sortSex(View view){
        Collections.sort(users, (user1, user2) -> user1.sex.name().compareTo(user2.sex.name()));
    }

    public void sortName(View view){
        Collections.sort(users, (user1, user2) -> user1.name.compareToIgnoreCase(user2.name));
    }

    public void sortPhone(View view){
        Collections.sort(users, (user1, user2) -> user1.phoneNumber.compareTo(user2.phoneNumber));
    }
}
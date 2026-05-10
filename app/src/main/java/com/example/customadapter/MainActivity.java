package com.example.customadapter;

import androidx.appcompat.app.AppCompatActivity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    UserListAdapter adapter;
    ListView listView;
    ArrayList<User> users = new ArrayList<>();
    Button btnSortSex, btnSortName, btnSortPhone, btnAdd;
    EditText etName, etPhone;
    ImageView avatarMan, avatarWoman, avatarUnknown, avatarCat, avatarPenguin;
    Sex selectedSex = Sex.UNKNOWN;
    String borderColor = "#ff6750a4";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.list);

        btnSortSex = findViewById(R.id.sortSex);
        btnSortName = findViewById(R.id.sortName);
        btnSortPhone = findViewById(R.id.sortPhone);
        btnAdd = findViewById(R.id.btnAdd);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);

        avatarMan = findViewById(R.id.avatarMan);
        avatarWoman = findViewById(R.id.avatarWoman);
        avatarUnknown = findViewById(R.id.avatarUnknown);
        avatarCat = findViewById(R.id.avatarCat);
        avatarPenguin = findViewById(R.id.avatarPenguin);

        try {
            InputStream is = getAssets().open("users.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            String json = new String(buffer, "UTF-8");

            JSONArray jsonArray = new JSONArray(json);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject jsonObject = jsonArray.getJSONObject(i);
                User user = new User(
                        jsonObject.getString("name"),
                        jsonObject.getString("phoneNumber"),
                        Sex.valueOf(jsonObject.getString("sex"))
                );
                users.add(user);
            }

        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }

        adapter = new UserListAdapter(this, users);

        listView.setAdapter(adapter);

        btnSortSex.setOnClickListener((View view) -> {
            adapter.sortSex(view);
            adapter.notifyDataSetChanged();
        });

        btnSortName.setOnClickListener((View view) -> {
            adapter.sortName(view);
            adapter.notifyDataSetChanged();
        });

        btnSortPhone.setOnClickListener((View view) -> {
            adapter.sortPhone(view);
            adapter.notifyDataSetChanged();
        });

        listView.setOnItemClickListener(((parent, view, position, id) -> {
            adapter.selected = users.get(position);
            adapter.notifyDataSetChanged();
        }));

        avatarMan.setOnClickListener(view -> {
            selectedSex = Sex.MAN;
        });

        avatarWoman.setOnClickListener(view -> {
            selectedSex = Sex.WOMAN;
        });

        avatarUnknown.setOnClickListener(view -> {
            selectedSex = Sex.UNKNOWN;
        });

        avatarCat.setOnClickListener(view -> {
            selectedSex = Sex.CAT;
        });

        avatarPenguin.setOnClickListener(view -> {
            selectedSex = Sex.PENGUIN;
        });


        btnAdd.setOnClickListener(view -> {

            String name = etName.getText().toString();
            String phone = etPhone.getText().toString();

            if (!name.isEmpty() && !phone.isEmpty()) {

                users.add(new User(name, phone, selectedSex));

                adapter.notifyDataSetChanged();

                etName.setText("");
                etPhone.setText("");
            } else {
                Toast.makeText(this,"Поля должны быть заполнены",Toast.LENGTH_SHORT).show();
            }
        });

        avatarMan.setOnClickListener(view -> {
            clearAvatarSelect();
            view.setBackgroundColor(Color.parseColor(borderColor));
            selectedSex = Sex.MAN;
        });

        avatarWoman.setOnClickListener(view -> {
            clearAvatarSelect();
            view.setBackgroundColor(Color.parseColor(borderColor));
            selectedSex = Sex.WOMAN;
        });

        avatarUnknown.setOnClickListener(view -> {
            clearAvatarSelect();
            view.setBackgroundColor(Color.parseColor(borderColor));
            selectedSex = Sex.UNKNOWN;
        });

        avatarCat.setOnClickListener(view -> {
            clearAvatarSelect();
            view.setBackgroundColor(Color.parseColor(borderColor));
            selectedSex = Sex.CAT;
        });

        avatarPenguin.setOnClickListener(view -> {
            clearAvatarSelect();
            view.setBackgroundColor(Color.parseColor(borderColor));
            selectedSex = Sex.PENGUIN;
        });
    }

    private void clearAvatarSelect(){
        avatarMan.setBackgroundColor(Color.TRANSPARENT);
        avatarWoman.setBackgroundColor(Color.TRANSPARENT);
        avatarUnknown.setBackgroundColor(Color.TRANSPARENT);
        avatarCat.setBackgroundColor(Color.TRANSPARENT);
        avatarPenguin.setBackgroundColor(Color.TRANSPARENT);
    }
}
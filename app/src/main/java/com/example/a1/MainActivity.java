package com.example.a1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import com.example.a1.databinding.ActivityMainBinding;
import com.example.a1.models.User;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        ActivityMainBinding binding = DataBindingUtil.setContentView(this, R.layout.activity_main);

        User user = new User("", "", 0, "");
        binding.setUser(user);

        binding.buttonSubmit.setOnClickListener(v -> {
            if (user.getFirstName().isEmpty() || user.getLastName().isEmpty() || user.getPassportNo().isEmpty()) {
                Snackbar.make(v, "Заповніть поля", Snackbar.LENGTH_SHORT).show();
                return;
            }

            String info = "Користувач: " + user.getFirstName() + " " + user.getLastName() +
                    ", Вік: " + user.getAge() + ", Паспорт: " + user.getPassportNo();

            Snackbar.make(v, info, Snackbar.LENGTH_LONG).show();
        });
    }
}
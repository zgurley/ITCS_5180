package com.example.assignment3;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class UpdateUserActivity extends AppCompatActivity{
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_update_user);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        User user = (User) getIntent().getSerializableExtra("PROFILEDATA");

        EditText nameInput = findViewById(R.id.editUserTextName);
        EditText emailInput = findViewById(R.id.editUserTextEmail);
        RadioGroup roleGroup = findViewById(R.id.radioGroupEditUser);

        if (user != null) {
            nameInput.setText(user.getName());
            emailInput.setText(user.getEmail());

            String role = user.getRole();

            // Loop through the RadioGroup's children to find the matching role
            for (int i = 0; i < roleGroup.getChildCount(); i++) {
                if (roleGroup.getChildAt(i) instanceof RadioButton) {
                    RadioButton radioButton = (RadioButton) roleGroup.getChildAt(i);
                    if (radioButton.getText().toString().equals(role)) {
                        radioButton.setChecked(true);
                        break;
                    }
                }
            }
        }

        findViewById(R.id.buttonCancelUpdate).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(UpdateUserActivity.this, ProfileActivity.class);
                User user = (User) getIntent().getSerializableExtra("PROFILEDATA");
                intent.putExtra("PROFILEDATA", user);
                startActivity(intent);
                finish();
            }
        });

        findViewById(R.id.buttonSubmitEditUser).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

//                EditText nameText = findViewById(R.id..);
//                EditText emailText = findViewById(R.id.editUserTextEmail);
//                RadioGroup radioGroup = findViewById(R.id.radioGroup);

                String name = nameInput.getText().toString();
                String email = emailInput.getText().toString();
                String role = "";
                int radioOption = roleGroup.getCheckedRadioButtonId();
                if (radioOption != -1) {
                    RadioButton selectedButton = findViewById(radioOption);
                    role = selectedButton.getText().toString();
                } else {
                    Toast.makeText(getApplicationContext(), "Please select your role", Toast.LENGTH_SHORT).show();
                }

                if(name.isBlank()) {
                    Toast.makeText(getApplicationContext(), "Please enter your Name", Toast.LENGTH_SHORT).show();

                }

                if (email.isBlank()) {
                    Toast.makeText(getApplicationContext(), "Please enter your Email", Toast.LENGTH_SHORT).show();
                }

                if (!name.isBlank() && !email.isBlank() && !role.isBlank()) {
                    User user = new User(name, email, role);
                    Intent intent = new Intent(UpdateUserActivity.this, ProfileActivity.class);
                    intent.putExtra("USERDATA", user);
                    startActivity(intent);
                    finish();
                }
            }
        });
    }
}


package com.example.myapplication;

import android.os.Bundle;
import android.content.Intent;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    EditText etForgotEmail;
    Button btnResetPassword;
    TextView tvBackLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forget_password);

        etForgotEmail = findViewById(R.id.etForgotEmail);
        btnResetPassword = findViewById(R.id.btnResetPassword);
        tvBackLogin = findViewById(R.id.tvBackLogin);

        // Reset Password Button
        btnResetPassword.setOnClickListener(v -> {

            String email = etForgotEmail.getText().toString().trim();

            if (email.isEmpty()) {
                etForgotEmail.setError("Enter your email");
            }
            else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etForgotEmail.setError("Enter a valid email");
            }
            else {
                Intent intent = new Intent(
                        ForgotPasswordActivity.this,
                        ResetPasswordActivity.class
                );
                startActivity(intent);
            }
        });

        // Back to Log in
        tvBackLogin.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ForgotPasswordActivity.this,
                    LoginActivity.class
            );
            startActivity(intent);
            finish();
        });
    }
}

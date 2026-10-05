package com.example.asha_lab.ui.theme;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.asha_lab.R;

public class DashboardActivity extends AppCompatActivity {
    TextView txtDashboardData, txtDashboard;
    AppCompatButton btnBacktologin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.dashboard_layout);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        findViews();
    }

    private void findViews() {
        txtDashboard = findViewById(R.id.txtDashboard);
        txtDashboardData = findViewById(R.id.txtDashboardData);
        btnBacktologin = findViewById(R.id.btnBacktologin);
        Intent intent = getIntent();
        String email = intent.getStringExtra("Email");
        String password = intent.getStringExtra("password");
        String message = intent.getStringExtra("Message");
        txtDashboardData.setText("Email: " + email + "\nPassword: " + password + "\n\n" + message);
        btnBacktologin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.putExtra("Result", "Returned to Login from Dashboard");
                setResult(RESULT_OK, intent);
                finish();
                Intent loginIntent = new Intent(DashboardActivity.this, LoginActivity.class); // Change LoginActivity to your actual login class name
                loginIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(loginIntent);
                finish();
            }
        });
    }
}
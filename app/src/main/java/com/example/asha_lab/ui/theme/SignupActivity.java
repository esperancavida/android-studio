package com.example.asha_lab.ui.theme;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.asha_lab.R;

public class SignupActivity extends AppCompatActivity {
    TextView txtWelcomeToRegister, txtFullName, txtEmail, txtPassword, txtConfirmpassword, txtAlreadyHaveAnAccount, txtlogin;
    EditText edtFullName, edtemail, edtpassword, edtConfirmpassword;
    AppCompatButton btnregister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.signup_layout);
        String dataResult=getIntent().getStringExtra("Data");//data  fetch
        Toast.makeText(SignupActivity.this, dataResult, Toast.LENGTH_SHORT).show();
        //example@gmail.com value is shown in signup page
        btnregister=findViewById(R.id.btnregister);
        btnregister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent();
                intent.putExtra("Result","Result has been returned");
                setResult(RESULT_OK,intent);
                finish();
            }
        });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void findViews() {
        edtFullName = findViewById(R.id.edtFullName);
        edtemail = findViewById(R.id.edtEmail);
        edtpassword = findViewById(R.id.edtPassword);
        edtConfirmpassword = findViewById(R.id.edtConfirmpassword);
        txtConfirmpassword = findViewById(R.id.txtConfirmpassword);
        txtFullName = findViewById(R.id.txtFullName);
        txtEmail = findViewById(R.id.txtEmail);
        txtWelcomeToRegister = findViewById(R.id.txtWelcomeToRegister);
        txtAlreadyHaveAnAccount = findViewById(R.id.txtAlreadyHaveAnAccount);
        txtPassword = findViewById(R.id.txtPassword);
        txtlogin = findViewById(R.id.txtlogin);
        btnregister = findViewById(R.id.btnregister);
    }
}
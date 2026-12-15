package com.example.asha_lab.ui.theme;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.asha_lab.R;

//public class LoginActivity extends AppCompatActivity implements PopupMenu.OnMenuItemClickListener, View.OnClickListener {
public class LoginActivity extends AppCompatActivity
        implements View.OnClickListener {
    TextView txtWelcomeLogin, txtEmail, txtPassword, txtForgetPassword, txtDontHaveAnAccount, txtSignup;
    EditText edtEmail, edtPassword;
    AppCompatButton btnLogin;
    CheckBox chkRememberMe;
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.login_layout);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        findViews();
        initToolbar();
    }

    private void initToolbar() {//adding custom toolbar
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(true);
        getSupportActionBar().setTitle("Login");
        // Old toolbar navigation icon code
        // getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        // getSupportActionBar().setHomeAsUpIndicator(R.drawable.menu_icon24);
    }

//    @Override
//    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
//        super.onCreateContextMenu(menu, v, menuInfo);
//        if (v.getId() == R.id.btnLogin) {
//            MenuInflater inflater = getMenuInflater();
//            inflater.inflate(R.menu.toolbar_menu, menu);
//        }
//    }
//
//    @Override
//    public boolean onCreateOptionsMenu(Menu menu) {
//        getMenuInflater().inflate(R.menu.toolbar_menu, menu);
//        return super.onCreateOptionsMenu(menu);
//    }
//
//    @Override
//    public boolean onContextItemSelected(@NonNull MenuItem item) {
//        if (item.getItemId() == R.id.user) {
//            Toast.makeText(this, "User icon is clicked", Toast.LENGTH_SHORT).show();
//        } else if (item.getItemId() == R.id.notification) {
//            Toast.makeText(this, "Notification icon is clicked", Toast.LENGTH_SHORT).show();
//        } else if (item.getItemId() == R.id.contact) {
//            Toast.makeText(this, "Contact icon is clicked", Toast.LENGTH_SHORT).show();
//        } else if (item.getItemId() == R.id.home) {
//            Toast.makeText(this, "Home icon is clicked", Toast.LENGTH_SHORT).show();
//        }
//        return super.onContextItemSelected(item);
//    }
//
//    private void showPopMenu() {
//        PopupMenu popupMenu = new PopupMenu(this, txtForgetPassword);
//        popupMenu.inflate(R.menu.toolbar_menu);
//        popupMenu.setOnMenuItemClickListener(this);
//        popupMenu.show();
//    }
//
//    @Override
//    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
//        if (item.getItemId() == android.R.id.home) {//default id-home
//            Toast.makeText(this, "Menu icon is clicked", Toast.LENGTH_SHORT).show();
//
//        } else if (item.getItemId() == R.id.user) {
//            Toast.makeText(this, "User icon is clicked", Toast.LENGTH_SHORT).show();
//        } else if (item.getItemId() == R.id.notification) {
//            Toast.makeText(this, "Notification icon is clicked", Toast.LENGTH_SHORT).show();
//        } else if (item.getItemId() == R.id.contact) {
//            Toast.makeText(this, "Contact icon is clicked", Toast.LENGTH_SHORT).show();
//        } else if (item.getItemId() == R.id.home) {
//            Toast.makeText(this, "Home icon is clicked", Toast.LENGTH_SHORT).show();
//        }
//        return super.onOptionsItemSelected(item);
//    }

    private void findViews() {
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        txtEmail = findViewById(R.id.txtEmail);
        txtWelcomeLogin = findViewById(R.id.txtWelcomeLogin);
        txtDontHaveAnAccount = findViewById(R.id.txtDontHaveAnAccount);
        txtPassword = findViewById(R.id.txtPassword);
        txtForgetPassword = findViewById(R.id.txtForgetPassword);
        txtSignup = findViewById(R.id.txtSignup);
        chkRememberMe = findViewById(R.id.chkRememberMe);
        btnLogin = findViewById(R.id.btnLogin);
//        --------xxxxxx------
//        registerForContextMenu(btnLogin);
//        --------xxxxxx------
//        txtSignup.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(LoginActivity.this, SignupActivity.class);
//                intent.putExtra("Data", "example@gmail.com");//mapping-key-value pair
//                //method overloading
//                signupResultLauncher.launch(intent);
//                //startActivity(intent);
//                //finish();//doesn't stay in stack
//                //before-login->signup when clicked back signup->login->app exit
//                //after-login->signup when clicked back app is exited
//
//            }
//        });
//        btnLogin.setOnClickListener(new View.OnClickListener() {//implements interface
//            @Override
//            public void onClick(View v) {//interface
//                String email = edtEmail.getText().toString().trim();
//                String password = edtPassword.getText().toString().trim();
//                if (email.isEmpty()) {
//                    Toast.makeText(LoginActivity.this, "Email address can't be empty", Toast.LENGTH_SHORT).show();
//                } else if (password.isEmpty()) {
//                    Toast.makeText(LoginActivity.this, "Password can't be empty", Toast.LENGTH_SHORT).show();
//                } else {
//                    Toast.makeText(LoginActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();
//                    Intent intent = new Intent(LoginActivity.this, DashboardActivity.class);
//                    intent.putExtra("Email", edtEmail.getText().toString());
//                    intent.putExtra("password", edtPassword.getText().toString());
//                    intent.putExtra("Message", "Login credentials recorded successfully!");
//                    dashboardResultLauncher.launch(intent);
//                }
//            }
//
//
//        });
        txtForgetPassword.setOnClickListener(this);
        txtSignup.setOnClickListener(this);
        btnLogin.setOnClickListener(this);
    }

//
// SIGNUP ACTIVITY RESULT
ActivityResultLauncher<Intent> signupResultLauncher =
        registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),

                new ActivityResultCallback<ActivityResult>() {

                    @Override
                    public void onActivityResult(ActivityResult activityResult) {

                        if (activityResult.getResultCode() == RESULT_OK
                                && activityResult.getData() != null) {

                            String data = activityResult.getData()
                                    .getStringExtra("Result");

                            Toast.makeText(
                                    LoginActivity.this,
                                    data,
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }
                });


    // DASHBOARD ACTIVITY RESULT
    ActivityResultLauncher<Intent> dashboardResultLauncher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),

                    new ActivityResultCallback<ActivityResult>() {

                        @Override
                        public void onActivityResult(ActivityResult activityResult) {

                            if (activityResult.getResultCode() == RESULT_OK
                                    && activityResult.getData() != null) {

                                String data = activityResult.getData()
                                        .getStringExtra("Result");

                                Toast.makeText(
                                        LoginActivity.this,
                                        data,
                                        Toast.LENGTH_SHORT
                                ).show();
                            }
                        }
                    });

//    @Override
//    public boolean onMenuItemClick(MenuItem item) {
//        if (item.getItemId() == R.id.user) {
//            Toast.makeText(this, "User icon is clicked", Toast.LENGTH_SHORT).show();
//        } else if (item.getItemId() == R.id.notification) {
//            Toast.makeText(this, "Notification icon is clicked", Toast.LENGTH_SHORT).show();
//        } else if (item.getItemId() == R.id.contact) {
//            Toast.makeText(this, "Contact icon is clicked", Toast.LENGTH_SHORT).show();
//        } else if (item.getItemId() == R.id.home) {
//            Toast.makeText(this, "Home icon is clicked", Toast.LENGTH_SHORT).show();
//        }
//        return false;
//    }
// BUTTON CLICK EVENTS
    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.btnLogin) {

            String email = edtEmail.getText().toString().trim();

            String password = edtPassword.getText().toString().trim();

            if (email.isEmpty()) {

                Toast.makeText(LoginActivity.this,
                        "Email address can't be empty",
                        Toast.LENGTH_SHORT).show();

            } else if (password.isEmpty()) {

                Toast.makeText(LoginActivity.this,
                        "Password can't be empty",
                        Toast.LENGTH_SHORT).show();

            } else {

                Toast.makeText(LoginActivity.this,
                        "Login Successful",
                        Toast.LENGTH_SHORT).show();

                Intent dashboardIntent = new Intent(
                        LoginActivity.this, ProductListViewActivity.class);

                dashboardIntent.putExtra("Email", email);

                dashboardIntent.putExtra("password", password);

                dashboardIntent.putExtra(
                        "Message",
                        "Login credentials recorded successfully!");

                dashboardResultLauncher.launch(dashboardIntent);
            }

        } else if (view.getId() == R.id.txtSignup) {

            Intent signupIntent = new Intent(
                    LoginActivity.this, SignupActivity.class);

            signupIntent.putExtra("Data", "example@gmail.com");

            signupResultLauncher.launch(signupIntent);

        } else if (view.getId() == R.id.txtForgetPassword) {

            Toast.makeText(LoginActivity.this,
                    "Forgot Password Clicked",
                    Toast.LENGTH_SHORT).show();
        }
    }
    }
//        if (view.getId() == R.id.btnLogin) {
//            Intent intent = new Intent(LoginActivity.this, SignupActivity.class);
//            intent.putExtra("Data", "example@gmail.com");//mapping-key-value pair
//            //method overloading
//            signupResultLauncher.launch(intent);
//            String email = edtEmail.getText().toString().trim();
//            String password = edtPassword.getText().toString().trim();
//            if (email.isEmpty()) {
//                Toast.makeText(LoginActivity.this, "Email address can't be empty", Toast.LENGTH_SHORT).show();
//            } else if (password.isEmpty()) {
//                Toast.makeText(LoginActivity.this, "Password can't be empty", Toast.LENGTH_SHORT).show();
//            } else {
//                Toast.makeText(LoginActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();
//                Intent DashbaordIntent = new Intent(LoginActivity.this, DashboardActivity.class);
//                intent.putExtra("Email", edtEmail.getText().toString());
//                intent.putExtra("password", edtPassword.getText().toString());
//                intent.putExtra("Message", "Login credentials recorded successfully!");
//                dashboardResultLauncher.launch(intent);
//            }
//        }
//        else if(view.getId()==R.id.txtSignup){
//            Intent SignupIntent = new Intent(LoginActivity.this, SignupActivity.class);
//            SignupIntent.putExtra("Data", "example@gmail.com");//mapping-key-value pair
//            //method overloading
//            signupResultLauncher.launch(SignupIntent);
//        }
//        else if(view.getId()==R.id.txtForgetPassword){
//            showPopMenu();
//        }
//    }

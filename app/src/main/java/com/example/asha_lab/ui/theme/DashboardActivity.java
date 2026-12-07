package com.example.asha_lab.ui.theme;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.PopupMenu;
import androidx.appcompat.widget.Toolbar;

import com.example.asha_lab.R;

public class DashboardActivity extends AppCompatActivity  implements PopupMenu.OnMenuItemClickListener {

    AppCompatButton btnOptions, btnContext, btnPopup, btnBacktologin;
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

//        EdgeToEdge.enable(this);
        setContentView(R.layout.dashboard_layout);
        // FIND VIEWS
        toolbar = findViewById(R.id.toolbar);

        btnOptions = findViewById(R.id.btnOptions);

        btnContext = findViewById(R.id.btnContext);

        btnPopup = findViewById(R.id.btnPopup);

        btnBacktologin = findViewById(R.id.btnBacktologin);

        // SET CUSTOM TOOLBAR
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Dashboard");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // REGISTER CONTEXT MENU
        registerForContextMenu(btnContext);

        // OPTIONS MENU BUTTON
        btnOptions.setOnClickListener(v -> {
            toolbar.showOverflowMenu();
        });

        // CONTEXT MENU BUTTON
        // Clicking the button displays the Context Menu.
        btnOptions.setOnClickListener(v -> {
            openOptionsMenu();
        });

        // POPUP MENU BUTTON
        btnPopup.setOnClickListener(v -> {
            showPopupMenu();
        });

        // BACK TO LOGIN BUTTON
        btnBacktologin.setOnClickListener(v -> {
            backToLogin();
        });
//        ViewCompat.setOnApplyWindowInsetsListener(
//                findViewById(R.id.main), (v, insets) -> {
//
//                    Insets systemBars = insets.getInsets(
//                            WindowInsetsCompat.Type.systemBars());
//
//                    v.setPadding(
//                            systemBars.left,
//                            systemBars.top,
//                            systemBars.right,
//                            systemBars.bottom);
//
//                    return insets;
//                });
//
//        findViews();
//        initToolbar();

//        // Options menu button
//        btnOptions.setOnClickListener(v -> toolbar.showOverflowMenu());
//
//        // Popup menu button
//        btnPopup.setOnClickListener(v -> showPopupMenu());
//
//        // Back to Login button
//        btnBacktologin.setOnClickListener(v -> backToLogin());
    }
    // =========================================
    // 1. OPTIONS MENU
    // =========================================

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        MenuInflater inflater = getMenuInflater();

        inflater.inflate(R.menu.toolbar_menu, menu);

        return true;
    }


    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        // TOOLBAR BACK ARROW
        if (id == android.R.id.home) {
            backToLogin();
            return true;
        }

        if (id == R.id.Home) {

            openPage(
                    "Home",
                    "Welcome to the Home Page!",
                    android.R.drawable.ic_menu_view
            );

            return true;

        } else if (id == R.id.Profile) {

            openPage(
                    "Profile",
                    "This is your Profile Page.",
                    android.R.drawable.ic_menu_myplaces
            );

            return true;

        } else if (id == R.id.Settings) {

            openPage(
                    "Settings",
                    "Manage your application settings here.",
                    android.R.drawable.ic_menu_preferences
            );

            return true;
        }

        return super.onOptionsItemSelected(item);
    }


    // =========================================
    // 2. CONTEXT MENU
    // =========================================

    @Override
    public void onCreateContextMenu(
            ContextMenu menu,
            View v,
            ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);
        if (v.getId() == R.id.btnContext) {
            menu.setHeaderTitle("Select Context Menu");

            getMenuInflater().inflate(R.menu.context_menu, menu);
        }

//        if (v.getId() == R.id.btnContext) {
//
//            menu.setHeaderTitle("Select Context Menu");
//
//            MenuInflater inflater = getMenuInflater();
//
//            inflater.inflate(R.menu.context_menu, menu);
//        }
    }


    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.contextEdit) {

            openPage(
                    "Edit",
                    "This is the Edit Page.",
                    android.R.drawable.ic_menu_edit
            );

            return true;

        } else if (id == R.id.contextShare) {

            openPage(
                    "Share",
                    "This is the Share Page.",
                    android.R.drawable.ic_menu_share
            );

            return true;

        } else if (id == R.id.contextDelete) {

            openPage(
                    "Delete",
                    "This is the Delete Page.",
                    android.R.drawable.ic_menu_delete
            );

            return true;
        }

        return super.onContextItemSelected(item);
    }


    // =========================================
    // 3. POPUP MENU
    // =========================================

    private void showPopupMenu() {

        PopupMenu popupMenu = new PopupMenu(this, btnPopup);

        popupMenu.inflate(R.menu.popup_menu);

        popupMenu.setOnMenuItemClickListener(this);

        popupMenu.show();
    }


    @Override
    public boolean onMenuItemClick(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.popupAbout) {

            openPage(
                    "About",
                    "Information about this application.",
                    android.R.drawable.ic_menu_info_details
            );

            return true;

        } else if (id == R.id.popupHelp) {

            openPage(
                    "Help",
                    "Help and support page.",
                    android.R.drawable.ic_menu_help
            );

            return true;

        } else if (id == R.id.popupContact) {

            openPage(
                    "Contact",
                    "Contact us for more information.",
                    android.R.drawable.ic_menu_call
            );

            return true;
        }

        return false;
    }


    // =========================================
    // COMMON METHOD TO OPEN DIFFERENT PAGES
    // =========================================

    private void openPage(String title, String description, int icon) {

        Intent intent = new Intent(
                DashboardActivity.this,
                DetailActivity.class
        );

        intent.putExtra("pageTitle", title);

        intent.putExtra("pageDescription", description);

        intent.putExtra("pageIcon", icon);

        startActivity(intent);
    }


    // =========================================
    // BACK TO LOGIN
    // =========================================

    private void backToLogin() {

        Intent resultIntent = new Intent();

        resultIntent.putExtra(
                "Result",
                "Returned to Login Successfully!"
        );

        // Send result to LoginActivity
        setResult(RESULT_OK, resultIntent);

        // Close Dashboard and return to LoginActivity
        finish();
    }

}
//    // FIND VIEWS
//    private void findViews() {
//
//        btnOptions = findViewById(R.id.btnOptions);
//        btnContext = findViewById(R.id.btnContext);
//        btnPopup = findViewById(R.id.btnPopup);
//        btnBacktologin = findViewById(R.id.btnBacktologin);
//    }
//
//    // CUSTOM TOOLBAR
//    private void initToolbar() {
//
//        toolbar = findViewById(R.id.toolbar);
//
//        setSupportActionBar(toolbar);
//
//        if (getSupportActionBar() != null) {
//            getSupportActionBar().setTitle("My Dashboard");
//            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
//        }
//
//        toolbar.setNavigationIcon(
//                android.R.drawable.ic_media_previous);
//
//        toolbar.setNavigationOnClickListener(v -> backToLogin());
//    }
//
//    // 1. OPTIONS MENU
//
//    @Override
//    public boolean onCreateOptionsMenu(Menu menu) {
//
//        getMenuInflater().inflate(R.menu.toolbar_menu, menu);
//
//        return true;
//    }
//
//    @Override
//    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
//
//        int id = item.getItemId();
//
//        if (id == R.id.Home) {
//
//            openPage("Home", "Welcome to the Home Page!",
//                    android.R.drawable.ic_menu_view);
//
//            return true;
//
//        } else if (id == R.id.Profile) {
//
//            openPage("Profile", "This is your Profile Page.",
//                    android.R.drawable.ic_menu_myplaces);
//
//            return true;
//
//        } else if (id == R.id.Settings) {
//
//            openPage("Settings", "Manage your application settings here.",
//                    android.R.drawable.ic_menu_preferences);
//
//            return true;
//        }
//
//        return super.onOptionsItemSelected(item);
//    }
//
//    // 2. CONTEXT MENU
//
//    @Override
//    public void onCreateContextMenu(
//            ContextMenu menu, View v,
//            ContextMenu.ContextMenuInfo menuInfo) {
//
//        super.onCreateContextMenu(menu, v, menuInfo);
//
//        if (v.getId() == R.id.btnContext) {
//
//            menu.setHeaderTitle("Select Context Menu");
//
//            MenuInflater inflater = getMenuInflater();
//
//            inflater.inflate(R.menu.context_menu, menu);
//        }
//    }
//
//    @Override
//    public boolean onContextItemSelected(@NonNull MenuItem item) {
//
//        int id = item.getItemId();
//
//        if (id == R.id.contextEdit) {
//
//            openPage("Edit", "This is the Edit Page.",
//                    android.R.drawable.ic_menu_edit);
//
//            return true;
//
//        } else if (id == R.id.contextShare) {
//
//            openPage("Share", "This is the Share Page.",
//                    android.R.drawable.ic_menu_share);
//
//            return true;
//
//        } else if (id == R.id.contextDelete) {
//
//            openPage("Delete", "This is the Delete Page.",
//                    android.R.drawable.ic_menu_delete);
//
//            return true;
//        }
//
//        return super.onContextItemSelected(item);
//    }
//
//    // 3. POPUP MENU
//
//    private void showPopupMenu() {
//
//        PopupMenu popupMenu = new PopupMenu(this, btnPopup);
//
//        popupMenu.inflate(R.menu.popup_menu);
//
//        popupMenu.setOnMenuItemClickListener(this);
//
//        popupMenu.show();
//    }
//
//    @Override
//    public boolean onMenuItemClick(MenuItem item) {
//
//        int id = item.getItemId();
//
//        if (id == R.id.popupAbout) {
//
//            openPage("About", "Information about this application.",
//                    android.R.drawable.ic_menu_info_details);
//
//            return true;
//
//        } else if (id == R.id.popupHelp) {
//
//            openPage("Help", "Help and support page.",
//                    android.R.drawable.ic_menu_help);
//
//            return true;
//
//        } else if (id == R.id.popupContact) {
//
//            openPage("Contact", "Contact us for more information.",
//                    android.R.drawable.ic_menu_call);
//
//            return true;
//        }
//
//        return false;
//    }
//
//    // COMMON METHOD TO OPEN DIFFERENT PAGES
//
//    private void openPage(String title, String description, int icon) {
//
//        Intent intent = new Intent(
//                DashboardActivity.this, DetailActivity.class);
//
//        intent.putExtra("pageTitle", title);
//        intent.putExtra("pageDescription", description);
//        intent.putExtra("pageIcon", icon);
//
//        startActivity(intent);
//    }
//
//    // BACK TO LOGIN
//
//    private void backToLogin() {
//
//        Intent intent = new Intent(
//                DashboardActivity.this, LoginActivity.class);
//
//        intent.setFlags(
//                Intent.FLAG_ACTIVITY_CLEAR_TOP |
//                        Intent.FLAG_ACTIVITY_SINGLE_TOP);
//
//        startActivity(intent);
//
//        finish();
//    }

//    TextView txtDashboardData, txtDashboard;
//    AppCompatButton btnBacktologin;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.dashboard_layout);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
//        findViews();
//    }
//
//    private void findViews() {
//        txtDashboard = findViewById(R.id.txtDashboard);
//        txtDashboardData = findViewById(R.id.txtDashboardData);
//        btnBacktologin = findViewById(R.id.btnBacktologin);
//        Intent intent = getIntent();
//        String email = intent.getStringExtra("Email");
//        String password = intent.getStringExtra("password");
//        String message = intent.getStringExtra("Message");
//        txtDashboardData.setText("Email: " + email + "\nPassword: " + password + "\n\n" + message);
//        btnBacktologin.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent();
//                intent.putExtra("Result", "Returned to Login from Dashboard");
//                setResult(RESULT_OK, intent);
//                finish();
//                Intent loginIntent = new Intent(DashboardActivity.this, LoginActivity.class); // Change LoginActivity to your actual login class name
//                loginIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
//                startActivity(loginIntent);
//                finish();
//            }
//        });
//    }

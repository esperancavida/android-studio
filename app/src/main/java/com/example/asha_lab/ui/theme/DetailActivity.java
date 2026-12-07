package com.example.asha_lab.ui.theme;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.asha_lab.R;

public class DetailActivity extends AppCompatActivity {
    Toolbar toolbar;
    TextView txtPageTitle, txtPageDescription;
    ImageView imgPageIcon;
    AppCompatButton btnBack;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.detail_layout);

        // FIND VIEWS
        toolbar = findViewById(R.id.toolbar);

        txtPageTitle = findViewById(R.id.txtPageTitle);
        txtPageDescription = findViewById(R.id.txtPageDescription);

        imgPageIcon = findViewById(R.id.imgPageIcon);

        btnBack = findViewById(R.id.btnBack);

        // SET TOOLBAR
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // RECEIVE DATA FROM DASHBOARD ACTIVITY
        String title = getIntent().getStringExtra("pageTitle");

        String description =
                getIntent().getStringExtra("pageDescription");

        int icon = getIntent().getIntExtra(
                "pageIcon",
                android.R.drawable.ic_menu_view
        );

        // DISPLAY RECEIVED DATA
        if (title != null) {
            txtPageTitle.setText(title);
            toolbar.setTitle(title);
        }

        if (description != null) {
            txtPageDescription.setText(description);
        }

        imgPageIcon.setImageResource(icon);

        // BACK TO DASHBOARD BUTTON
        btnBack.setOnClickListener(v -> finish());
    }
    // =========================================
    // TOOLBAR BACK ARROW
    // =========================================

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        if (item.getItemId() == android.R.id.home) {

            // Close DetailActivity and return to Dashboard
            finish();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
//    private void findViews() {
//
//        txtPageTitle = findViewById(R.id.txtPageTitle);
//
//        txtPageDescription =
//                findViewById(R.id.txtPageDescription);
//
//        imgPageIcon = findViewById(R.id.imgPageIcon);
//
//        btnBack = findViewById(R.id.btnBack);
//    }
//}
//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_detail);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
//    }

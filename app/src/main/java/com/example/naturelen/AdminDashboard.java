package com.example.naturelen;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

public class AdminDashboard extends AppCompatActivity {

    DrawerLayout drawer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        drawer = findViewById(R.id.drawerLayout);

        setupHeader();
        setupQuickActions();
        setupNotifications();
        setupMenu();
        setupSidebar();
    }

    // Header: back, sidebar button, notification bell, admin profile
    private void setupHeader() {
        findViewById(R.id.tvBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnMenu).setOnClickListener(v -> drawer.openDrawer(GravityCompat.START));
        soon(R.id.btnNotif, "Notifications");
        soon(R.id.btnAdminProfile, "Admin profile");
    }

    // Quick action cards
    private void setupQuickActions() {
        soon(R.id.qaAdd, "Add New Species");
        soon(R.id.qaUsers, "Manage Users");
        soon(R.id.qaCategories, "Manage Categories");
        soon(R.id.qaReports, "View Reports");
        soon(R.id.qaFeedback, "View Feedback");
    }

    private void setupNotifications() {
        findViewById(R.id.tvMarkRead).setOnClickListener(v ->
                toast("All notifications marked as read"));
    }

    // Existing Manage section (unchanged behaviour)
    private void setupMenu() {
        soon(R.id.rowUsers, "Manage Users");
        soon(R.id.rowFlowers, "Plants and Animals");
        soon(R.id.rowHistory, "Scan History");
        soon(R.id.rowSettings, "Settings");
        findViewById(R.id.btnLogout).setOnClickListener(v -> logout());
    }

    // Sidebar
    private void setupSidebar() {
        findViewById(R.id.sideDashboard).setOnClickListener(v ->
                drawer.closeDrawer(GravityCompat.START));
        soon(R.id.sideUsers, "Manage Users");
        soon(R.id.sideSpecies, "Plants and Animals");
        soon(R.id.sideCategories, "Categories");
        soon(R.id.sideReports, "Reports");
        soon(R.id.sideFeedback, "Feedback");
        soon(R.id.sideHistory, "Scan History");
        soon(R.id.sideSettings, "Settings");
        findViewById(R.id.sideLogout).setOnClickListener(v -> logout());
    }

    private void logout() {
        Intent intent = new Intent(AdminDashboard.this, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }

    private void soon(int viewId, String name) {
        findViewById(viewId).setOnClickListener(v -> {
            drawer.closeDrawer(GravityCompat.START);
            toast(name + " coming soon");
        });
    }

    private void toast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}

package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.PopupMenu;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    TextView cardProfile, cardSettings, cardNotifications, cardHelp;
    Button btnLogout;
    ListView listViewItems;
    Toolbar toolbar;

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    ActionBarDrawerToggle drawerToggle;

    ArrayList<AppItem> items;
    AppItemAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Toolbar
        toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Navigation Drawer
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);

        drawerToggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                toolbar,
                R.string.drawer_open,
                R.string.drawer_close
        );

        drawerLayout.addDrawerListener(drawerToggle);
        drawerToggle.syncState();

        // Dashboard Views
        cardProfile = findViewById(R.id.cardProfile);
        cardSettings = findViewById(R.id.cardSettings);
        cardNotifications = findViewById(R.id.cardNotifications);
        cardHelp = findViewById(R.id.cardHelp);
        btnLogout = findViewById(R.id.btnLogout);
        listViewItems = findViewById(R.id.listViewItems);

        // Load Data
        items = DataSource.getItems();
        adapter = new AppItemAdapter(this, items);
        listViewItems.setAdapter(adapter);

        // Context Menu
        registerForContextMenu(listViewItems);

        // Dashboard Card Clicks
        cardProfile.setOnClickListener(v -> openProfile());
        cardSettings.setOnClickListener(v -> openSettings());

        cardNotifications.setOnClickListener(v ->
                Toast.makeText(this, "Notifications Selected",
                        Toast.LENGTH_SHORT).show());

        cardHelp.setOnClickListener(v ->
                Toast.makeText(this, "Help and Support Selected",
                        Toast.LENGTH_SHORT).show());

        // Popup Menu
        listViewItems.setOnItemClickListener((parent, view, position, id) -> {
            showPopupMenu(view, position);
        });

        // Logout Button
        btnLogout.setOnClickListener(v -> logout());

        // Navigation Drawer Clicks
        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.drawerHome) {
                Toast.makeText(this, "Home Selected",
                        Toast.LENGTH_SHORT).show();
            }
            else if (id == R.id.drawerProfile) {
                openProfile();
            }
            else if (id == R.id.drawerSettings) {
                openSettings();
            }
            else if (id == R.id.drawerTabs) {
                startActivity(new Intent(this, TabsActivity.class));
            }
            else if (id == R.id.drawerHelp) {
                Toast.makeText(this, "Help and Support Selected",
                        Toast.LENGTH_SHORT).show();
            }
            else if (id == R.id.drawerLogout) {
                logout();
            }

            drawerLayout.closeDrawers();
            return true;
        });
    }

    // Open Profile
    private void openProfile() {
        startActivity(new Intent(this, ProfileActivity.class));
    }

    // Open Settings
    private void openSettings() {
        startActivity(new Intent(this, SettingsActivity.class));
    }

    // Logout
    private void logout() {
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }

    // Options Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.dashboard_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menuProfile) {
            openProfile();
            return true;
        }

        if (id == R.id.menuSettings) {
            openSettings();
            return true;
        }

        if (id == R.id.menuTabs) {
            startActivity(new Intent(this, TabsActivity.class));
            return true;
        }

        if (id == R.id.menuLogout) {
            logout();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Context Menu
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);

        getMenuInflater().inflate(R.menu.context_menu, menu);
        menu.setHeaderTitle("Select Action");
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {

        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        if (info == null || info.position >= items.size()) {
            return super.onContextItemSelected(item);
        }

        AppItem selectedItem = items.get(info.position);

        int id = item.getItemId();

        if (id == R.id.contextView) {
            Toast.makeText(this, selectedItem.getDescription(),
                    Toast.LENGTH_SHORT).show();
            return true;
        }

        if (id == R.id.contextEdit) {
            Toast.makeText(this, "Edit: " + selectedItem.getTitle(),
                    Toast.LENGTH_SHORT).show();
            return true;
        }

        if (id == R.id.contextDelete) {
            adapter.remove(selectedItem);
            Toast.makeText(this, "Item Deleted",
                    Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onContextItemSelected(item);
    }

    // Popup Menu
    private void showPopupMenu(View anchor, int position) {

        AppItem selectedItem = items.get(position);

        PopupMenu popup = new PopupMenu(this, anchor);
        popup.getMenuInflater().inflate(
                R.menu.popup_menu, popup.getMenu());

        popup.setOnMenuItemClickListener(menuItem -> {

            int id = menuItem.getItemId();

            if (id == R.id.popupView) {
                Toast.makeText(this, selectedItem.getDescription(),
                        Toast.LENGTH_SHORT).show();
                return true;
            }

            if (id == R.id.popupEdit) {
                Toast.makeText(this, "Edit: " + selectedItem.getTitle(),
                        Toast.LENGTH_SHORT).show();
                return true;
            }

            if (id == R.id.popupDelete) {
                adapter.remove(selectedItem);
                Toast.makeText(this, "Item Deleted",
                        Toast.LENGTH_SHORT).show();
                return true;
            }

            return false;
        });

        popup.show();
    }
}

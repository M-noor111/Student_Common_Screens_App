
package com.example.myapplication;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.tabs.TabLayout;

public class TabsActivity extends AppCompatActivity {

    TabLayout tabLayout;
    TextView tabContentText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tabs);

        tabLayout = findViewById(R.id.tabLayout);
        tabContentText = findViewById(R.id.tabContentText);

        tabLayout.addOnTabSelectedListener(
                new TabLayout.OnTabSelectedListener() {

                    @Override
                    public void onTabSelected(TabLayout.Tab tab) {

                        int position = tab.getPosition();

                        if (position == 0) {
                            tabContentText.setText(
                                    "All Application Items\n\n" +
                                            "Profile\nSettings\nNotifications\nHelp"
                            );
                        }
                        else if (position == 1) {
                            tabContentText.setText(
                                    "Personal Section\n\n" +
                                            "Profile\nSettings"
                            );
                        }
                        else if (position == 2) {
                            tabContentText.setText(
                                    "Support Section\n\n" +
                                            "Notifications\nHelp"
                            );
                        }
                    }

                    @Override
                    public void onTabUnselected(TabLayout.Tab tab) {
                        // No action required
                    }

                    @Override
                    public void onTabReselected(TabLayout.Tab tab) {
                        // No action required
                    }
                });
    }
}


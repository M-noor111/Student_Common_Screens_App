
package com.example.myapplication;

import java.util.ArrayList;

public class DataSource {

    public static ArrayList<AppItem> getItems() {

        ArrayList<AppItem> items = new ArrayList<>();

        items.add(new AppItem("Profile", "View your personal information"));
        items.add(new AppItem("Settings", "Manage application settings"));
        items.add(new AppItem("Notifications", "View your notifications"));
        items.add(new AppItem("Help", "Get application support"));

        return items;
    }
}

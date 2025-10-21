package com.example.broadcastreciever;


import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements WifiChangeReceiver.WifiStatusListener {

    private TextView wifiStatusTextView;
    private WifiChangeReceiver wifiReceiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        wifiStatusTextView = findViewById(R.id.wifiStatusTextView);

        // יצירת Receiver והעברת 'this' כ-Listener
        wifiReceiver = new WifiChangeReceiver(this);
    }

    // יישום המתודה מתוך הממשק - לעדכון ה-UI
    @Override
    public void onWifiStatusChange(String status) {
        wifiStatusTextView.setText("מצב Wi-Fi: " + status);
    }

    @Override
    protected void onResume() {
        super.onResume();

        // יצירת IntentFilter המציין לאיזה 'Action' להאזין
        IntentFilter filter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);

        // הרישום הדינמי מתבצע כאן:
        registerReceiver(wifiReceiver, filter);
    }

    @Override
    protected void onPause() {
        super.onPause();

        // ביטול הרישום ושחרור המשאבים מתבצע כאן:
        unregisterReceiver(wifiReceiver);
    }
}
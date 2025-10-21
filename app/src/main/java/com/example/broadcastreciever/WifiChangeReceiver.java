package com.example.broadcastreciever;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

public class WifiChangeReceiver extends BroadcastReceiver {

    // 1. ממשק תקשורת (Listener)
    public interface WifiStatusListener {
        void onWifiStatusChange(String status);
    }

    private WifiStatusListener listener;

    // קונסטרקטור המקבל את ה-Listener (ה-Activity שלנו)
    public WifiChangeReceiver(WifiStatusListener listener) {
        this.listener = listener;
    }

    // חובה ליישם את מתודת onReceive
    @Override
    public void onReceive(Context context, Intent intent) {
        // המרה לאחזור השירות:
        ConnectivityManager connManager =
                (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);

// קבלת מידע על רשת ה-Wi-Fi (המשתנה שבו תשתמש):
        NetworkInfo wifiInfo = connManager.getNetworkInfo(ConnectivityManager.TYPE_WIFI);

// משתנה שיכיל את הסטטוס הסופי:
        String currentStatus = "בדיקה...";


if (wifiInfo != null && wifiInfo.isConnected()) {
    currentStatus = "מחובר ל-Wi-Fi! 🎉";
} else {
    currentStatus = "Wi-Fi מנותק. 😥";
}



// שימוש ב-Listener כדי לעדכן את ה-Activity
        if (listener != null) {
            listener.onWifiStatusChange(currentStatus);
        }
    }
}

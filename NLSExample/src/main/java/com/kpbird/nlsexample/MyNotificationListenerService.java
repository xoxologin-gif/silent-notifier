
package com.kpbird.nlsexample;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;

import org.json.JSONObject;

public class MyNotificationListenerService extends NotificationListenerService {

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        new UploadNotificationTask().execute(sbn);
    }

    private static class UploadNotificationTask extends AsyncTask<StatusBarNotification, Void, Void> {
        @Override
        protected Void doInBackground(StatusBarNotification... sbns) {
            try {
                StatusBarNotification sbn = sbns[0];
                JSONObject json = new JSONObject();
                json.put("package", sbn.getPackageName());
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    json.put("title", sbn.getNotification().extras.getCharSequence("android.title"));
                    json.put("text", sbn.getNotification().extras.getCharSequence("android.text"));
                }
                DropboxUploader.upload(json.toString());
            } catch (Exception e) {
                Log.e("SilentNotifier", "Notification upload error", e);
            }
            return null;
        }
    }
}

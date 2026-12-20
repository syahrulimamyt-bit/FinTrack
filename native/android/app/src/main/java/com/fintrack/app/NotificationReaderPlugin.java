package com.fintrack.app;

import android.content.Intent;
import android.provider.Settings;
import com.getcapacitor.JSArray;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;
import org.json.JSONArray;

@CapacitorPlugin(name = "NotificationReader")
public class NotificationReaderPlugin extends Plugin {
  @PluginMethod public void openSettings(PluginCall call) {
    try {
      Intent intent = new Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS);
      intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
      getContext().startActivity(intent);
      call.resolve();
    } catch (Exception e) { call.reject("Tidak dapat membuka pengaturan notifikasi", e); }
  }
  @PluginMethod public void getNotifications(PluginCall call) {
    try {
      String raw = getContext().getSharedPreferences("fintrack_notifications", 0).getString("items", "[]");
      JSONArray arr = new JSONArray(raw);
      JSArray out = JSArray.from(arr);
      JSObject result = new JSObject();
      result.put("items", out);
      call.resolve(result);
    } catch (Exception e) { call.reject("Gagal membaca notifikasi", e); }
  }
}
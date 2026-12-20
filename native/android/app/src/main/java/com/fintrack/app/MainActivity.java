package com.fintrack.app;

import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
  @Override public void onCreate(android.os.Bundle savedInstanceState) {
    registerPlugin(NotificationReaderPlugin.class);
    super.onCreate(savedInstanceState);
  }
}
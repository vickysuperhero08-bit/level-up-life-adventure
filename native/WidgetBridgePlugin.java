package com.levelup.lifeadventure;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

@CapacitorPlugin(name = "WidgetBridge")
public class WidgetBridgePlugin extends Plugin {
    @PluginMethod
    public void updateWidget(PluginCall call) {
        JSObject snapshot = call.getObject("snapshot");
        if (snapshot == null) {
            call.reject("Widget snapshot is missing");
            return;
        }
        Context context = getContext();
        context.getSharedPreferences("levelup_widget", Context.MODE_PRIVATE)
            .edit().putString("snapshot", snapshot.toString()).apply();
        LevelUpWidgetProvider.updateAll(context);
        call.resolve();
    }

    @PluginMethod
    public void consumeWidgetLaunch(PluginCall call) {
        Activity activity = getActivity();
        JSObject result = new JSObject();
        if (activity != null) {
            Intent intent = activity.getIntent();
            String type = intent.getStringExtra("levelup_widget_type");
            String itemId = intent.getStringExtra("levelup_widget_id");
            if (type != null) result.put("type", type);
            if (itemId != null) result.put("id", itemId);
            intent.removeExtra("levelup_widget_type");
            intent.removeExtra("levelup_widget_id");
            activity.setIntent(intent);
        }
        call.resolve(result);
    }
}
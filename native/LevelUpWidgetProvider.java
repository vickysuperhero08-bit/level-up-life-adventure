package com.levelup.lifeadventure;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.RemoteViews;

import org.json.JSONArray;
import org.json.JSONObject;

public class LevelUpWidgetProvider extends AppWidgetProvider {
    public static void updateAll(Context context) {
        AppWidgetManager manager = AppWidgetManager.getInstance(context);
        int[] ids = manager.getAppWidgetIds(new ComponentName(context, LevelUpWidgetProvider.class));
        for (int id : ids) updateOne(context, manager, id);
    }

    @Override public void onUpdate(Context context, AppWidgetManager manager, int[] ids) {
        for (int id : ids) updateOne(context, manager, id);
    }

    private static void updateOne(Context context, AppWidgetManager manager, int widgetId) {
        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.levelup_widget);
        try {
            String raw = context.getSharedPreferences("levelup_widget", Context.MODE_PRIVATE).getString("snapshot", "{}");
            JSONObject data = new JSONObject(raw);
            int level = data.optInt("level", 1);
            int xp = data.optInt("xp", 0);
            int progress = data.optInt("progress", 0);
            views.setTextViewText(R.id.widget_level, "LEVEL " + level + "  •  " + xp + " XP");
            views.setProgressBar(R.id.widget_progress, 100, progress, false);
            views.setTextViewText(R.id.widget_streak, "🔥 " + data.optInt("streak", 0) + " day streak");

            JSONArray missions = data.optJSONArray("missions");
            JSONArray quests = data.optJSONArray("quests");
            JSONObject active = data.optJSONObject("activeQuest");
            views.setTextViewText(R.id.widget_active_quest, "Active Quest: " + (active == null ? "none" : active.optString("title", "Untitled")));
            views.setTextViewText(R.id.widget_summary, "Missions done: " + data.optInt("completedMissions", 0) + " • Pending quests: " + data.optInt("pendingQuests", 0));
            setRow(context, views, R.id.widget_mission_1, missions, 0, "mission");
            setRow(context, views, R.id.widget_mission_2, missions, 1, "mission");
            setRow(context, views, R.id.widget_mission_3, missions, 2, "mission");
            setRow(context, views, R.id.widget_quest_1, quests, 0, "quest");
            setRow(context, views, R.id.widget_quest_2, quests, 1, "quest");
            setRow(context, views, R.id.widget_quest_3, quests, 2, "quest");
        } catch (Exception e) {
            views.setTextViewText(R.id.widget_level, "LEVEL UP");
            views.setTextViewText(R.id.widget_streak, "Open the app to refresh your progress");
        }
        Intent open = new Intent(context, MainActivity.class);
        open.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent home = PendingIntent.getActivity(context, 9000 + widgetId, open,
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        views.setOnClickPendingIntent(R.id.widget_header, home);
        manager.updateAppWidget(widgetId, views);
    }

    private static void setRow(Context context, RemoteViews views, int viewId, JSONArray items, int index, String type) {
        if (items == null || index >= items.length()) {
            views.setViewVisibility(viewId, View.GONE);
            return;
        }
        JSONObject item = items.optJSONObject(index);
        if (item == null) {
            views.setViewVisibility(viewId, View.GONE);
            return;
        }
        String title = item.optString("title", "Untitled");
        String id = item.optString("id", "");
        boolean done = item.optBoolean("done", false);
        views.setViewVisibility(viewId, View.VISIBLE);
        views.setTextViewText(viewId, (done ? "✓ " : "○ ") + title);
        Intent intent = new Intent(context, MainActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        intent.putExtra("levelup_widget_type", type);
        intent.putExtra("levelup_widget_id", id);
        int request = (type.equals("mission") ? 1000 : 2000) + index;
        PendingIntent tap = PendingIntent.getActivity(context, request, intent,
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        views.setOnClickPendingIntent(viewId, tap);
    }
}
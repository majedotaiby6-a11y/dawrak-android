package com.example.dawrak;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;

public class AppointmentReminderReceiver extends BroadcastReceiver {
    private static final String CHANNEL_ID = "appointment_reminders";

    @Override
    public void onReceive(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT >= 33
                && ContextCompat.checkSelfPermission(context, android.Manifest.permission.POST_NOTIFICATIONS)
                != android.content.pm.PackageManager.PERMISSION_GRANTED) return;
        NotificationManager manager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager == null) return;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID, "تذكير المواعيد", NotificationManager.IMPORTANCE_DEFAULT);
            channel.setDescription("تنبيهات تذكير المواعيد المحجوزة");
            manager.createNotificationChannel(channel);
        }

        String service = intent.getStringExtra("service");
        String date = intent.getStringExtra("date");
        String time = intent.getStringExtra("time");
        Intent openApp = new Intent(context, MainActivity.class);
        openApp.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        PendingIntent contentIntent = PendingIntent.getActivity(
                context, 818, openApp, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder notification = new NotificationCompat.Builder(context, CHANNEL_ID)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setColor(Color.rgb(8, 121, 107))
                .setContentTitle("موعدك يقترب")
                .setContentText((service == null ? "لديك موعد" : service) + " · " + (date == null ? "" : date) + " · " + (time == null ? "" : time))
                .setStyle(new NotificationCompat.BigTextStyle().bigText(
                        "تذكير بموعدك في " + (service == null ? "الخدمة" : service) + " يوم " + (date == null ? "" : date) + " الساعة " + (time == null ? "" : time)))
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .setContentIntent(contentIntent);
        NotificationManagerCompat.from(context).notify(817, notification.build());
    }
}

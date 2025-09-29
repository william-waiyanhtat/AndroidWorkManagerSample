package com.trio.workmanagertutorial.ui.theme

import android.Manifest
import android.app.NotificationManager
import android.content.Context
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.trio.workmanagertutorial.R

class NotificationWorker(context: Context, params: WorkerParameters): Worker(context,params) {
    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    override fun doWork(): Result {
        val notification = NotificationCompat.Builder(applicationContext,"default")
            .setSmallIcon(
               R.drawable.ic_launcher_foreground)
            .setContentTitle("Task completed")
            .setContentText("The background task has completed successfully")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()


        NotificationManagerCompat.from(applicationContext).notify(1,notification)
        return Result.success()
    }
}
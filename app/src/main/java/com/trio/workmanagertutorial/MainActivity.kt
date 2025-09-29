package com.trio.workmanagertutorial

import android.app.NotificationChannel
import android.app.NotificationManager
import android.icu.util.TimeUnit
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Constraints
import androidx.work.BackoffPolicy
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequest
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.trio.workmanagertutorial.ui.theme.CoroutineWorkerAkaPeriodicWorker
import com.trio.workmanagertutorial.ui.theme.NotificationWorker
import com.trio.workmanagertutorial.ui.theme.UploadWorker
import com.trio.workmanagertutorial.ui.theme.WorkManagerTutorialTheme
import java.time.Duration

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //schedule the one-time job
        scheduleOneTimeUpload()
        scheduleNotification()
        schedulePeriodicDataSync()
        enableEdgeToEdge()
        setContent {
            WorkManagerTutorialTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
    fun scheduleOneTimeUpload(){
        val workRequest = OneTimeWorkRequestBuilder<UploadWorker>()
            .setInitialDelay(Duration.ofSeconds(10))
            .setBackoffCriteria(BackoffPolicy.LINEAR, duration = Duration.ofSeconds(10))
            .build()

        WorkManager.getInstance(applicationContext).enqueue(workRequest)
    }

    fun scheduleNotification(){
        val channel = NotificationChannel("default", "Default", NotificationManager.IMPORTANCE_DEFAULT)
        val notificationManager = getSystemService(NotificationManager::class.java)
        notificationManager.createNotificationChannel(channel )

        val notificationWorkRequest = OneTimeWorkRequestBuilder<NotificationWorker>()
            .setInitialDelay(Duration.ofSeconds(10))
            .build()
        Log.i("MainActivity", "scheduleNotification: ")
        WorkManager.getInstance(this).enqueue(notificationWorkRequest)
    }

    fun schedulePeriodicDataSync(){
        val constraints = androidx.work.Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()


        val syncWorkRequest = PeriodicWorkRequestBuilder<CoroutineWorkerAkaPeriodicWorker>(
            repeatInterval = 15,
            repeatIntervalTimeUnit = java.util.concurrent.TimeUnit.MINUTES
        )
            .setConstraints(constraints)
            .addTag("UNIQUE WORKNAME")
            .build()

        WorkManager.getInstance(applicationContext).enqueueUniquePeriodicWork(
            "UNIQUE WORKNAME",
            ExistingPeriodicWorkPolicy.REPLACE,
            syncWorkRequest
        )
        Log.d("Periodic Work Request", "Work scheduled: . Runs every 10 second when charging and connected.")

    }

}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    WorkManagerTutorialTheme {
        Greeting("Android")
    }
}
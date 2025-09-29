package com.trio.workmanagertutorial.ui.theme

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import kotlinx.coroutines.delay
import java.time.LocalDateTime

class CoroutineWorkerAkaPeriodicWorker(appContext: Context, params: WorkerParameters): CoroutineWorker(appContext,params) {
    private val TAG = "DataSyncWorker"

    override suspend fun doWork(): Result {
        Log.i(TAG, "Periodic sync task started at ${LocalDateTime.now()}")
        return try{
            Log.i(TAG, "Fetching new data from server...")
            delay(3000)
            Log.i(TAG, "doWork: Data Sync Successful, waiting for next cycle.")
            Result.success()
        }catch(e: Exception){
            Log.e(TAG, "❌ Data sync failed! WorkManager will retry later.", e)
            return Result.retry()
        }
    }
}
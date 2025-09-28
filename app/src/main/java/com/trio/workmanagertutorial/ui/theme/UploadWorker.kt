package com.trio.workmanagertutorial.ui.theme

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters

class UploadWorker(context: Context, param: WorkerParameters): Worker(context,param) {
    override fun doWork(): Result {
        Log.d("UploadWorker", "doWork: Executed")
        return Result.success()
    }
}
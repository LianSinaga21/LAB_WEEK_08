package com.example.lab_week_08.worker

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters

class ThirdWorker(context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {

    companion object {
        const val INPUT_DATA_ID = "ThirdWorkerId"
    }

    override fun doWork(): Result {
        // Simulasi proses background sederhana
        for (i in 1..3) {
            Log.d("ThirdWorker", "Working... step $i")
            Thread.sleep(1000L)
        }

        Log.d("ThirdWorker", "ThirdWorker is done!")
        return Result.success()
    }
}

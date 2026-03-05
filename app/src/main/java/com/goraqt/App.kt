package com.goraqt

import android.app.Activity
import android.app.Application
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.multidex.MultiDexApplication
import com.goraqt.api.ApiService
import com.goraqt.base.BaseActivity
import com.goraqt.ui.activities.VideoPlayerActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.Utils
import com.house.djtennisracketmachinesdk.bll.MachineManager
import retrofit2.Retrofit

class App : MultiDexApplication(), Application.ActivityLifecycleCallbacks  {

    private lateinit var apiService: ApiService
    private lateinit var retrofit: Retrofit
    private val TAG: String = "GoRaqtApp"
    private val idleHandler = Handler(Looper.getMainLooper())
    private val inactivityTimeout = Constants.VIDEO_TIME
    private val inactivityRunnable = Runnable {
        Log.d("App", "User inactive for 40 seconds, launching VideoActivity")
        launchVideoActivity()
    }

    companion object {
        var currentActivity: BaseActivity? = null
        var softUpdateDisable = false
        var softUpdateAvailConsume = false
    }

    private fun launchVideoActivity() {
        currentActivity?.let {
            val intent = Intent(it, VideoPlayerActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            it.startActivity(intent)
        }
    }

    override fun onCreate() {
        super.onCreate()
        MachineManager.getInstance().initXLog(this)
        initSerialPort()
        this.registerActivityLifecycleCallbacks(this);
        Thread.setDefaultUncaughtExceptionHandler { thread, e ->
            handleUncaughtException(
                thread,
                e
            )
        }
        resetIdleTimer()
    }

    fun resetIdleTimer() {
        idleHandler.removeCallbacks(inactivityRunnable)
        idleHandler.postDelayed(inactivityRunnable, inactivityTimeout)
    }

    private fun stopInactivityTimer() {
        idleHandler.removeCallbacks(inactivityRunnable) // Stop timer when app is closed

    }


    private fun initSerialPort() {
        if (!MachineManager.getInstance().isSerialPortOpen) {
            val opened = MachineManager.getInstance().openSerialPort("/dev/ttyS0", 115200)
            Utils.toast("Serial port open result: $opened", applicationContext)
        }
    }


    override fun onTerminate() {
        super.onTerminate()
        // Close the serial port when the application terminates
        MachineManager.getInstance().closeSerialPort()
    }

    private fun handleUncaughtException(thread: Thread, e: Throwable) {
        e.printStackTrace()
    }


    fun getAPIService(): ApiService {
        return apiService
    }

    fun getRetrofit(): Retrofit {
        return retrofit
    }

    override fun onActivityCreated(p0: Activity, p1: Bundle?) {
        if (p0 is BaseActivity) {
            currentActivity = p0
        }
    }

    override fun onActivityStarted(p0: Activity) {
        if (p0 is BaseActivity) {
            currentActivity = p0
        }
    }

    override fun onActivityResumed(p0: Activity) {
        if (p0 is BaseActivity) {
            currentActivity = p0

        }
        resetIdleTimer()

    }



    override fun onActivityPaused(p0: Activity) {
        if (p0 is BaseActivity) {
            currentActivity = p0
        }
        stopInactivityTimer()

    }

    override fun onActivityStopped(p0: Activity) {}

    override fun onActivitySaveInstanceState(p0: Activity, p1: Bundle) {}

    override fun onActivityDestroyed(p0: Activity) {
        if (p0 is BaseActivity) {
            currentActivity = p0
        }
    }
}
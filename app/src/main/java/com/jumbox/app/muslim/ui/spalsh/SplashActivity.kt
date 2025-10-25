package com.jumbox.app.muslim.ui.spalsh

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.util.Log
import com.jumbox.app.muslim.base.BaseActivity
import com.jumbox.app.muslim.data.pref.Preference
import com.jumbox.app.muslim.databinding.ActivitySplashBinding
import com.jumbox.app.muslim.receiver.ReminderReceiver
import com.jumbox.app.muslim.ui.main.MainActivity
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@SuppressLint("CustomSplashScreen")
@AndroidEntryPoint
class SplashActivity : BaseActivity<ActivitySplashBinding>() {

    @Inject
    lateinit var preference: Preference

    private val countDownTimer = object : CountDownTimer(5000, 1000L) {

        @SuppressLint("SimpleDateFormat")
        override fun onTick(elapsedTime: Long) {}

        override fun onFinish() {
            if (preference.isInitialize) {
                startActivity(Intent(this@SplashActivity, MainActivity::class.java))
                finish()
            } else {
                startActivity(Intent(this@SplashActivity, StartInitializeActivity::class.java))
                finish()
            }
        }
    }

    override fun setupViewBinding(): ActivitySplashBinding {
        return ActivitySplashBinding.inflate(layoutInflater)
    }

    override fun initData(savedInstanceState: Bundle?) {
        Log.d("SplashActivity", "isReminder ${ReminderReceiver.isReminder(this)}")
        if (!ReminderReceiver.isReminder(this)) ReminderReceiver.updateAlarm(this)
        countDownTimer.start()
    }

}
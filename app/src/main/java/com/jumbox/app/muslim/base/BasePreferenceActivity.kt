package com.jumbox.app.muslim.base

import android.os.Bundle
import androidx.viewbinding.ViewBinding
import com.jumbox.app.muslim.data.pref.Preference
import javax.inject.Inject

/**
 * Created by Jumadi Janjaya date on 27/04/2021.
 * Bengkulu, Indonesia.
 * Copyright (c) Jumbox. All rights reserved.
 **/

abstract class BasePreferenceActivity<VB : ViewBinding> : BaseActivity<VB>()  {

    @Inject
    lateinit var preference: Preference

    override fun onPostCreate(savedInstanceState: Bundle?) {
        super.onPostCreate(savedInstanceState)
        initData(savedInstanceState)
    }
}
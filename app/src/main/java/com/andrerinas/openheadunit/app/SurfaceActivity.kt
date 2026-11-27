package com.andrerinas.openheadunit.app

import android.content.Context
import androidx.appcompat.app.AppCompatActivity
import com.andrerinas.openheadunit.utils.LocaleHelper

abstract class SurfaceActivity : AppCompatActivity() {

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(LocaleHelper.wrapContext(newBase))
    }
}

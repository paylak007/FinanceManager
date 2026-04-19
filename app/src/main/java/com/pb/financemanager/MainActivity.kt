package com.pb.financemanager

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.pb.financemanager.ui.InputFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.pb_activity_main)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.pb_fragment_container, InputFragment())
                .commit()
        }
    }
}

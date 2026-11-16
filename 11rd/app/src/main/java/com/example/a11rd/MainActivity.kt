package com.example.a11rd

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }

    // 등 4개가 모두 이 메서드를 호출한다. 정답은 2번
    fun onShellClick(view: View) {
        // 누른 버튼의 그림을 그대로 달팽이 몸에 덮는다
        findViewById<ImageView>(R.id.cover).setImageDrawable((view as ImageButton).drawable)
        findViewById<TextView>(R.id.textView).text =
            if (view.id == R.id.shell2) "정답입니다!" else "오답입니다"
    }
}

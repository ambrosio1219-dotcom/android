package com.example.a15rd

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    // 위젯 객체 변수 선언
    /* (4) private lateinit var radioGroupGrade: RadioGroup
       · API/문법: private = 이 클래스 안에서만 접근 가능.
         lateinit = null이 아닌 var 프로퍼티의 초기화를 선언 시점이 아니라 나중(onCreate)으로 미룬다.
       · 실행 시 역할: onCreate()에서 findViewById로 위젯 객체를 넣어 준 뒤 사용한다.
         초기화 전에 접근하면 UninitializedPropertyAccessException이 발생한다. */
    private lateinit var radioGroupGrade: RadioGroup
    private lateinit var chkAndroid: CheckBox
    private lateinit var chkWebApp: CheckBox
    private lateinit var chkJs: CheckBox
    private lateinit var chkPython: CheckBox
    private lateinit var chkAi: CheckBox
    private lateinit var btnSubmit: Button
    private lateinit var textResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        /* (5) setContentView(R.layout.activity_main)
           · API/문법: Activity의 메서드. R.layout.activity_main(XML 레이아웃 리소스 ID)을 인자로 받는다.
           · 실행 시 역할: activity_main.xml을 인플레이트(XML → 뷰 객체 생성)해 이 액티비티의 화면으로 지정한다.
             이 호출 뒤에야 findViewById로 XML 속 위젯을 찾을 수 있다. */
        setContentView(R.layout.activity_main)

        // 위젯 객체 바인딩
        radioGroupGrade = findViewById(R.id.radioGroupGrade)
        chkAndroid = findViewById(R.id.chkAndroid)
        chkWebApp = findViewById(R.id.chkWebApp)
        chkJs = findViewById(R.id.chkJs)
        chkPython = findViewById(R.id.chkPython)
        chkAi = findViewById(R.id.chkAi)
        btnSubmit = findViewById(R.id.btnSubmit)
        textResult = findViewById(R.id.textResult)

        // 제출 버튼 클릭 이벤트 처리
        /* (6) btnSubmit.setOnClickListener { ... }
           · API/문법: View.setOnClickListener(View.OnClickListener)에 코틀린 람다를 넘긴다
             (메서드가 하나뿐인 인터페이스를 람다로 대신하는 SAM 변환).
           · 실행 시 역할: 사용자가 '설문 제출하기' 버튼을 누를 때마다 { } 안의 코드가 실행된다. */
        btnSubmit.setOnClickListener {
            // 학년 추출 (RadioGroup)
            /* (7) val selectedRadioId = radioGroupGrade.checkedRadioButtonId
               · API/문법: RadioGroup.getCheckedRadioButtonId()를 코틀린 프로퍼티 문법으로 호출한다.
                 val = 다시 대입할 수 없는 읽기 전용 변수.
               · 실행 시 역할: 그룹에서 선택된 RadioButton의 ID(R.id.radio1 등)를 돌려준다.
                 아무것도 선택되지 않았으면 -1을 돌려준다. */
            val selectedRadioId = radioGroupGrade.checkedRadioButtonId
            val gradeText = if (selectedRadioId != -1) {
                findViewById<RadioButton>(selectedRadioId).text.toString()
            } else { "미선택" }

            // 관심 과목 선택 수집 (CheckBox)
            val selectedSubjects = mutableListOf<String>()
            /* (8) if (chkAndroid.isChecked) selectedSubjects.add("안드로이드앱")
               · API/문법: CompoundButton.isChecked()를 프로퍼티로 읽어 체크 여부(Boolean)를 얻는다.
                 mutableListOf로 만든 변경 가능한 리스트에 add()로 요소를 추가한다.
               · 실행 시 역할: 체크된 과목의 이름만 selectedSubjects 리스트에 모은다. */
            if (chkAndroid.isChecked) selectedSubjects.add("안드로이드앱")
            if (chkWebApp.isChecked) selectedSubjects.add("웹앱")
            if (chkJs.isChecked) selectedSubjects.add("자바스크립트")
            if (chkPython.isChecked) selectedSubjects.add("파이썬")
            if (chkAi.isChecked) selectedSubjects.add("인공지능")

            // ★ 2개 이상 필수 선택 유효성 검사 (Validation Check) ★
            /* (9) if (selectedSubjects.size < 2) { ... }
               · API/문법: List의 size 프로퍼티(요소 개수)를 비교 연산자 <로 검사하는 조건문.
               · 실행 시 역할: 선택한 과목이 0~1개이면 Toast로 경고를 띄우고
                 결과 TextView에 실패 메시지를 표시한다. */
            if (selectedSubjects.size < 2) {
                Toast.makeText(applicationContext, "⚠ 2개 이상 선택해 주세요!", Toast.LENGTH_SHORT).show()
                textResult.text = "⚠ 제출 실패: 최소 2개 이상 선택해야 합니다."
                /* (10) return@setOnClickListener
                   · API/문법: 레이블을 붙인 return. onCreate 전체가 아니라 setOnClickListener에 넘긴
                     람다에서만 빠져나온다. (일반 람다 안에서는 레이블 없는 return을 쓸 수 없다.)
                   · 실행 시 역할: 유효성 검사에 실패하면 아래의 '제출 성공' 코드가 실행되지 않도록 막는다. */
                return@setOnClickListener
            }

            // 제출 성공 시 최종 결과 출력
            val subjectText = selectedSubjects.joinToString(", ")
            textResult.text = "=== [제출 성공] ===\n• 학년: $gradeText\n• 과목: $subjectText"
            Toast.makeText(applicationContext, "설문이 제출되었습니다!", Toast.LENGTH_SHORT).show()
        }

        // (추가) targetSdk 35 이상에서는 화면이 상태바 아래까지 그려지므로,
        // XML의 20dp 여백에 시스템 바 높이를 더해 위젯이 가려지지 않게 한다.
        val root = findViewById<LinearLayout>(R.id.main)
        val basePadding = root.paddingTop
        ViewCompat.setOnApplyWindowInsetsListener(root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                basePadding + bars.left,
                basePadding + bars.top,
                basePadding + bars.right,
                basePadding + bars.bottom
            )
            insets
        }
    }
}

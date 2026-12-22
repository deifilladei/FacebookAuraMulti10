package id.aura.multi10

import android.app.Activity
import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val accountActivities = arrayOf(
        Account1Activity::class.java, Account2Activity::class.java,
        Account3Activity::class.java, Account4Activity::class.java,
        Account5Activity::class.java, Account6Activity::class.java,
        Account7Activity::class.java, Account8Activity::class.java,
        Account9Activity::class.java, Account10Activity::class.java
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 32, 24, 24)
        }
        root.addView(TextView(this).apply {
            text = "Facebook Aura Multi 10"
            textSize = 24f
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        })
        root.addView(TextView(this).apply {
            text = "Pilih slot akun. Setiap slot memakai penyimpanan WebView terpisah."
            textSize = 14f
            setPadding(0, 12, 0, 18)
        })
        accountActivities.forEachIndexed { index, activityClass ->
            root.addView(Button(this).apply {
                text = "Buka Akun ${index + 1}"
                setOnClickListener { startActivity(Intent(this@MainActivity, activityClass)) }
            })
        }
        setContentView(root)
    }
}

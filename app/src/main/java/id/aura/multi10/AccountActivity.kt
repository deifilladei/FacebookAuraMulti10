package id.aura.multi10

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup
import android.webkit.CookieManager
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.LinearLayout
import android.widget.TextView

open class AccountActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val slot = when (this) {
            is Account1Activity -> 1
            is Account2Activity -> 2
            is Account3Activity -> 3
            is Account4Activity -> 4
            is Account5Activity -> 5
            is Account6Activity -> 6
            is Account7Activity -> 7
            is Account8Activity -> 8
            is Account9Activity -> 9
            else -> 10
        }
        title = "Facebook Aura - Akun $slot"
        val layout = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
        layout.addView(TextView(this).apply {
            text = "Akun $slot • Sesi terpisah"
            textSize = 16f
            setPadding(16, 12, 16, 12)
        })
        val webView = WebView(this)
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.allowFileAccess = false
        webView.settings.allowContentAccess = false
        webView.settings.javaScriptCanOpenWindowsAutomatically = false
        webView.settings.setSupportMultipleWindows(false)
        webView.webViewClient = WebViewClient()
        webView.webChromeClient = WebChromeClient()
        CookieManager.getInstance().setAcceptCookie(true)
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, false)
        layout.addView(webView, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
        ))
        setContentView(layout)
        webView.loadUrl("https://www.facebook.com/")
    }
}

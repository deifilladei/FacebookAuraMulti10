package id.aura.multi10

import android.app.Application
import android.os.Build
import android.webkit.WebView

class AuraApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val processName = Application.getProcessName()
            val slot = Regex(":account(\\d+)$").find(processName)?.groupValues?.get(1)
            if (slot != null) WebView.setDataDirectorySuffix("aura_account_$slot")
        }
    }
}

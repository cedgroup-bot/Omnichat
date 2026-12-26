package com.cedgroup.omnichat

import android.app.Activity
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import java.io.File

class MainActivity : Activity() {
    private lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        webView = WebView(this)
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.mediaPlaybackRequiresUserGesture = true
        webView.webViewClient = WebViewClient()
        webView.webChromeClient = WebChromeClient()
        setContentView(webView)
        val localApp = File(filesDir, "index.html")
        if (assets.list("")?.contains("index.html") == true) {
            webView.loadUrl("file:///android_asset/index.html")
        } else {
            Toast.makeText(this, "OmniChat web source is missing from app/src/main/assets/index.html", Toast.LENGTH_LONG).show()
            webView.loadData(
                "<html><meta name='viewport' content='width=device-width,initial-scale=1'><body style='font-family:sans-serif;padding:24px'><h2>OmniChat build setup</h2><p>Add the app source at app/src/main/assets/index.html to enable the app build.</p></body></html>",
                "text/html", "UTF-8"
            )
        }
    }

    override fun onBackPressed() {
        if (::webView.isInitialized && webView.canGoBack()) webView.goBack() else super.onBackPressed()
    }
}

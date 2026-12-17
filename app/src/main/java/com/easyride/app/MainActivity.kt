package com.easyride.app
import android.os.Bundle; import android.webkit.WebView; import android.webkit.WebViewClient; import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() { lateinit var wv: WebView; override fun onCreate(s: Bundle?) { super.onCreate(s); wv = WebView(this); setContentView(wv); wv.settings.javaScriptEnabled = true; wv.settings.domStorageEnabled = true; wv.webViewClient = WebViewClient(); wv.loadUrl("https://papaya-blancmange-0465b5.netlify.app/") }; override fun onBackPressed() { if (wv.canGoBack()) wv.goBack() else super.onBackPressed() } }

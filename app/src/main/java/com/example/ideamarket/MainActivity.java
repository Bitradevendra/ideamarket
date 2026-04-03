package com.example.ideamarket;

import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        WebView webView = findViewById(R.id.webview);
        WebSettings webSettings = webView.getSettings();

        // Enable JavaScript and other settings
        webSettings.setJavaScriptEnabled(true);  // Enable JavaScript
        webSettings.setDomStorageEnabled(true);  // Enable local storage
        webSettings.setAllowFileAccess(true);    // Allow file access
        webSettings.setAllowContentAccess(true);
        webSettings.setAllowUniversalAccessFromFileURLs(true);
        webSettings.setAllowFileAccessFromFileURLs(true);

        // Enable debugging in Chrome (for development)
        WebView.setWebContentsDebuggingEnabled(true);

        // Force WebView to open links inside the app
        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient());

        // Load the local HTML file from assets
        webView.loadUrl("file:///android_asset/index.html");
    }
}

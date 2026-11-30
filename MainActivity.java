package com.lovekush.nexonmath;
import android.app.Activity; import android.os.Bundle; import android.webkit.WebView; import android.webkit.WebViewClient; import android.webkit.WebChromeClient; import android.view.Window; import android.view.WindowManager;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle savedInstanceState){ super.onCreate(savedInstanceState); Window w=getWindow(); w.setStatusBarColor(0xFFFFFFFF); w.setNavigationBarColor(0xFFFFFFFF); w.getDecorView().setSystemUiVisibility(0x00002000|0x00000010); WebView web=new WebView(this); web.setWebViewClient(new WebViewClient()); web.setWebChromeClient(new WebChromeClient()); web.getSettings().setJavaScriptEnabled(true); web.getSettings().setDomStorageEnabled(true); web.getSettings().setAllowFileAccess(true); web.getSettings().setMediaPlaybackRequiresUserGesture(true); web.loadUrl("file:///android_asset/index.html"); setContentView(web); }
 @Override public void onBackPressed(){super.onBackPressed();}
}

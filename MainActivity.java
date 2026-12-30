package id.rasajogja.app;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.*;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import android.view.View;
public class MainActivity extends Activity {
 private WebView web;
 private static final String HOME="https://drwahyudiputra-dot.github.io/Rasajogjav2/";
 @Override public void onCreate(Bundle state){super.onCreate(state); web=new WebView(this); setContentView(web);
 web.setOnApplyWindowInsetsListener((v,i)->{v.setPadding(i.getSystemWindowInsetLeft(),i.getSystemWindowInsetTop(),i.getSystemWindowInsetRight(),i.getSystemWindowInsetBottom());return i;});
 WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(false); s.setAllowContentAccess(false); s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
 web.setWebChromeClient(new WebChromeClient()); web.setWebViewClient(new WebViewClient(){
 @Override public boolean shouldOverrideUrlLoading(WebView v,WebResourceRequest r){Uri u=r.getUrl(); if("https".equals(u.getScheme()) && "drwahyudiputra-dot.github.io".equals(u.getHost()))return false; if("https".equals(u.getScheme())||"geo".equals(u.getScheme())||"tel".equals(u.getScheme())){try{startActivity(new Intent(Intent.ACTION_VIEW,u));}catch(Exception e){Toast.makeText(MainActivity.this,"Tidak dapat membuka tautan",Toast.LENGTH_SHORT).show();}}return true;}
 }); if(state==null)web.loadUrl(HOME);else web.restoreState(state); }
 @Override protected void onSaveInstanceState(Bundle b){web.saveState(b);super.onSaveInstanceState(b);}
 @Override public void onBackPressed(){if(web.canGoBack())web.goBack();else super.onBackPressed();}
}

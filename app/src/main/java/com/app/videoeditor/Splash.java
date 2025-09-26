package com.app.videoeditor;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
public class Splash extends AppCompatActivity {
    private Ads ads;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        ads = new Ads(this);
        ads.loadAd(this);
        new Handler().postDelayed(this::openMainActivity, 113);
    }
    private void openMainActivity() {
        ads.show(this, new Ads.AdListener() {
            @Override
            public void onDismissed() {
                startActivity(new Intent(Splash.this, MainActivity.class));
                finish();
            }
            @Override
            public void onFailed() {
                startActivity(new Intent(Splash.this, MainActivity.class));
                finish();
            }
        });
    }
}

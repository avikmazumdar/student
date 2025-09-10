package com.example.stdnt;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;
import androidx.activity.result.ActivityResultLauncher;

public class QRScannerActivity extends AppCompatActivity {

    private ActivityResultLauncher<ScanOptions> barcodeLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Register scanner launcher
        barcodeLauncher = registerForActivityResult(new ScanContract(), result -> {
            if(result.getContents() != null) {
                Toast.makeText(this, "Scanned: " + result.getContents(), Toast.LENGTH_LONG).show();
                finish(); // close scanner after result
            } else {
                Toast.makeText(this, "Scan cancelled", Toast.LENGTH_SHORT).show();
                finish();
            }
        });

        startScanner();
    }

    private void startScanner() {
        ScanOptions options = new ScanOptions();
        options.setPrompt("Scan a QR code");
        options.setOrientationLocked(true);
        options.setCaptureActivity(CustomCaptureActivity.class); // your custom activity
        barcodeLauncher.launch(options);
    }
}

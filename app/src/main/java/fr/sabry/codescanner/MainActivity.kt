package fr.sabry.codescanner

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import fr.sabry.codescan.CodeScanManager
import fr.sabry.codescan.camera.beep
import fr.sabry.codescan.camera.vibrate
import fr.sabry.codescan.scanner.CodeScannerListener
import fr.sabry.codescanner.databinding.ActivityMainBinding
import timber.log.Timber

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var scanner: CodeScanManager
    private var dialog: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(getLayoutInflater())
        setContentView(binding.root)

        if (Timber.treeCount == 0) {
            Timber.plant(Timber.DebugTree())
        }

        scanner = CodeScanManager(activityResultRegistry, this, object : CodeScannerListener {
            override fun onResponse(type: String, format: String, code: String) {
                Timber.d("===> onResponse: $code / type: $type / format: $format")
                showBarcodeInfo(type, format, code)
                dialog = true
            }

            override fun onCancel(message: String) {
                Timber.w("===> onCancel: $message")
            }

            override fun onError(error: String) {
                Timber.e("===> onError: $error")
            }
        })

        binding.scan.setOnClickListener {
            scanner.launch()
        }
    }

    private fun showBarcodeInfo(type: String, format: String, value: String) {
        if (dialog) return
        beep()
        vibrate(this)
        AlertDialog.Builder(this)
            .setTitle("$format} / $type")
            .setCancelable(false)
            .setMessage(value)
            .setPositiveButton("OK") { dialog, which ->
                this@MainActivity.dialog = false
            }
            .show()
    }
}
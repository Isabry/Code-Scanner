# Barcode and/or RQCode Scanner for Android

This projet provide a Barcode and QR Code Scanner for Android built by ML Kit libreries without relying on Google Mobile Services (GMS)
Ubique based on AndroidX Camera2 with support for ZXing or MLKit decoding.

## Set up
Add the following dependency to your build.gradle file:
```
dependencies {
    implementation 'fr.sabry.codescan:1.0.1'
}
```
## Basic Usage
Create Scanner

```
    val scanner = CodeScanManager(activityResultRegistry, this, object : CodeScannerListener {
        override fun onResponse(type: String, format: String, value: String) {
            ...
        }

        override fun onCancel(message: String) {
            ...
        }

        override fun onError(error: String) {
            ...
        }
    })
```

Call Scanner
```        
    scanner.launch()
```



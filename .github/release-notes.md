## Install

1. Uninstall the original Remember My Sort first. This fork keeps the package name `eu.hxreborn.remembermysort` but uses its own signing key, so it can't install over the original.
2. Install the fork with one of these:
   - **APK:** download `RememberMySort-*.apk` from the assets below.
   - **Obtainium:** [add the fork to Obtainium](https://apps.obtainium.imranr.dev/redirect?r=obtainium://app/%7B%22id%22%3A%22eu.hxreborn.remembermysort%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2FChaliceChore%2Fremember-my-sort%22%2C%22author%22%3A%22ChaliceChore%22%2C%22name%22%3A%22Remember%20My%20Sort%20(fork)%22%2C%22additionalSettings%22%3A%22%7B%5C%22includePrereleases%5C%22%3Afalse%7D%22%7D) on your phone to get updates automatically. Or, in Obtainium, tap **Add App** and paste `https://github.com/ChaliceChore/remember-my-sort`.
3. Enable the module in LSPosed Manager and scope it to DocumentsUI: `com.google.android.documentsui` (Pixel) or `com.android.documentsui` (AOSP).
4. Force stop DocumentsUI.

Signer SHA-256 (`apksigner verify --print-certs <apk>`):

```
0c839d808e8aa122d8536ff136b147b6422dd6e1de7d03cb4ac8c97c82a0f32d
```


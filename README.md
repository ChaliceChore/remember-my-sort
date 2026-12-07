# Remember My Sort

An Xposed module that forces the Android file picker to remember your sorting preferences.

![Android CI](https://github.com/ChaliceChore/remember-my-sort/actions/workflows/android.yml/badge.svg)
![Kotlin](https://img.shields.io/badge/dynamic/toml?url=https%3A%2F%2Fraw.githubusercontent.com%2FChaliceChore%2Fremember-my-sort%2Fmain%2Fgradle%2Flibs.versions.toml&query=%24.versions.kotlin&label=Kotlin&color=7F52FF&style=flat&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/API-30%2B-3DDC84?logo=android&logoColor=white)

<p>
  <a href="../../releases"><img src=".github/assets/badge_github.png" height="60" alt="Get it on GitHub" /></a>
  <a href="http://apps.obtainium.imranr.dev/redirect.html?r=obtainium://app/%7B%22id%22%3A%22eu.hxreborn.remembermysort%22%2C%22url%22%3A%22https%3A%2F%2Fgithub.com%2FChaliceChore%2Fremember-my-sort%22%2C%22author%22%3A%22ChaliceChore%22%2C%22name%22%3A%22Remember%20My%20Sort%20(fork)%22%2C%22additionalSettings%22%3A%22%7B%5C%22includePrereleases%5C%22%3Afalse%7D%22%7D"><img src=".github/assets/badge_obtainium.png" height="60" alt="Get it on Obtainium" /></a>
</p>

> [!IMPORTANT]
> This is a fork of [hxreborn/remember-my-sort](https://github.com/hxreborn/remember-my-sort). It swaps the sort menu gestures: a normal tap saves a per-folder sort and a long-press updates the global sort. See [Usage](#usage). The badges above install this fork. The original module is on [F-Droid](https://f-droid.org/en/packages/eu.hxreborn.remembermysort/) and [IzzyOnDroid](https://apt.izzysoft.de/packages/eu.hxreborn.remembermysort).
>
> The `Upstream watch` workflow checks upstream daily and opens an issue labeled `upstream-sync` when new commits land.

## Overview

Starting with Android 11's [scoped storage](https://developer.android.com/about/versions/11/privacy/storage#scoped-storage), all apps that need file access must use the system file picker. This picker fails to persist sort preferences across directories. Sort order is kept in the root view, but navigating into any subdirectory resets it to filename A-Z. Users must manually change the sort every time they browse into a folder, regardless of how many times they've set it before.

Users have [reported the issue since 2021](https://xdaforums.com/t/google-files-default-sort.4309799/) with no fix from Google.

## Usage

From the file picker's sort menu:

- Normal tap: Saves a custom sort for the current folder only.
- Long-press: Updates the global sort for all folders and clears the current folder's custom sort.

> [!NOTE]
> Per-folder sorting quirks:
> 1. Recent view can't have per-folder sort. A normal tap there applies the sort without saving it. Long-press to update the global sort.
> 2. Sort settings are stored per content provider. The same folder reached through different entry points may be treated separately (e.g., Downloads via quick access vs. via root storage).

## Requirements

Requires an Xposed framework with modern API 101 or newer and Android 11+. Works on Pixel and AOSP-based ROMs. OEM-modified ROMs are untested.

## Installation

1. Download the APK from [Releases](../../releases) and install it. This fork uses the original's package name but its own signing key: uninstall the original module first.
2. Enable it in LSPosed Manager
3. Add recommended DocumentsUI packages to scope
   - Pixel: `com.google.android.documentsui`
   - AOSP: `com.android.documentsui`
4. Force stop DocumentsUI

To check an APK is a genuine fork release, compare its signer with this SHA-256 fingerprint (`apksigner verify --print-certs <apk>`):

```
0c839d808e8aa122d8536ff136b147b6422dd6e1de7d03cb4ac8c97c82a0f32d
```

On an API 102 framework, later module updates apply to a running DocumentsUI without another force stop.

## Build

1. Install JDK 21, Android SDK

2. Configure SDK path in `local.properties`

   ```properties
   sdk.dir=/path/to/android/sdk
   ```

3. Build APK

   ```bash
   ./gradlew assembleRelease
   ```

## License

<a href="LICENSE"><img src=".github/assets/gplv3.svg" height="90" alt="GPLv3"></a>

This project is licensed under the GNU General Public License v3.0. See [LICENSE](LICENSE) for details.

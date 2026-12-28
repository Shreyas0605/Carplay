# Setup and hardware

Status: not yet tested with an iPhone or authentication hardware.

## Needed
- Android 9+ head unit with Bluetooth and Wi-Fi.
- An MFi authentication coprocessor, reached through a CH341 USB-I2C adapter
  (https://github.com/shilapi/ch341-to-mfi-chip) on a USB host port, or wired to
  an on-board I2C bus (`/dev/i2c-N`, usually needs root or a vendor permission).
- Apple supplies these chips only to MFi licensees. No APK can replace one.

This project's requirement is authorised hardware only. Do not use the app's
"Local files" option with extracted keys, or remote BAA signing, which relies on
jailbroken Apple devices.

## Install
1. Actions tab > latest run > download `release-apks`. Use the `mobile` APK
   (`automotive` is only for Android Automotive OS).
2. Pair the iPhone over Bluetooth in Android settings.
3. Plug in the adapter, open the app, grant permissions.

## Troubleshooting
- Log: `/sdcard/Android/data/com.shilapi.xcertplay/files/logs/xcertplay.log`
- "No bonded PHONE_SMART devices": pair the iPhone first.
- Hotspot will not start: change the hotspot mode in app Settings.

License: GPL-3.0. If you share the APK, share this source too.

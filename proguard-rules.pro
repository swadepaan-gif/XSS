# Keep rules for a future, separately tested R8 enablement.
-keep class org.mozilla.gecko.** { *; }
-keep class org.mozilla.geckoview.** { *; }
-dontwarn org.mozilla.gecko.**
-keepclassmembers class * { @android.webkit.JavascriptInterface <methods>; }
-dontwarn kotlinx.coroutines.**

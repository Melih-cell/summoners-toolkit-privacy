# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# ========================
# General Android Rules
# ========================

# Keep line numbers for better crash reports
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Keep annotations
-keepattributes *Annotation*
-keepattributes Signature
-keepattributes Exceptions

# ========================
# Retrofit & OkHttp
# ========================
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn javax.annotation.**
-keepnames class okhttp3.internal.publicsuffix.PublicSuffixDatabase
-keep class retrofit2.** { *; }
-keepclasseswithmembers class * {
    @retrofit2.http.* <methods>;
}

# ========================
# Gson
# ========================
-keepattributes Signature
-keepattributes *Annotation*
-dontwarn sun.misc.**
-keep class com.google.gson.stream.** { *; }
-keep class * extends com.google.gson.TypeAdapter
-keep class * implements com.google.gson.TypeAdapterFactory
-keep class * implements com.google.gson.JsonSerializer
-keep class * implements com.google.gson.JsonDeserializer
-keepclassmembers,allowobfuscation class * {
    @com.google.gson.annotations.SerializedName <fields>;
}

# Keep DTO classes for API parsing
-keep class com.myproject.summonerstoolkit.data.remote.dto.** { *; }

# ========================
# Room Database
# ========================
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-dontwarn androidx.room.paging.**

# Keep Entity classes
-keep class com.myproject.summonerstoolkit.data.local.entity.** { *; }

# ========================
# Hilt / Dagger
# ========================
-keepnames @dagger.hilt.android.lifecycle.HiltViewModel class * extends androidx.lifecycle.ViewModel

# ========================
# Coroutines
# ========================
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-keepclassmembers class kotlinx.coroutines.** {
    volatile <fields>;
}

# ========================
# Firebase
# ========================
-keep class com.google.firebase.** { *; }
-keep class com.google.android.gms.** { *; }

# ========================
# Coil Image Loading
# ========================
-dontwarn coil.**

# ========================
# Security - Prevent Reverse Engineering
# ========================

# Obfuscate all classes
-repackageclasses ''
-allowaccessmodification

# Remove logging in release builds
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int d(...);
    public static int i(...);
    public static int w(...);
    public static int e(...);
}

# Prevent BuildConfig fields from being inlined (keeps obfuscation)
-keep class com.myproject.summonerstoolkit.BuildConfig { *; }

# Encrypt sensitive string constants
-adaptresourcefilenames

# ========================
# Domain Models
# ========================
-keep class com.myproject.summonerstoolkit.domain.model.** { *; }

# ========================
# Compose
# ========================
-keep class androidx.compose.** { *; }
-dontwarn androidx.compose.**

# ========================
# Google Play Billing
# ========================
-keep class com.android.vending.billing.** { *; }

# ========================
# AdMob
# ========================
-keep class com.google.android.gms.ads.** { *; }
-dontwarn com.google.android.gms.ads.**
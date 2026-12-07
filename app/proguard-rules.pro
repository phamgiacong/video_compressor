# Project-specific ProGuard / R8 rules

# Preserve line numbers and annotations for debugging & reflection/serialization
-keepattributes *Annotation*, InnerClasses, EnclosingMethod, Signature, SourceFile, LineNumberTable

# Keep all app navigation routes, models, and serializers intact (Critical for Compose Navigation 2.8+ & R8)
-keep class com.cenzstudio.baseproject.core.navigation.** { *; }
-keep class com.cenzstudio.baseproject.core.network.model.** { *; }
-keep class com.cenzstudio.baseproject.core.model.** { *; }

# Official Kotlinx Serialization R8 rules (including @Serializable object INSTANCE & Companion)
-dontnote kotlinx.serialization.AnnotationsKt
-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-if @kotlinx.serialization.Serializable class **
-keepclassmembers class <1> {
    *** Companion;
    public static <1> INSTANCE;
    kotlinx.serialization.KSerializer serializer(...);
}
-if @kotlinx.serialization.Serializable class ** {
    static **$* *;
}
-keepnames class <2>$$<3>
-keep,includedescriptorclasses class com.cenzstudio.baseproject.**$$serializer { *; }

# Hilt / Dagger
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-keep class * extends dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper { *; }

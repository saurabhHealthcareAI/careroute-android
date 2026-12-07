# R8 full mode + resource shrinking are on for release.
# Libraries used here ship their own consumer rules (Hilt, Compose, kotlinx.serialization, Room, WorkManager).

# Keep line numbers so Crashlytics stack traces are readable; hide original file names.
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Typed navigation routes are @Serializable objects/classes: keep their serializers.
-keepclassmembers @kotlinx.serialization.Serializable class io.carerouteautomation.app.** {
    *** Companion;
    kotlinx.serialization.KSerializer serializer(...);
}

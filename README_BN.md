# CCH — Cyber Command Hub
মোবাইল থেকে GitHub-এ এই ফোল্ডারের সব ফাইল upload করো।

## APK বানানো
1. GitHub repository তৈরি করে ZIP extract করা ফাইলগুলো upload করো।
2. Actions tab > Build CCH APK > Run workflow চাপো।
3. Build সফল হলে Artifacts থেকে CCH-debug-apk download করো।
4. ZIP extract করে app-debug.apk ইনস্টল করো।

Build setup: Android Gradle Plugin 8.9.2, Gradle 8.11.1, JDK 17, compile SDK 35, min Android 6.0।

কোনো অ্যাপ পরীক্ষা ছাড়া bug-free বলা যায় না। এই অ্যাপটি নিরাপদ শেখা ও নিজের/অনুমোদিত ডিভাইস-নেটওয়ার্ক সুরক্ষার জন্য; পাসওয়ার্ড চুরি, গোপন নিয়ন্ত্রণ বা অননুমোদিত tracking নেই।

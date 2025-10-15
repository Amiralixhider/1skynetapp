# Skynet — Android (skeleton)
این پروژه یک اسکلت اولیه‌ی اپلیکیشن اندروید به نام **Skynet** است که برای خروجی گرفتن با **Bitrise** بهینه شده.
فایل‌های placeholder برای لوگو و پس‌زمینه داخل `app/src/main/res/drawable/placeholder_logo.png` و `.../background.png` قرار دارند — لطفاً فایل‌های گرافیکی خود را جایگزین کنید.

**توجه مهم**: بخشی از قابلیت‌ها (پخش پادکست از اسپاتیفای، افزایش دیتابیس با Gemini، ارسال پیام خودکار در پیام‌رسان‌ها) به APIها و کلیدهای خارجی نیاز دارند. تنظیمات مربوطه در بخش Settings قرار داده شده‌اند و باید کلیدها را در خود برنامه پیست کنید.

محدودیت‌ها و نکات مهم:
- اجرای کامل «واکلین کل گوشی حتی وقتی خاموش است» ممکن نیست وقتی دستگاه خاموش است اپ اجرا نخواهد شد. برای همیشه گوش دادن، اپ از foreground service استفاده می‌کند که باید در تنظیمات باتری مجوز داشته باشد.
- شناسایی کلمه‌ی بیداری (wake word) در این نسخه‌ی اسکلت با استفاده از SpeechRecognizer اندروید انجام شده و به دقت حرفه‌ای ابزارهای Keyword Spotting متناظر نیست. برای دقت بیشتر می‌توانید موتورهای آفلاین مثل Vosk یا Picovoice را интеграт کنید.
- ارسال خودکار پیام به تلگرام نیاز به Bot API یا دسترسی‌های ویژه دارد. این پروژه نمونه‌ای با Intentها ارائه می‌دهد که کاربر را به پیام‌رسان هدایت می‌کند. برای ارسال خودکار بدون تعامل کاربر باید از Bot یا API رسمی استفاده کنید.

فرآیند بعدی:
1. جایگزین کردن لوگو و پس‌زمینه در `app/src/main/res/drawable/`.
2. پر کردن کلیدهای API (Gemini, Spotify) در Settings داخل اپ یا به صورت متغیرهای محیطی در Bitrise.
3. تنظیم Bitrise (یک `bitrise.yml` نمونه در ریشه قرار دارد).



## V2 — افزوده شده‌ها (خلاصه)
- دیتابیس جوک‌های آفلاین در `assets/jokes.json` + Room + Repository
- TTSManager برای خواندن جوک و خروجی گفتاری
- CommandProcessor: پیاده‌سازی ابتدایی برای تماس، پیامک، آلارم، سایلنت و کنترل ولوم
- MediaPlayerManager با ExoPlayer و LyricsParser برای پشتیبانی از LRC
- SpeakerAuth: استوب ساده برای enroll/verify (demo-only، امنیت ضعیف)
- GeminiClient: placeholder Retrofit client — نیاز به کلید و آدرس واقعی


## V3 — بهبودها و رفع محدودیت‌ها (آنچه انجام شد)
- تعداد جوک‌ها تا ~120 افزایش یافت (`assets/jokes.json`).
- بازی‌های ساده‌ی `WordGuess` و `TwentyQuestions` افزوده شدند.
- TTSManager بهبود یافت تا تلاش کند صدای مناسب (زن/مرد) را انتخاب کند.
- CommandProcessor بهبود یافته: جستجوی مخاطب بر اساس نام، ارسال پیام با Intent برای تایید کاربر، تماس امن‌تر.
- RadioScheduler: زمان‌بندی پخش پادکست‌های محلی در 16:00، 20:00 و 00:00 با AlarmManager.
- UI اولیه برای بازی‌ها و احراز هویت صوتی اضافه شد.

**لطفا توجه داشته باشید:** برای عملکرد کامل (wake-word با دقت بالا، تشخیص گوینده امن، پخش از Spotify و دسترسی خودکار به پیام‌رسان‌ها) هنوز لازم است:
 - یک موتور wake-word آفلاین (مثل Porcupine یا Vosk) را اضافه کنید و مدل مربوطه را به پروژه اضافه کنید.
 - برای تشخیص گوینده امن، از مدل‌های speaker-verification آفلاین یا سرویس‌های تخصصی استفاده کنید.
 - برای ارسال خودکار پیام در پیام‌رسان‌ها از Bot APIs رسمی استفاده کنید (بدون تعامل کاربر ممکن است ممنوع یا محدود باشد).

**Battery / OEM**: برای اجرای سرویس همیشه‌گوش‌دهی، باید اپ را از بخش باتری استثنا کنید و اجازه‌ی اجرای در پس‌زمینه در تنظیمات OEM را بدهید.


## V4 — پایانی (placeholderها و راهنمای نصب مدل‌ها)
من سعی کردم تمام بخش‌هایی که لازم بود را تا جای ممکن تکمیل و جایگذاری کنم، اما دو مورد مهم وجود دارد:
1) مدل‌ها و کتابخانه‌های آفلاین (Porcupine/Vosk برای wake-word، مدل speaker-verification، مدل‌های TTS پیشرفته) به‌دلیل حجم و لایسنس در این پروژه گنجانده نشده‌اند.
2) برای فعال‌سازی کامل باید فایل‌ها و AARهای مربوطه را خودتان اضافه کنید.

راهنمای سریع برای فعال‌سازی wake-word با Porcupine:
- ثبت‌نام در Picovoice و گرفتن AAR یا Android SDK مطابق نسخه.
- قرار دادن فایل AAR در `app/libs/` و اضافه کردن `implementation(name = "porcupine-android-<ver>", ext="aar")` در `app/build.gradle.kts`.
- قرار دادن فایل‌های keyword (`.ppn`) و پارامترها در `app/src/main/assets/`.
- در `PorcupineWrapper.kt` کد را مطابق مستندات porcupine پر کنید و callback مربوط به wake word را به `ListeningService` متصل کنید.

راهنمای سریع برای Vosk:
- افزودن dependency یا AAR Vosk و قرار دادن مدل آفلاین در `app/src/main/assets/vosk-model-<lang>`.
- از `VoskWrapper` برای استریم میکروفن و پردازش متن استفاده کنید.

Speaker verification:
- اگر می‌خواهید تشخیص گوینده واقعی داشته باشید، از مدل‌های speaker verification که خروجی embedding تولید می‌کنند استفاده کنید (مثلاً مدل‌های مبتنی بر TFLite).
- نمونه‌ی `SpeakerVerification.kt` به عنوان placeholder قرار داده شده — نیاز به اضافه شدن مدل و منطق مقایسه دارد.

Spotify / Podcast:
- برای پخش مستقیم از Spotify نیازمند ثبت اپ و افزودن SDK اسپاتیفای هستید. جایگزین محلی این امکان وجود دارد که فایل‌های پادکست را در `app/src/main/assets/podcasts/` قرار دهید.

Bitrise:
- برای استفاده‌ی ایمن، کلیدها (keystore, Gemini API keys, Spotify client_id/secret) را به Secrets در Bitrise اضافه کنید و در bitrise.yml متغیرها را ارجاع دهید.

دانلود فایل ZIP:
- من فایل ZIP نهایی را در مسیر sandbox ایجاد کرده‌ام. اگر مرورگرتان ارور `not found` نشان می‌دهد، لطفاً این لینک را امتحان کنید یا به من بگویید خطا چه زمانی رخ می‌دهد.
\n\n## V5 — نهایی (کتابخانه‌ها و مدل‌های واقعی)\nاین نسخه کدهای لازم برای استفاده از Porcupine (wake-word)، Vosk (ASR) و TFLite speaker-verification را در پروژه قرار می‌دهد.\n**مهم:** به دلیل حجم و لایسنس من نمی‌توانم مدل‌های باینری را اینجا آپلود کنم. لطفاً مراحل زیر را دنبال کنید:\n1. Porcupine: از picovoice.ai دریافت کنید، فایل .ppn مربوط به کلمه شما را در `app/src/main/assets/` قرار دهید و dependency را در Gradle اضافه کنید (هم اکنون mavenCentral entry اضافه شده).\n2. Vosk: مدل کوچک فارسی را در `app/src/main/assets/vosk-model-small-fa/` قرار دهید. در `VoskWrapperImpl` این نام استفاده شده است.\n3. Speaker verification: مدل tflite را در `app/src/main/assets/speaker_verification.tflite`.\n\n## دانلود: اگر لینک قبلی not found بود، این لینک جدید را امتحان کن:\n[Download final Skynet v5 ZIP](sandbox:/mnt/data/skynet_android_project_v5.zip)\n

## Quick setup for end-users

Open the app, go to Settings and paste your API keys (Gemini, Spotify, etc.). All keys are stored securely using EncryptedSharedPreferences. No keys are hardcoded in the project.

If building on Bitrise, add the keystore and secrets in Bitrise Secrets.

package com.example.skynet.commands

import android.content.Context
import android.content.Intent
import android.database.Cursor
import android.net.Uri
import android.provider.ContactsContract
import android.telephony.SmsManager
import android.util.Log
import com.example.skynet.audio.TTSManager
import android.provider.ContactsContract.CommonDataKinds.Phone

class CommandProcessor(private val ctx: Context, private val tts: TTSManager) {

    fun process(command: String) {
        val c = command.lowercase()
        when {
            c.contains("تماس با") || c.contains("call") -> handleCallByName(c)
            c.contains("پیام به") || c.contains("send message to") -> handleSmsByName(c)
            c.contains("آلارم") -> handleAlarm(c)
            c.contains("سایلنت") || c.contains("بی‌صدا") -> handleSilent()
            c.contains("بلند کن") || c.contains("کم کن") -> adjustVolume(c.contains("بلند"))
            c.contains("جوک") -> handleTellJoke()
            else -> tts.speak("متوجه نشدم، لطفا دوباره بگو.")
        }
    }

    private fun findContactNumber(name: String): String? {
        val uri: Uri = ContactsContract.CommonDataKinds.Phone.CONTENT_URI
        val projection = arrayOf(Phone.DISPLAY_NAME, Phone.NUMBER)
        val selection = "${Phone.DISPLAY_NAME} LIKE ?"
        val cursor: Cursor? = ctx.contentResolver.query(uri, projection, selection, arrayOf("%$name%"), null)
        cursor?.use {
            if (it.moveToFirst()) {
                val num = it.getString(it.getColumnIndexOrThrow(Phone.NUMBER))
                return num
            }
        }
        return null
    }

    private fun extractName(c: String): String? {
        // naive: get token after "با" or "به" etc.
        val parts = c.split(" ")
        val idx = parts.indexOf("با")
        if (idx >=0 && parts.size > idx+1) return parts[idx+1]
        val idx2 = parts.indexOf("به")
        if (idx2 >=0 && parts.size > idx2+1) return parts[idx2+1]
        return null
    }

    private fun handleCallByName(c: String) {
        val name = extractName(c) ?: run { tts.speak("نام مخاطب را بگویید"); return }
        val num = findContactNumber(name)
        if (num != null) {
            val i = Intent(Intent.ACTION_CALL)
            i.data = Uri.parse("tel:$num")
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            try { ctx.startActivity(i); tts.speak("تماس با $name برقرار شد") } catch (e: Exception){ tts.speak("اجازه تماس موجود نیست یا خطا رخ داد") }
        } else {
            tts.speak("مخاطب پیدا نشد")
        }
    }

    private fun handleSmsByName(c: String) {
        val name = extractName(c) ?: run { tts.speak("نام مخاطب را بگویید"); return }
        val num = findContactNumber(name)
        if (num != null) {
            // safer: open SMS app with prefilled number and text so user confirms
            val intent = Intent(Intent.ACTION_VIEW)
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            intent.data = Uri.parse("smsto:$num")
            intent.putExtra("sms_body", "سلام از اسکای نت")
            try { ctx.startActivity(intent); tts.speak("پیام آماده شد، لطفا ارسال را تایید کنید") } catch (e: Exception) { tts.speak("قادر به باز کردن پیام‌رسان نیستم") }
        } else {
            tts.speak("مخاطب پیدا نشد")
        }
    }

    private fun handleAlarm(c: String) {
        val i = Intent(AlarmClock.ACTION_SET_ALARM)
        i.putExtra(AlarmClock.EXTRA_MESSAGE, "Skynet Alarm")
        i.putExtra(AlarmClock.EXTRA_HOUR, 16)
        i.putExtra(AlarmClock.EXTRA_MINUTES, 0)
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        try { ctx.startActivity(i); tts.speak("آلارم تنظیم شد") } catch (e: Exception){ tts.speak("نمی‌توانم آلارم تنظیم کنم") }
    }

    private fun handleSilent() {
        val am = ctx.getSystemService(Context.AUDIO_SERVICE) as android.media.AudioManager
        try { am.ringerMode = android.media.AudioManager.RINGER_MODE_SILENT; tts.speak("گوشی در حالت سایلنت قرار گرفت") } catch (e: Exception) { tts.speak("نمی‌توانم حالت سایلنت را تنظیم کنم") }
    }

    private fun adjustVolume(up: Boolean) {
        val am = ctx.getSystemService(Context.AUDIO_SERVICE) as android.media.AudioManager
        am.adjustStreamVolume(android.media.AudioManager.STREAM_MUSIC, if (up) android.media.AudioManager.ADJUST_RAISE else android.media.AudioManager.ADJUST_LOWER, 0)
        tts.speak(if (up) "صدا افزایش یافت" else "صدا کاهش یافت")
    }

    private fun handleTellJoke() {
        // placeholder - ideally request from repository
        tts.speak("یه جوک میگم: چرا کامپیوترها همیشه خنک‌اند؟ چون فن دارند.")
    }
}

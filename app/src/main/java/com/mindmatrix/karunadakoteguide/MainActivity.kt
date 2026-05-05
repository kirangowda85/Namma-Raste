package com.mindmatrix.karunadakoteguide

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var prefs: SharedPreferences
    private var selectedFort = FortRepository.forts.first()
    private var selectedLandmark = selectedFort.landmarks.first()
    private var selectedLanguage = Language.ENGLISH

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = getSharedPreferences("kote_progress", MODE_PRIVATE)
        requestNotificationPermission()
        showFortSelection()
    }

    private fun showFortSelection() {
        stopAudio()
        val root = verticalRoot()
        root.addView(heroTitle("Karunada-Kote Guide", "Virtual historian for Karnataka forts"))
        FortRepository.forts.forEach { fort ->
            root.addView(panel {
                addView(title(fort.name))
                addView(body("${fort.location} • ${fort.period}"))
                addView(body(fort.description))
                addView(body("${visitedCount(fort)} of ${fort.landmarks.size} landmarks unlocked"))
                addView(primaryButton("Explore fort") {
                    selectedFort = fort
                    selectedLandmark = fort.landmarks.first()
                    showGuidedMap()
                })
            })
        }
        setContentView(scroll(root))
    }

    private fun showGuidedMap() {
        val root = verticalRoot()
        root.addView(header(selectedFort.name, "Guided map"))

        val map = GuidedMapView(this)
        map.fort = selectedFort
        map.activeLandmark = selectedLandmark
        val mapFrame = FrameLayout(this).apply {
            setBackgroundResource(R.drawable.map_frame)
            setPadding(dp(10), dp(10), dp(10), dp(10))
            addView(map, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(280)))
        }
        root.addView(mapFrame)

        selectedFort.landmarks.forEach { landmark ->
            root.addView(panel {
                addView(title(landmark.name))
                addView(body(landmark.subtitle))
                addView(body(if (isVisited(selectedFort, landmark)) "Unlocked" else "Not visited yet"))
                addView(primaryButton("Hear history") {
                    selectedLandmark = landmark
                    showHistory()
                })
            })
        }

        root.addView(secondaryButton("Change fort") { showFortSelection() })
        setContentView(scroll(root))
    }

    private fun showHistory() {
        val root = verticalRoot()
        root.addView(header(selectedLandmark.name, "Historical audio"))
        root.addView(languageButtons())
        root.addView(panel {
            addView(title(selectedLandmark.subtitle))
            addView(body(currentStory()))
            addView(primaryButton("Play narration") { playAudio(currentStory()) })
            addView(secondaryButton("Stop audio") { stopAudio() })
        })
        root.addView(primaryButton("Photo challenge") { showChallenge() })
        root.addView(secondaryButton("Back to map") { showGuidedMap() })
        setContentView(scroll(root))
    }

    private fun showChallenge() {
        val root = verticalRoot()
        root.addView(header("Photo Challenge", selectedFort.name))
        root.addView(panel {
            addView(title("Find ${selectedLandmark.name}"))
            addView(body("Stand near the landmark, frame the stonework clearly, and capture your visit memory."))
            addView(body("Prototype action: tap complete to mark this location as unlocked."))
            addView(primaryButton("Complete challenge") {
                prefs.edit().putBoolean(key(selectedFort, selectedLandmark), true).apply()
                showGuidedMap()
            })
        })
        root.addView(secondaryButton("Back to story") { showHistory() })
        setContentView(scroll(root))
    }

    private fun languageButtons(): View {
        return LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            addView(primaryButton("English") {
                selectedLanguage = Language.ENGLISH
                showHistory()
            }, LinearLayout.LayoutParams(0, dp(48), 1f).withMargins(end = 6))
            addView(primaryButton("Kannada") {
                selectedLanguage = Language.KANNADA
                showHistory()
            }, LinearLayout.LayoutParams(0, dp(48), 1f).withMargins(start = 6))
        }
    }

    private fun currentStory(): String {
        return when (selectedLanguage) {
            Language.ENGLISH -> selectedLandmark.storyEnglish
            Language.KANNADA -> selectedLandmark.storyKannada
        }
    }

    private fun playAudio(story: String) {
        val intent = Intent(this, StoryAudioService::class.java).putExtra(StoryAudioService.EXTRA_STORY, story)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) startForegroundService(intent) else startService(intent)
    }

    private fun stopAudio() {
        stopService(Intent(this, StoryAudioService::class.java))
    }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 10)
        }
    }

    private fun verticalRoot(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(18), dp(16), dp(24))
            setBackgroundColor(Color.rgb(244, 231, 204))
        }
    }

    private fun scroll(content: View): ScrollView = ScrollView(this).apply { addView(content) }

    private fun heroTitle(title: String, subtitle: String): View {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(0, dp(20), 0, dp(18))
            addView(TextView(context).apply {
                text = title
                textSize = 30f
                setTextColor(Color.rgb(58, 39, 25))
                gravity = Gravity.CENTER
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            })
            addView(TextView(context).apply {
                text = subtitle
                textSize = 15f
                setTextColor(Color.rgb(86, 68, 48))
                gravity = Gravity.CENTER
            })
        }
    }

    private fun header(title: String, subtitle: String): View {
        return panel {
            addView(title(title))
            addView(body(subtitle))
        }
    }

    private fun panel(build: LinearLayout.() -> Unit): View {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundResource(R.drawable.parchment_panel)
            setPadding(dp(14), dp(14), dp(14), dp(14))
            build()
        }.also {
            it.layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
            ).withMargins(bottom = 12)
        }
    }

    private fun title(textValue: String): TextView {
        return TextView(this).apply {
            text = textValue
            textSize = 20f
            setTextColor(Color.rgb(45, 33, 24))
            setTypeface(typeface, android.graphics.Typeface.BOLD)
            setPadding(0, 0, 0, dp(6))
        }
    }

    private fun body(textValue: String): TextView {
        return TextView(this).apply {
            text = textValue
            textSize = 15f
            setTextColor(Color.rgb(65, 52, 39))
            setLineSpacing(2f, 1.05f)
            setPadding(0, 0, 0, dp(8))
        }
    }

    private fun primaryButton(textValue: String, action: () -> Unit): Button {
        return Button(this).apply {
            text = textValue
            setTextColor(Color.WHITE)
            textSize = 14f
            setBackgroundResource(R.drawable.royal_button)
            setOnClickListener { action() }
        }
    }

    private fun secondaryButton(textValue: String, action: () -> Unit): Button {
        return Button(this).apply {
            text = textValue
            setTextColor(Color.WHITE)
            textSize = 14f
            setBackgroundResource(R.drawable.secondary_button)
            setOnClickListener { action() }
        }
    }

    private fun isVisited(fort: Fort, landmark: Landmark): Boolean = prefs.getBoolean(key(fort, landmark), false)

    private fun visitedCount(fort: Fort): Int = fort.landmarks.count { isVisited(fort, it) }

    private fun key(fort: Fort, landmark: Landmark): String = "${fort.id}_${landmark.name}"

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

    private fun LinearLayout.LayoutParams.withMargins(
        start: Int = 0,
        top: Int = 0,
        end: Int = 0,
        bottom: Int = 0,
    ): LinearLayout.LayoutParams {
        setMargins(dp(start), dp(top), dp(end), dp(bottom))
        return this
    }
}

enum class Language {
    ENGLISH,
    KANNADA,
}

class GuidedMapView(context: Context) : View(context) {
    var fort: Fort = FortRepository.forts.first()
    var activeLandmark: Landmark = fort.landmarks.first()

    private val wallPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(122, 80, 50)
        style = Paint.Style.STROKE
        strokeWidth = 8f
    }
    private val pathPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(93, 112, 72)
        style = Paint.Style.STROKE
        strokeWidth = 5f
    }
    private val pinPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.rgb(143, 52, 45) }
    private val userPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.rgb(27, 91, 129) }
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(45, 33, 24)
        textSize = 30f
        typeface = android.graphics.Typeface.DEFAULT_BOLD
    }
    private val smallTextPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(45, 33, 24)
        textSize = 24f
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val w = width.toFloat()
        val h = height.toFloat()
        val fortPath = Path().apply {
            moveTo(w * 0.12f, h * 0.18f)
            lineTo(w * 0.82f, h * 0.12f)
            lineTo(w * 0.92f, h * 0.62f)
            lineTo(w * 0.55f, h * 0.90f)
            lineTo(w * 0.16f, h * 0.76f)
            close()
        }
        canvas.drawPath(fortPath, wallPaint)
        canvas.drawLine(w * 0.20f, h * 0.72f, w * 0.70f, h * 0.22f, pathPaint)
        canvas.drawLine(w * 0.70f, h * 0.22f, w * 0.82f, h * 0.65f, pathPaint)

        fort.landmarks.forEach { landmark ->
            val lx = landmark.x * w
            val ly = landmark.y * h
            canvas.drawCircle(lx, ly, if (landmark == activeLandmark) 18f else 13f, pinPaint)
            canvas.drawText(landmark.name.take(18), lx + 16f, ly - 12f, smallTextPaint)
        }

        val userX = (activeLandmark.x - 0.09f).coerceIn(0.08f, 0.92f) * w
        val userY = (activeLandmark.y + 0.08f).coerceIn(0.08f, 0.92f) * h
        canvas.drawCircle(userX, userY, 16f, userPaint)
        canvas.drawText("You", userX + 18f, userY + 8f, textPaint)
    }
}

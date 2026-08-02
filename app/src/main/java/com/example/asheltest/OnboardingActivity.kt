package com.example.asheltest

import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.viewpager2.widget.ViewPager2

class OnboardingActivity : AppCompatActivity() {

    private lateinit var viewPager: ViewPager2
    private lateinit var indicatorLayout: LinearLayout
    private lateinit var tvTitle: TextView
    private lateinit var tvDescription: TextView
    private lateinit var btnNext: ImageButton
    private lateinit var progressBar: ProgressBar

    private val pages by lazy {
        listOf(
            OnboardingPage(
                getString(R.string.title_1),
                getString(R.string.desc_1),
                R.layout.slide_stats
            ),
            OnboardingPage(
                getString(R.string.title_2),
                getString(R.string.desc_2),
                R.layout.slide_tasks
            ),
            OnboardingPage(
                getString(R.string.title_3),
                getString(R.string.desc_3),
                R.layout.slide_requests
            )
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        viewPager = findViewById(R.id.viewPager)
        indicatorLayout = findViewById(R.id.indicator_layout)
        tvTitle = findViewById(R.id.tv_title)
        tvDescription = findViewById(R.id.tv_description)
        btnNext = findViewById(R.id.btn_next)
        progressBar = findViewById(R.id.progress_bar)

        setupViewPager()
        setupIndicators()
        setCurrentIndicator(0)
        progressBar.progress = 33
    }

    private fun setupViewPager() {
        val adapter = OnboardingAdapter(pages)
        viewPager.adapter = adapter
        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                setCurrentIndicator(position)
                tvTitle.text = pages[position].title
                tvDescription.text = pages[position].description
                
                // Update progress bar
                val progress = when(position) {
                    0 -> 33
                    1 -> 66
                    else -> 100
                }
                progressBar.setProgress(progress, true)
            }
        })

        btnNext.setOnClickListener {
            // Add scale animation for click feedback
            it.animate().scaleX(0.9f).scaleY(0.9f).setDuration(100).withEndAction {
                it.animate().scaleX(1f).scaleY(1f).setDuration(100).start()
            }.start()

            if (viewPager.currentItem + 1 < pages.size) {
                viewPager.currentItem += 1
            } else {
                // Finish onboarding
                finish()
            }
        }
    }

    private fun setupIndicators() {
        val indicators = arrayOfNulls<ImageView>(pages.size)
        val layoutParams: LinearLayout.LayoutParams =
            LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        layoutParams.setMargins(8, 0, 8, 0)

        for (i in indicators.indices) {
            indicators[i] = ImageView(applicationContext)
            indicators[i]?.apply {
                setImageDrawable(
                    ContextCompat.getDrawable(
                        applicationContext,
                        R.drawable.indicator_dot
                    )
                )
                this.layoutParams = layoutParams
            }
            indicatorLayout.addView(indicators[i])
        }
    }

    private fun setCurrentIndicator(index: Int) {
        val childCount = indicatorLayout.childCount
        for (i in 0 until childCount) {
            val imageView = indicatorLayout.getChildAt(i) as ImageView
            imageView.isSelected = (i == index)
        }
    }
}
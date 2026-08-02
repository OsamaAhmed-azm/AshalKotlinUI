# Implementation Plan - Onboarding & Splash Screens (XML)

Build the Splash screen and Onboarding flow (3 screens) as shown in the design using Android XML layouts and Activities.

## User Review Required

> [!IMPORTANT]
> The design uses Arabic text (RTL). The implementation will support RTL by using `layout_marginStart` instead of `layout_marginLeft`, etc.
> The assets (logo, background patterns, icons) are not provided. I will use placeholders and provide a guide on where to place them.

## Proposed Changes

### [Component] Resources & Theming

#### [MODIFY] [colors.xml](file:///C:/Users/Master/Desktop/projects/ashelTest/app/src/main/res/values/colors.xml)
Add brand-specific colors:
- `purple_brand`: Primary vibrant purple.
- `purple_light`: Background lavender.
- `text_primary`: Dark gray for headers.
- `text_secondary`: Lighter gray for descriptions.

#### [NEW] Drawables
- `bg_curved_bottom.xml`: A white background with a curved top for the content area.
- `ic_next_arrow.xml`: The arrow icon for the button.
- `btn_circle_purple.xml`: Background for the circular next button.
- `indicator_dot.xml`: Shape for the page indicator.

---

### [Component] Splash Screen

#### [NEW] [activity_splash.xml](file:///C:/Users/Master/Desktop/projects/ashelTest/app/src/main/res/layout/activity_splash.xml)
Layout with the logo in the center, background pattern, and a loading spinner at the bottom.

#### [NEW] [SplashActivity.kt](file:///C:/Users/Master/Desktop/projects/ashelTest/app/src/main/java/com/example/asheltest/SplashActivity.kt)
Simple activity that shows the splash screen and navigates to `OnboardingActivity` after a delay.

---

### [Component] Onboarding Flow

#### [NEW] [activity_onboarding.xml](file:///C:/Users/Master/Desktop/projects/ashelTest/app/src/main/res/layout/activity_onboarding.xml)
Container layout using `ViewPager2` for sliding between onboarding screens. Includes the bottom persistent area with the Title, Description, Indicator, and Next Button.

#### [NEW] [item_onboarding_slide.xml](file:///C:/Users/Master/Desktop/projects/ashelTest/app/src/main/res/layout/item_onboarding_slide.xml)
A generic layout used by the ViewPager to display the top visual part of each screen.

#### [NEW] [OnboardingActivity.kt](file:///C:/Users/Master/Desktop/projects/ashelTest/app/src/main/java/com/example/asheltest/OnboardingActivity.kt)
Handles the ViewPager logic, button clicks, and page indicator updates.

---

## Verification Plan

### Manual Verification
- Deploy to an emulator/device.
- Verify the Splash screen appears and transitions.
- Swipe through the Onboarding screens.
- Click the purple button to move to the next slide.
- Verify RTL support (if device language is Arabic).

## Assets Hint
- **Logo**: Export the "ASAHL" logo as an SVG and place it in `res/drawable` as `ic_logo.xml`.
- **Background Pattern**: The faint star/geometric pattern should be exported as a transparent PNG and set as `android:background` in the main layouts.
- **Card Icons**: The icons inside the stats and task cards (checkmarks, clock, etc.) should be placed in `res/drawable`.
- **Illustration**: The complex visuals (stats cards, task list, request cards) can be exported as high-res PNGs or implemented as separate layouts if dynamic data is needed. For this plan, I will use placeholders or simplified layouts.

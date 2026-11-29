#!/usr/bin/env bash
set -euo pipefail
app=com.nghialcvn.speakivra
adb shell wm size 720x1560
adb shell wm density 280
adb install -r dist/*.apk
adb shell pm grant "$app" android.permission.POST_NOTIFICATIONS
adb install -r -t app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk
for spec in 'ExtraPracticeFlowTest#exerciseAcceptsEquivalentAnswerButHintAndListeningNeverCompleteAQuestion' 'ExtraPracticeFlowTest#partialClockAnswerKeepsWrongWordsColoredAndUnlocksAtTheSharedThreshold' 'ChineseCourseFlowTest#typedTranslationCannotCompleteUntilCheckedAndDoesNotTouchEnglish'; do
    adb shell am instrument -w -e class "$app.$spec" "$app.test/androidx.test.runner.AndroidJUnitRunner" | tee result.txt
    cat result.txt >> ui-test-output.txt
    grep -Eq 'OK \(1 test\)' result.txt
done
adb pull "/sdcard/Android/data/$app/files/ui-screenshots" ui-review

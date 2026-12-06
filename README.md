# 비우짓다 (release.jitda)

마음에 남은 감정과 생각을 종이에 적고, 쓰레기통에 버리는 짧은 경험을 제공하는 Android 앱입니다.

## 주요 흐름

1. 홈에서 감정 정리를 시작합니다.
2. 종이에 생각이나 감정을 적습니다.
3. 쓰레기 버리기를 눌러 작성한 내용을 지우고 완료 화면으로 이동합니다.

작성 내용은 저장하지 않습니다.

## 개발 환경

- Kotlin
- Jetpack Compose
- MVVM (`ViewModel` + `StateFlow`)

## 빌드

Windows:

```powershell
.\gradlew.bat :app:assembleDebug
```

APK는 `app/build/outputs/apk/debug/app-debug.apk`에 생성됩니다.

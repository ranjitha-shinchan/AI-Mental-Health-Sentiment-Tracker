# 🧠 AIMHST: AI Mental Health Sentiment Tracker

An Android application that detects a user's emotional state from **facial expressions (CNN)** and **speech (Speech-to-Text + NLP)**, fuses both signals, and responds with **Generative AI guidance, mood-based YouTube videos, grounding exercises, breathing, puzzles and journaling**. Mood history is stored securely in Firebase and shown as daily, weekly and monthly reports.

> **Disclaimer:** AIMHST is a self-awareness and wellness tool. It does **not** diagnose mental health conditions, give medical or pharmacological advice, or replace licensed professionals.

**Final Year Major Project** | Department of CSE, BEC, BGK | Visvesvaraya Technological University (VTU)

---

## 📌 Table of Contents
1. [Problem Statement](#-problem-statement)
2. [Objectives](#-objectives)
3. [Key Features](#-key-features)
4. [System Architecture](#-system-architecture)
5. [Modules](#-modules)
6. [Tech Stack](#-tech-stack)
7. [Algorithms and Models](#-algorithms-and-models)
8. [Security and Privacy](#-security-and-privacy)
9. [Results](#-results)
10. [App Screens](#-app-screens)
11. [Installation and Setup](#-installation-and-setup)
12. [Testing](#-testing)
13. [Limitations and Scope](#-limitations-and-scope)
14. [Future Work](#-future-work)
15. [References](#-references)

---
## 🎯 Problem Statement
Most mental health apps depend on **manual mood logging** (picking "Happy" or "Sad" from a list). This causes recall bias, user fatigue and inconsistent tracking. Existing apps are also:
- **Unimodal**: they do not combine facial expression and speech cues.
- **Non-adaptive**: they give generic, one-size-fits-all advice after a mood is recorded.
- **Weak on data security**: little input validation and no safe long-term storage of emotional history.

AIMHST addresses these gaps with automatic multimodal emotion detection, personalized AI support and secure cloud-backed tracking.

## 🎯 Objectives
- Build an intuitive Android app for continuous emotional self-awareness.
- Implement a multimodal pipeline: **CNN** for facial expressions and **NLP** on speech-to-text, classifying **Happy, Sad, Excited, Neutral**.
- Use **Generative AI** for personalized guidance, plus a **mood-based YouTube** recommendation engine.
- Provide a **Grounding feature**, guided breathing, focus games/puzzles and a digital journal.
- Secure users with **Firebase Authentication** and client-side validation (email format and exactly 10-digit phone number).
- Store mood history in Firebase and generate **daily, weekly and monthly** trend reports.

---

## ✨ Key Features
| Feature | Description |
|---|---|
| 🎭 Multimodal emotion detection | CNN on facial frames + speech-to-text sentiment (NLP), fused into one mood |
| 🤖 Generative AI guidance | Empathetic, mood-aware wellness suggestions and AI summary of the user's speech |
| ▶️ Mood-based YouTube videos | Motivational, relaxing or mindfulness content picked from the detected mood |
| 🌿 Grounding (5-4-3-2-1) | Guided sensory grounding with an interactive text area for thoughts and observations |
| 🫁 Breathing exercises | Animated, paced deep-breathing visualizer |
| 🧩 Puzzles and mini-games | Focus-enhancing activities to break rumination |
| 📓 Personal diary | Journaling of daily thoughts and triggers |
| 📊 Dashboard and reports | Mood distribution, trends and class-insight suggestions (daily, weekly, monthly) |
| 🆘 SOS | Quick-access support module in the navigation drawer |
| 🔐 Secure login | Firebase Auth with email regex and 10-digit phone validation |

---

## 🏗 System Architecture
The system has a layered flow:

1. **Input layer**: register/login, upload a short video, speech, journal text.
2. **Multimedia acquisition**: front camera frames (CameraX) and microphone audio (16 kHz mono).
3. **Facial emotion recognition**: face detection → ROI crop → grayscale/normalize → CNN (TensorFlow Lite) → softmax over 4 emotions.
4. **Speech-to-Text**: audio → transcript.
5. **NLP sentiment analysis**: tokenization, stop-word removal, lemmatization → sentiment/emotion classification.
6. **Multimodal fusion**: decision-level (late) fusion with confidence-weighted averaging.
7. **Generative AI**: personalized wellness suggestions for the fused mood.
8. **Firebase**: Authentication, Realtime Database (profiles, moods, journals) and Cloud Storage (media).
9. **Wellbeing layer**: YouTube recommendations, grounding, breathing, puzzles, journaling.
10. **Reporting**: daily, weekly and monthly mood summaries shown in the app.

*(Add your architecture, use-case, database and deployment diagrams from the report here.)*

---

## 🧩 Modules
1. **Authentication and Profile**: Firebase Auth, JWT-based sessions, regex email check, strict 10-digit phone check.
2. **Multimedia Input**: CameraX frames and AudioRecord (16 kHz, mono) with noise filtering.
3. **Facial Emotion Detection**: CNN (Conv + ReLU + BatchNorm + MaxPool + Dense + Softmax), optimized with TFLite quantization.
4. **Speech and Sentiment Analysis**: STT + NLP polarity and emotion classification.
5. **Multimodal Fusion**: late fusion with confidence weights and conflict resolution.
6. **Wellbeing Recommendation**: GenAI advice, YouTube videos and mood-based activities.
7. **Firebase Data Management**: per-user (UID) data tree, security rules, offline persistence.
8. **Mood History and Reporting**: aggregation into daily, weekly and monthly charts.
9. **Dashboard**: latest mood, suggestions, quick access to all tools.
10. **Security and Privacy**: TLS, AES-256 at rest, RBAC rules, transient processing of face and voice data.

---

## 🛠 Tech Stack
| Area | Technology |
|---|---|
| Platform | Android (API 26 / Android 8.0 or higher) |
| Language and UI | Java, XML (Material Design) |
| IDE / Build | Android Studio, Gradle |
| Facial emotion model | CNN trained in Python (TensorFlow/Keras), deployed with **TensorFlow Lite**; OpenCV |
| Dataset | **FER-2013** and other facial emotion datasets |
| Speech | Android SpeechRecognizer / Speech-to-Text |
| NLP | VADER, NLTK, Hugging Face Transformers |
| Generative AI | Gemini / OpenAI API (via a protected backend) |
| Backend | Firebase Authentication, Realtime Database, Cloud Storage |
| Media | YouTube Data API v3 |
| Camera | CameraX API |

---

## 🧮 Algorithms and Models
**CNN facial emotion recognition.** Input is a 48×48 (or 224×224) face crop, normalized to 0–1. Stacked Conv + ReLU + BatchNorm + MaxPool layers extract features, then dense layers with Softmax output a probability for each of Happy, Sad, Excited and Neutral. The model is converted with TensorFlow Lite using float16/int8 quantization for fast on-device inference.

**Speech-to-Text and NLP.** Audio is sampled at 16 kHz and converted to MFCC/spectrogram features. The transcript goes through tokenization, stop-word removal and lemmatization, then a sentiment/emotion classifier.

**Multimodal fusion (late fusion).** The CNN gives `P_visual` and the NLP model gives `P_text`. They are combined with **adaptive confidence weights** (lighting and face-detection confidence for vision; transcript quality and noise for speech). If the two disagree (for example a smiling face with a distressed transcript), the system **biases toward the negative/vulnerable state** so distress is not missed.

**Recommendation:** `R = G(M, H, P)`, where `M` is the detected mood, `H` the mood history, `P` the user preferences and `G` the Generative AI function.

**Mood tracking:** the average mood score over `n` sessions is used to build trend reports.

---

## 🔒 Security and Privacy
- Firebase Authentication with client-side **regex email validation** and **exactly 10-digit phone** validation.
- Tokens (JWT) stored using Android Keystore-backed storage.
- **TLS 1.3** in transit and **AES-256** at rest.
- **Firebase Security Rules**: users can read and write only their own data (ownership-based access control).
- **Data minimization:** camera frames and audio are processed transiently and not stored without consent.
- Offline caching with automatic sync when the connection returns.

---

## 📈 Results
| Approach | Precision | Recall | F1 | Accuracy | Latency |
|---|---|---|---|---|---|
| Text-only NLP (DistilBERT) | 85.4% | 86.1% | 85.7% | 86.2% | 110 ms |
| Facial CNN (MobileNetV2) | 87.8% | 88.4% | 88.1% | 88.5% | 85 ms |
| Acoustic classifier (1D-CNN) | 85.1% | 85.9% | 85.5% | 85.8% | 95 ms |
| Dual-stream late fusion (Text + Acoustic) | 89.6% | 88.9% | 89.2% | 89.4% | 165 ms |
| **Proposed multimodal (CNN + NLP)** | **93.8%** | **92.5%** | **93.1%** | **93.6%** | 180 ms |

**Other highlights**
- Multimodal fusion reduced false emotion classifications by about **14%** compared with single-modality detection.
- On-device CNN inference under **45 ms per frame**; end-to-end response about **1.2 to 1.8 s**.
- Speech recognition word error rate under **7.5%** in moderate noise.
- Mood-based YouTube relevance about **88.5%**; activity recommendation acceptance about **87.6%**.
- **100%** pass rate on email and 10-digit phone validation tests.
- App RAM footprint under **130 MB**.

---

## 📱 App Screens
Navigation drawer modules: **Home, Dashboard, AI Assistant, Breathing Exercise, Personal Diary, Puzzle, SOS, Videos, My Account**, plus Privacy and About pages.

Workflow: **Select video → Process video → Emotion and confidence shown → Transcript and AI summary → Submit to Firebase → View on Dashboard.**

| Login | Register | Home | Emotion Result | Dashboard |
|---|---|---|---|---|
| ![Login](screenshots/login.png) | ![Register](screenshots/register.png) | ![Home](screenshots/home.png) | ![Result](screenshots/result.png) | ![Dashboard](screenshots/dashboard.png) |

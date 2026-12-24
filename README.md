Wellness and recommendations
Owns mood-specific guidance, YouTube WebView, grounding, paced breathing, arithmetic focus mini-game, journaling UI, optional generative AI client/backend and tests. Firebase diary persistence is an integration call to Student 1, not duplicated here.

## Setup
Host includes this folder's Android Java and XML sources. No additional Android libraries beyond host Firebase. YouTube WebView loads mood-specific search pages; select a video to play if WebView permits it. YouTube may restrict playback or require browser sign-in; an external browser fallback is included. You can also enter an approved 11-character video ID to load its watch page directly in WebView. These search results are not clinically reviewed or curated. To use approved video IDs from the actual project, replace the search mapping with reviewed watch URLs. No raw diary/face/speech is sent to the guidance backend.

Optional GenAI: Python 3.10/3.11, `cd backend`, `pip install -r requirements.txt`. Set `GOOGLE_APPLICATION_CREDENTIALS` or managed Firebase application-default credentials, `GEMINI_API_KEY` and `GEMINI_MODEL` to a valid model ID from your account. Deploy `gunicorn --bind 0.0.0.0:8080 app:app` behind HTTPS. Before exposure, configure rate limiting, timeouts, secret management and monitoring without sensitive logs. Set Student 1 `GUIDANCE_URL` to `https://YOUR_HOST/guidance`. Endpoint verifies Firebase ID token and accepts only one mood label after consent. Local suggestions remain available if not configured. Model outputs are unvalidated general suggestions, not clinical advice; review for safety before production.

## Test
From this folder: `javac -d out android/src/main/java/com/tour2tech/mentalhealth/WellnessRecommender.java tests/WellnessRecommenderTest.java` and `java -cp out WellnessRecommenderTest`. For device and backend tests see tests/manual_test_plan.md. Do not claim tests passed unless executed. Commit this directory only; see CONTRIBUTION_RECORD.md.

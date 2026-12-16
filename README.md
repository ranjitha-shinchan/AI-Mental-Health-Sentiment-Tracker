# Student 3 — NLP and speech-to-text
Owns Android speech intent, editable transcript UI, English rule-based sentiment classification and unit test. No trained NLP model was supplied. The implementation uses explicit lexical categories, simple negation handling and uncertainty on conflicting cues rather than pretending to use a trained model. It does not detect sarcasm, Hindi/Marathi, clinical distress or mental-health diagnoses. No text is uploaded or saved by this module. Android speech provider can process audio online; user consent precedes launch.

## Integration / dependencies
Host Student 1 includes Java and XML through Gradle sourceSets. No additional external dependencies. Android device needs a speech recognition provider for voice; manual text works without it. Activity returns `mood` to host using `RESULT_OK`.

## Run logic tests
From this folder: `javac -d out android/src/main/java/com/tour2tech/mentalhealth/SentimentEngine.java tests/SentimentEngineTest.java` then `java -cp out SentimentEngineTest`. Device tests: speech cancellation, unsupported speech service, edit transcript, blank input, negation and mixed emotions. Keep actual device results separate.

Commit only this directory after reconciling with actual contribution; see CONTRIBUTION_RECORD.md.

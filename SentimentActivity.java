package com.tour2tech.mentalhealth;

import android.app.*;import android.os.Bundle;import android.content.Intent;import android.speech.RecognizerIntent;import android.widget.*;import java.util.*;
public class SentimentActivity extends Activity {
    EditText input;TextView result;Button accept;String mood="Uncertain";
    @Override public void onCreate(Bundle b){super.onCreate(b);setContentView(R.layout.activity_sentiment);input=findViewById(R.id.sentiment_input);result=findViewById(R.id.sentiment_result);accept=findViewById(R.id.accept_text);accept.setEnabled(false);
        input.addTextChangedListener(new android.text.TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int c,int a){}public void onTextChanged(CharSequence s,int st,int before,int count){accept.setEnabled(false);result.setText("");}public void afterTextChanged(android.text.Editable e){}});
        findViewById(R.id.speak).setOnClickListener(v->new AlertDialog.Builder(this).setMessage("Your speech recognition provider may send audio online. Continue?").setNegativeButton("Cancel",null).setPositiveButton("Speak",(d,w)->speech()).show());
        findViewById(R.id.analyze_text).setOnClickListener(v->{mood=SentimentEngine.classify(input.getText().toString());result.setText("Text estimate: "+mood+". English keyword rules; may miss context.");accept.setEnabled(true);});accept.setOnClickListener(v->{setResult(RESULT_OK,new Intent().putExtra("mood",mood));finish();});}
    void speech(){Intent i=new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL,RecognizerIntent.LANGUAGE_MODEL_FREE_FORM).putExtra(RecognizerIntent.EXTRA_LANGUAGE,"en-IN").putExtra(RecognizerIntent.EXTRA_PROMPT,"Speak your check-in");try{startActivityForResult(i,31);}catch(Exception e){result.setText("Speech recognition unavailable. Type instead.");}}
    @Override protected void onActivityResult(int r,int c,Intent d){super.onActivityResult(r,c,d);if(r==31&&c==RESULT_OK&&d!=null){ArrayList<String> s=d.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);if(s!=null&&!s.isEmpty())input.setText(s.get(0));}}
}

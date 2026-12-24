package com.tour2tech.mentalhealth;

import android.app.*; import android.os.Bundle; import android.content.Intent; import android.widget.*; import com.google.firebase.auth.FirebaseAuth;
public class MainActivity extends Activity {
    String face="Uncertain",text="Uncertain",mood="Uncertain"; TextView result,status;
    @Override public void onCreate(Bundle b){super.onCreate(b);if(FirebaseAuth.getInstance().getCurrentUser()==null){exit();return;}setContentView(R.layout.activity_main);result=findViewById(R.id.fusion);status=findViewById(R.id.home_status);
        if(b!=null){face=b.getString("face","Uncertain");text=b.getString("text","Uncertain");mood=b.getString("mood","Uncertain");} refresh();
        findViewById(R.id.face).setOnClickListener(v->startActivityForResult(new Intent(this,FaceActivity.class),101));
        findViewById(R.id.speech).setOnClickListener(v->startActivityForResult(new Intent(this,SentimentActivity.class),102));
        findViewById(R.id.choose).setOnClickListener(v->choose());findViewById(R.id.wellness).setOnClickListener(v->startActivity(new Intent(this,WellnessActivity.class).putExtra("mood",mood)));
        findViewById(R.id.history).setOnClickListener(v->startActivity(new Intent(this,HistoryActivity.class)));findViewById(R.id.logout).setOnClickListener(v->{FirebaseAuth.getInstance().signOut();exit();});}
    void refresh(){result.setText("Face: "+face+" | Text: "+text+"\nCombined estimate: "+MoodFusion.combine(face,text)+"\nSelected mood: "+mood);}
    void choose(){String[] labels={"Happy","Sad","Excited","Neutral","Uncertain"};new AlertDialog.Builder(this).setTitle("Select your own mood").setItems(labels,(d,i)->{mood=labels[i];refresh();new AlertDialog.Builder(this).setTitle("Save to your private history?").setMessage("Only the selected mood and timestamp will be stored.").setNegativeButton("Not now",null).setPositiveButton("Save",(a,x)->MoodRepository.saveMood(mood,t->runOnUiThread(()->status.setText(t)))).show();}).show();}
    @Override protected void onActivityResult(int r,int c,Intent d){super.onActivityResult(r,c,d);if(c==RESULT_OK&&d!=null){if(r==101)face=d.getStringExtra("mood");if(r==102)text=d.getStringExtra("mood");mood=MoodFusion.combine(face,text);refresh();}}
    @Override protected void onSaveInstanceState(Bundle b){super.onSaveInstanceState(b);b.putString("face",face);b.putString("text",text);b.putString("mood",mood);}
    void exit(){startActivity(new Intent(this,LoginActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK|Intent.FLAG_ACTIVITY_CLEAR_TASK));finish();}
}

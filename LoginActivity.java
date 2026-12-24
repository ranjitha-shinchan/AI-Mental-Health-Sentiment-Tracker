package com.tour2tech.mentalhealth;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import com.google.firebase.auth.FirebaseAuth;
public class LoginActivity extends Activity {
    FirebaseAuth auth; EditText email, password; TextView status;
    @Override public void onCreate(Bundle b) {
        super.onCreate(b); setContentView(R.layout.activity_login);
        auth=FirebaseAuth.getInstance(); email=findViewById(R.id.email); password=findViewById(R.id.password); status=findViewById(R.id.status);
        if(auth.getCurrentUser()!=null){ open(); return; }
        findViewById(R.id.login).setOnClickListener(v->authenticate(false));
        findViewById(R.id.register).setOnClickListener(v->authenticate(true));
        findViewById(R.id.reset).setOnClickListener(v->{String e=email.getText().toString().trim(); if(!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches()){status.setText("Enter a valid email.");return;} auth.sendPasswordResetEmail(e).addOnCompleteListener(this,t->status.setText(t.isSuccessful()?"Check your email for reset instructions.":"Reset request failed. Try again."));});
    }
    void authenticate(boolean register){String e=email.getText().toString().trim(),p=password.getText().toString();if(!android.util.Patterns.EMAIL_ADDRESS.matcher(e).matches()||p.length()<6){status.setText("Enter valid email and password (6+ characters).");return;}
        status.setText("Connecting…"); (register?auth.createUserWithEmailAndPassword(e,p):auth.signInWithEmailAndPassword(e,p)).addOnCompleteListener(this,t->{if(t.isSuccessful())open();else status.setText("Authentication failed. Check credentials and connection.");});}
    void open(){startActivity(new Intent(this,MainActivity.class));finish();}
}

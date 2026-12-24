package com.tour2tech.mentalhealth;

import com.google.firebase.auth.*; import com.google.firebase.database.*; import java.util.*;
public final class MoodRepository {
    public interface Done {void result(String message);}
    static DatabaseReference own(String node){FirebaseUser u=FirebaseAuth.getInstance().getCurrentUser();return u==null?null:FirebaseDatabase.getInstance().getReference(node).child(u.getUid());}
    public static void saveMood(String mood,Done done){if(!MoodFusion.known(mood)&&!"Uncertain".equals(mood)){done.result("Invalid mood");return;}DatabaseReference ref=own("moodHistory");if(ref==null){done.result("Sign in first");return;}Map<String,Object> data=new HashMap<>();data.put("mood",mood);data.put("timestamp",ServerValue.TIMESTAMP);ref.push().setValue(data).addOnCompleteListener(t->done.result(t.isSuccessful()?"Mood saved":"Save failed"));}
    public static void saveDiary(String entry,Done done){DatabaseReference ref=own("diary");if(ref==null||entry.trim().isEmpty()||entry.length()>4000){done.result("Sign in and enter 1–4000 characters");return;}Map<String,Object> data=new HashMap<>();data.put("entry",entry);data.put("timestamp",ServerValue.TIMESTAMP);ref.push().setValue(data).addOnCompleteListener(t->done.result(t.isSuccessful()?"Diary saved":"Save failed"));}
    public static void readSince(String node,long since,ValueEventListener listener){DatabaseReference r=own(node);if(r==null){listener.onCancelled(DatabaseError.fromCode(DatabaseError.PERMISSION_DENIED));return;}r.orderByChild("timestamp").startAt((double)since).addListenerForSingleValueEvent(listener);}
    public static void deleteRecord(String node,String key,Done done){if(!"diary".equals(node)&&!"moodHistory".equals(node)){done.result("Invalid record");return;}DatabaseReference ref=own(node);if(ref==null){done.result("Sign in first");return;}ref.child(key).removeValue().addOnCompleteListener(t->done.result(t.isSuccessful()?"Deleted":"Delete failed"));}
}

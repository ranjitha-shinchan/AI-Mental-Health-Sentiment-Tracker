package com.tour2tech.mentalhealth;

public final class MoodFusion {
    public static boolean known(String s){return "Happy".equals(s)||"Sad".equals(s)||"Excited".equals(s)||"Neutral".equals(s);}
    public static String combine(String face,String text){if(known(face)&&known(text))return face.equals(text)?face:"Uncertain";return known(face)?face:known(text)?text:"Uncertain";}
}

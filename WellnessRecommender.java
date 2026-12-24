package com.tour2tech.mentalhealth;

import java.net.URLEncoder;
public final class WellnessRecommender {
    public static String suggestion(String m){switch(m==null?"Uncertain":m){case "Happy":return "Take a moment to appreciate something positive. Try gratitude journaling.";case "Sad":return "Try a gentle grounding activity or reach out to someone you trust.";case "Excited":return "Channel your energy into a focus puzzle or comfortable breathing.";case "Neutral":return "A short reflection or quiet break may be useful.";default:return "Choose an activity that feels comfortable. You can also skip this check-in.";}}
    public static String videoQuery(String m){switch(m==null?"Uncertain":m){case "Happy":return "gratitude journaling guided exercise";case "Sad":return "gentle grounding exercise mental wellbeing";case "Excited":return "calm focus breathing guided exercise";default:return "short mindfulness exercise for beginners";}}
    public static String videoUrl(String m){try{return "https://www.youtube.com/results?search_query="+URLEncoder.encode(videoQuery(m),"UTF-8");}catch(Exception e){throw new IllegalStateException(e);}}
    public static final String[] GROUND={"Notice 5 things you can see.","Notice 4 things you can feel.","Notice 3 things you can hear.","Notice 2 things you can smell (or imagine).","Notice 1 thing you can taste (or imagine).","Finished. Take your time; stop if uncomfortable."};
}

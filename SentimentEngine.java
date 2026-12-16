package com.tour2tech.mentalhealth;

import java.util.*;
public final class SentimentEngine {
    private static final Set<String> HAPPY=new HashSet<>(Arrays.asList("happy","glad","grateful","joyful","pleased","content","wonderful","good"));
    private static final Set<String> SAD=new HashSet<>(Arrays.asList("sad","unhappy","lonely","upset","down","hurt","miserable","sorrowful"));
    private static final Set<String> EXCITED=new HashSet<>(Arrays.asList("excited","thrilled","enthusiastic","eager","energized","amazing"));
    private static final Set<String> NEUTRAL=new HashSet<>(Arrays.asList("neutral","okay","fine","normal","ordinary","alright"));
    private static final Set<String> NEG=new HashSet<>(Arrays.asList("not","no","never","hardly","don't","isn't","wasn't","amn't"));
    public static String classify(String text){if(text==null||text.trim().isEmpty())return "Uncertain";String[] tokens=text.toLowerCase(Locale.ROOT).replace('’','\'').split("[^a-z']+");int[] scores=new int[4];int neg=0;for(String t:tokens){if(t.isEmpty())continue;if(t.equals("but")||t.equals("however")){neg=0;continue;}if(NEG.contains(t)){neg=3;continue;}int index=HAPPY.contains(t)?0:SAD.contains(t)?1:EXCITED.contains(t)?2:NEUTRAL.contains(t)?3:-1;if(index>=0&&neg==0)scores[index]++;if(neg>0)neg--;}
        int best=0;for(int i=1;i<4;i++)if(scores[i]>scores[best])best=i;if(scores[best]==0)return "Uncertain";for(int i=0;i<4;i++)if(i!=best&&scores[i]>0)return "Uncertain";return new String[]{"Happy","Sad","Excited","Neutral"}[best];}
}

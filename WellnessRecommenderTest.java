import com.tour2tech.mentalhealth.WellnessRecommender;
public class WellnessRecommenderTest {
    public static void main(String[] a){for(String mood:new String[]{"Happy","Sad","Excited","Neutral","Uncertain",null}){if(WellnessRecommender.suggestion(mood).isEmpty()||!WellnessRecommender.videoUrl(mood).startsWith("https://www.youtube.com/results?search_query="))throw new AssertionError();}if(WellnessRecommender.GROUND.length!=6)throw new AssertionError();System.out.println("7 wellness assertions passed");}
}

import com.tour2tech.mentalhealth.SentimentEngine;
public class SentimentEngineTest {
    static void check(String input,String expected){String got=SentimentEngine.classify(input);if(!expected.equals(got))throw new AssertionError(input+": "+got+" != "+expected);}
    public static void main(String[] args){check("I am happy today","Happy");check("I feel sad","Sad");check("I am excited!","Excited");check("I feel neutral","Neutral");check("I am not happy","Uncertain");check("Happy but sad","Uncertain");check("","Uncertain");check("The door is blue","Uncertain");check("I don't feel sad","Uncertain");System.out.println("9 sentiment assertions passed");}
}

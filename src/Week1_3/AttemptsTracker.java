package Week1_3;

public class AttemptsTracker{
    static final int MAX_ATTEMPTS = 10;
    static int currAttempts = 0;

    public static void main(String[] args){
        for(int i = 0; i < 11; i++){
            attempt();
        }
    }

    public static void attempt(){
        if(currAttempts < MAX_ATTEMPTS){
            currAttempts++;
            System.out.println("Attempt "+ currAttempts);
        }
        else{
            System.out.println("Max Attempt reached");
        }
    }
}
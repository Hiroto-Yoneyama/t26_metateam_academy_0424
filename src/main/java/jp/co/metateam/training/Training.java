package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
        int passweight = 10;
        int N = 30;
        int increase = N - passweight;
        System.out.println(increase);
    
        // 問2
        int n = 50;
        int m = 3;
        int p = 10;
        int distributed = m * p;
        int remaining = n - distributed;
        System.out.println(remaining);
        
        // 問3
        String[] messages = {"book", "pen", "car", "computer"};
        int max = messages[0].length();
        int min = messages[0].length();
        for (int i = 0; i < messages.length; i++) {
            int len = messages[i].length();
            if (len > max) {
                max = len;
            }
            if (len < min) {
                min = len;
            }
        }
        System.out.println(max - min);

    
    }
}    

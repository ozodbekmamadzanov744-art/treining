import java.util.Scanner;

public class day_hello {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Какое сейчас время: ");
        int currentTime = sc.nextInt();

        String str;

        if (currentTime >= 7 && currentTime <= 11){
            System.out.println("Доброе утро ");
        }else if (currentTime >= 11 && currentTime <= 15){
            System.out.println("Добрый день ");
        }else {
            System.out.println("Добрый вечер ");
        }
    }
}

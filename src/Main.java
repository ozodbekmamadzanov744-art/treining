import java.util.Random;
import java.util.Scanner;

public class Main{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        int currentTem = rnd.nextInt(20) + (-10);
        System.out.println("Сегодня температура: " + currentTem);

        if (currentTem < 0){
            System.out.println("Оденьтесь потеплее на улице мороз ");
        }else if (currentTem == 0){
            System.out.println("Несмотря на ясную погоду оденьте ветовку");
        }else {
            System.out.println("Можете одеть что полегче ");
        }
    }

}
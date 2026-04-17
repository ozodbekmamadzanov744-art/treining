import java.util.Scanner;

public class password {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);





      while (true) {
          System.out.print("Введите пароль: ");
          String password = sc.nextLine();
          if (password.equals("qwerty")) {
              System.out.println("Добро пожаловать ");
              break;
          } else {
              System.out.println("Вы ввели неправильный пароль повторите попытку ");
          }

      }


    }
}

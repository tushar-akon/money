
import java.util.*;

public class Sample16 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Input Price >");
        int money = input.nextInt();
        if (money>=1000){
            money = money-100;
        }else{
            money=money-50;
        }

        System.out.println("Price ="+ money);

    }
}

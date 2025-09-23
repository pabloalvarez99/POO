import java.io.File;
import java.util.Scanner;
import java.util.*;

public class creacion1 {
    public void main (String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(100);
        numeros.add(200);
        numeros.add(3233);
        numeros.add(1292);
        int sum = 0;
        for (int num : numeros) {
            sum += num;
        }
        System.out.println(sum);
    }

}

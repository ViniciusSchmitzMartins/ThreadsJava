import atividades.HelloMaster;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HelloMaster hm = new HelloMaster();

        int numThread = sc.nextInt();
        
        System.out.println("Digite o numero de threads: ");
        hm.letsGetsSomeHellos(numThread);
        
    
        sc.close();
    }
}

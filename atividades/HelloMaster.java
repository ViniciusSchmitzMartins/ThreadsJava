package atividades;

import modelo.HelloFromThread;

public class HelloMaster {
    
    public void letsGetsSomeHellos(int numThreads){
        int nCPUs = Runtime.getRuntime().availableProcessors();
        System.out.println("CPUs: " + nCPUs);

        for (int i = 0; i<numThreads; i++){
            Thread thiago1 = new Thread(new HelloFromThread(i));
            thiago1.start();
        }


        System.out.println("Thread(s) criadas!");
    }
}

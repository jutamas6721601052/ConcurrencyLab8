import java.util.ArrayList;

public class test {
    public static void main(String[] args) {
        final BankAccount bankAccount=new BankAccount();
        final int numThreads=2;
        final int tenthousand=10000;
        //final int expectedValue=numThreads*tenthousand;
        ArrayList<Thread> Bank1=new ArrayList<>();
        ArrayList<Thread> Bank2=new ArrayList<>();
        for(int i=0;i<numThreads;i++){
            Thread t1=new Thread(new Runnable() {
                public void run(){
                    for(int j=0;j<tenthousand;j++){

                        bankAccount.deposit(1);
                    }
                }
            });  
            Bank1.add(t1);
            t1.start();
        }
        for(int i=0;i<numThreads;i++){
        Thread t2=new Thread(new Runnable() {
                public void run(){
                    for(int j=0;j<tenthousand;j++){

                        bankAccount.withdraw(1);
                    }
                }
            });
            Bank2.add(t2);
            t2.start();
        }
        for(Thread t: Bank1){
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        for(Thread t: Bank2){
            try {
                t.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        //System.out.println("Expected value "+expectedValue);
        System.out.println("Actual value "+bankAccount.getBalance());
        //System.out.println("Difference "+(expectedValue-bankAccount.getBalance()));
    }
}

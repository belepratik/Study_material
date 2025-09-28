

    class myFun{
        private int num=1;
        private final int max = 10;
        public synchronized void printnum(int Id){
            while(num<=max){
                if((num-1)%3 == Id){
                System.out.println("Thread-"+(Id+1)+" : "+num);
                num++;
                notifyAll();
                }
                else{
                    try{
                        wait();
                    }
                    catch(Exception e){
                        System.out.println(e);
                    }
                }
            }
        }

    }

    public class multi {

    public static void main(String[] args) {
        myFun myfun = new myFun();
        Runnable task1 = () -> myfun.printnum(0);
        Runnable task2 = () -> myfun.printnum(1);
        Runnable task3 = () -> myfun.printnum(2);

        new Thread(task1).start();
        new Thread(task2).start();
        new Thread(task3).start();
    }
}

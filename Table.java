class Table extends Thread {
    int n;
    Table(int n) { this.n = n; }
    public void run() {
        for(int i = 1; i <= 5; i++)
            System.out.println(n + " x " + i + " = " + (n*i));
    }
}
class MultiThread {
    public static void main(String args[]) {
        Table t1 = new Table(2);
        Table t2 = new Table(3);
        Table t3 = new Table(4);
        t1.setPriority(1);
        t2.setPriority(5);
        t3.setPriority(10);
        t1.start(); t2.start(); t3.start();
    }
}

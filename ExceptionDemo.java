class ExceptionDemo {
    public static void main(String args[]) {
        try {
            int a = 10/0;
        } catch(ArithmeticException e) {
            System.out.println("Arithmetic Exception");
        }
        try {
            int a[] = new int[3];
            a[5] = 10;
        } catch(ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Exception");
        }
    }
}

class PayOutOfBoundException extends Exception {
    PayOutOfBoundException(String msg) {
        super(msg);
    }
}
class TestException {
    public static void main(String args[]) {
        try {
            int pay = 12000;
            if(pay > 10000)
                throw new PayOutOfBoundException("Pay Out of Bound");
        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }
}


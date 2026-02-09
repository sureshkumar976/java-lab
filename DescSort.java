class DescSort {
    public static void main(String args[]) {
        int a[] = {4, 2, 9, 1};
        for(int i = 0; i < a.length; i++) {
            for(int j = i + 1; j < a.length; j++) {
                if(a[i] < a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
        for(int i : a)
            System.out.print(i + " ");
    }
}

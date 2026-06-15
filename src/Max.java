public class Max {
    public static void main(String[] args) {
        int a[] = {2, 1, 4, 6, 7};
        int max = a[0];
        for (int i = 0; i <= 4; i++) {
            if (a[i] > max) {
                max = a[i];
            }

            }
            System.out.println(max);
        }
    }



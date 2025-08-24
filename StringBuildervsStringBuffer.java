import java.util.*;

public class StringBuildervsStringBuffer {
    public static long[] testStringConcat(int iterations) {
        long start = System.currentTimeMillis();
        String s = "";
        for (int i = 0; i < iterations; i++) {
            s += "a";
        }
        long end = System.currentTimeMillis();
        return new long[]{end - start, s.length()};
    }

    public static long[] testStringBuilder(int iterations) {
        long start = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            sb.append("a");
        }
        long end = System.currentTimeMillis();
        return new long[]{end - start, sb.length()};
    }

    public static long[] testStringBuffer(int iterations) {
        long start = System.currentTimeMillis();
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < iterations; i++) {
            sb.append("a");
        }
        long end = System.currentTimeMillis();
        return new long[]{end - start, sb.length()};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of iterations: ");
        int n = sc.nextInt();

        long[] r1 = testStringConcat(n);
        long[] r2 = testStringBuilder(n);
        long[] r3 = testStringBuffer(n);

        System.out.println("\nPerformance Comparison");
        System.out.println("---------------------------------------------");
        System.out.println("Method         | Time (ms)             | Final Length");
        System.out.println("---------------------------------------------");
        System.out.println("String (+)       | " + r1[0] + "         | " + r1[1]);
        System.out.println("StringBuilder    | " + r2[0] + "         | " + r2[1]);
        System.out.println("StringBuffer     | " + r3[0] + "         | " + r3[1]);
        System.out.println("---------------------------------------------");
    }
}


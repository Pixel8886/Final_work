public class Main {
    public static void main(String[] args) {
        System.out.println("========== ЗАДАЧА 1: Max Area of Island ==========");
        Solution1 s1 = new Solution1();
        s1.run();

        System.out.println("\n========== ЗАДАЧА 2: Rotting Oranges ==========");
        Solution2 s2 = new Solution2();
        s2.run();

        System.out.println("\n========== ЗАДАЧА 3: Climbing Stairs ==========");
        Solution3 s3 = new Solution3();
        s3.run();

        System.out.println("\n========== ЗАДАЧА 4: Palindromic Substrings ==========");
        Solution4 s4 = new Solution4();
        s4.run();

        System.out.println("\n========== ЗАДАЧА 5: Burst Balloons ==========");
        Solution5 s5 = new Solution5();
        s5.run();
    }
}
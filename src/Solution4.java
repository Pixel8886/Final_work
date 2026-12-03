import java.util.Random;

class Solution4 {
    public void run() {
        Random rnd = new Random();
        int len = 1 + rnd.nextInt(10);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++)
            sb.append((char) ('a' + rnd.nextInt(3)));
        String s = sb.toString();

        System.out.println("s = \"" + s + "\"");
        System.out.println("Ответ (палиндромных подстрок): " + countSubstrings(s));
    }

    public int countSubstrings(String s) {
        if (s == null || s.length() == 0) return 0;
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            count += expand(s, i, i);
            count += expand(s, i, i + 1);
        }
        return count;
    }

    private int expand(String s, int l, int r) {
        int cnt = 0;
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            cnt++; l--; r++;
        }
        return cnt;
    }
}
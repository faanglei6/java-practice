public class CountPractice {
    public static void main(String[] args) {
        char[] arr = {'c', 'a', 'c', 'b'};
        int[] counts = countLetters(arr);

        printCount(counts);

    }

    public static int[] countLetters(char[] arr) {
        int[] counts = new int[26];   // ①
        for (int i = 0; i < arr.length; i++) {
            counts[arr[i] - 'a']++;
        }
        return counts;
    }

    public static void printCount(int[] counts) {
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > 0) {
                System.out.println((char) ('a' + i) + ": " + counts[i]);
            }

        }
    }
}




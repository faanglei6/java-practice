public class ex {
    public static void main(String[] args) {
        char[] arr = generateLetters(100);   // ①
        printLetters(arr);                    // ②
        int[] counts = countLetter(arr);      // ③
        printCount(counts);                   // ④
    }

    public static void printLetters(char[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static char[] generateLetters(int n) {
        char[] arr1 = new char[n];
        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = (char) ('a' + Math.random() * 26);
        }
        return arr1;
    }

    public static int[] countLetter(char[] arr) {
        int[] count = new int[26];
        for (int i = 0; i < arr.length; i++) {
            count[arr[i] - 'a']++;
        }
        return count;
    }

    public static void printCount(int[] counts) {
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] > 0) {
                System.out.println((char) ('a' + i) + ": " + counts[i]);
            }
        }
    }
}

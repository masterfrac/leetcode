class Solution {
    public String frequencySort(String s) {
        int n = s.length();
        StringBuilder ans = new StringBuilder();
        boolean[] visited = new boolean[n];
        int[] freq = new int[n];
        char[] chArr = new char[n];
        int size = 0;
        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;
            int count = 1;
            char ch = s.charAt(i);
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(j) == ch) {
                    count++;
                    visited[j] = true;
                }
            }
            freq[size] = count;
            chArr[size] = ch;
            size++;
        }
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (freq[j] > freq[i]) {
                    int temp = freq[i];
                    freq[i] = freq[j];
                    freq[j] = temp;
                    char tempChar = chArr[i];
                    chArr[i] = chArr[j];
                    chArr[j] = tempChar;
                }
            }
        }
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < freq[i]; j++) {
                ans.append(chArr[i]);
            }
        }
        return ans.toString();
    }
}
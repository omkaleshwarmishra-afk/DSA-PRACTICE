package Queue;



import java.util.*;

class FirstNonRepeatingCharacterStream {

    int[] freq = new int[26];
    Queue<Character> q = new LinkedList<>();

    public void addChar(char ch) {
        freq[ch - 'a']++;
        q.offer(ch);

        while (!q.isEmpty() && freq[q.peek() - 'a'] > 1) {
            q.poll();
        }
    }

    public char getFirstNonRepeating() {
        return q.isEmpty() ? '_' : q.peek();
    }
}


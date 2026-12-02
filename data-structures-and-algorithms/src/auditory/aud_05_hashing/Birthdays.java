package auditory.aud_05_hashing;

import implementations.Hash.CBHT;
import implementations.Hash.MapEntry;

import java.util.Scanner;

public class Birthdays {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        CBHT<Integer, Integer> hashTable = new CBHT<>(2 * n - 1);

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] parts = line.split("\\.");
            Integer month = Integer.parseInt(parts[1]);     //KEY

            MapEntry<Integer, Integer> entry = hashTable.search(month) != null ? hashTable.search(month).getElement() : null;

            if (entry != null) {
                entry.value += 1;
            } else {
                hashTable.insert(month, 1);
            }

        }

        int m = sc.nextInt();
        sc.nextLine();

        if (hashTable.search(m) != null) {
            System.out.println(hashTable.search(m).getElement().value);
        } else {
            System.out.println(0);
        }
    }
}

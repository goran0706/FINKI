package auditory.aud_05_hashing;

import implementations.Hash.OBHT;

import java.util.Scanner;

public class BloodGroups {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();

        OBHT<String, Integer> hashTable = new OBHT<>(2 * n);

        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            String bloodGroup = parts[1];
            bloodGroup = bloodGroup.replaceAll("[1-5]", "");

            int bucketNum = hashTable.search(bloodGroup);

            if (bucketNum == -1) {
                hashTable.insert(bloodGroup, 1);
            } else {
                int counter = hashTable.getBucket(bucketNum).value;
                counter++;
                hashTable.insert(bloodGroup, counter);
            }
        }

        System.out.println(hashTable);
    }
}

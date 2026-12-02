package auditory.aud_05_hashing;

import implementations.Hash.CBHT;

import java.util.Scanner;

public class Teaching {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        CBHT<String, Offer> hashTable = new CBHT<>(2 * n - 1);

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] parts = line.split(" ");
            String date = parts[0]; //KEY
            String time = parts[1];
            String place = parts[2];
            Integer fee = Integer.parseInt(parts[3]);

            Offer newOffer = new Offer(time, place, fee);
            Offer oldOffer = hashTable.search(date) != null ? hashTable.search(date).getElement().value : null;

            if (oldOffer == null) {
                hashTable.insert(date, newOffer);
            } else {
                if (oldOffer.fee < newOffer.fee) {
                    hashTable.insert(date, newOffer);
                }
            }
        }

        String date = sc.nextLine();

        if (hashTable.search(date) != null) {
            System.out.println(hashTable.search(date).getElement().value);
        } else {
            System.out.println("NO OFFER");
        }
    }

    static class Offer {
        String time;
        String place;
        Integer fee;

        public Offer(String time, String place, Integer fee) {
            this.time = time;
            this.place = place;
            this.fee = fee;
        }

        @Override
        public String toString() {
            return time + " " + place + " " + fee;
        }
    }
}
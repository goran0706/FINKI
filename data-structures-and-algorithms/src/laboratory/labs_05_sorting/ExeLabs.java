package laboratory.labs_05_sorting;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/*
Студентите од ФИНКИ одат на рафтинг на Треска. Има n студенти и за секој студент е позната неговата тежина во килограми.
Во секој чамец може да се качат најмногу двајца студенти, а нивната вкупна тежина не смее да биде поголема од W килограми.
Се гарантира дека секој студент сам може да се качи во чамец.

Да се напише програма што ќе го пресмета најмалиот број чамци потребни за сите студенти да се спуштат по реката.

Влез:

    Во првиот ред се дадени два цели броја n и W (1 ≤ n ≤ 10 000, 1 ≤ W ≤ 1 000) — бројот на студенти и најголемата дозволена тежина во еден чамец.
    Во вториот ред се дадени n цели броеви — тежините на студентите. Секоја тежина е најмалку 1 и најмногу W.

Излез:

Во единствениот ред од излезот да се испечати најмалиот број чамци.

Пример:

Влез:
7 100
90 50 20 60 40 85 30

Излез:
5

На пример: (90), (85), (60, 20), (50, 30) и (40).
----------
FCSE students are going rafting on the Treska river. There are n students, and the weight of each student in kilograms is known.
Each boat can take at most two students, and their total weight must not be greater than W kilograms.
It is guaranteed that every student can ride in a boat alone.

Write a program that computes the smallest number of boats needed for all students to go down the river.

Input:

    The first line contains two integers n and W (1 ≤ n ≤ 10 000, 1 ≤ W ≤ 1 000) — the number of students and the largest allowed weight in one boat.
    The second line contains n integers — the weights of the students. Each weight is at least 1 and at most W.

Output:

Print the smallest number of boats on a single line.

Example:

Input:
7 100
90 50 20 60 40 85 30

Output:
5

For example: (90), (85), (60, 20), (50, 30) and (40).

For example:
Input 	Result

7 100
90 50 20 60 40 85 30

5
*/

public class ExeLabs {

    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int w = scanner.nextInt();

        List<Integer> weights = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            weights.add(scanner.nextInt());
        }

        weights.sort(Comparator.reverseOrder());

        int left = 0;
        int right = weights.size() - 1;
        int boats = 0;

        while (left <= right) {
            if (weights.get(left) + weights.get(right) <= w) {
                left++;
                right--;
            } else {
                left++;
            }
            boats++;
        }

        System.out.println(boats);
    }
}

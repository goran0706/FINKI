package laboratory.labs_05_sorting;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/*
По првиот колоквиум по АПС, n студенти се рангирани од 1 до n (студентот со ранг 1 има најмногу поени, нема двајца студенти со ист ранг).
По вториот колоквиум е направена нова ранг-листа.
Асистентот ги запишал студентите по редоследот од новата ранг-листа и за секој студент го запишал неговиот ранг од првиот колоквиум.
Така добил низа од n различни цели броеви од 1 до n.

Велиме дека двајца студенти ги замениле местата ако студентот што е повисоко на новата ранг-листа имал полош (поголем) ранг на првиот колоквиум.
Со други зборови, се бара бројот на парови (i, j) со i < j за кои a[i] > a[j].

Да се напише програма што ќе го пресмета бројот на парови студенти што ги замениле местата.
Студентите може да бидат до 70 000, па програмата треба да работи во најлош случај во време O(n log n).

Влез:
Во првиот ред е даден бројот n (1 ≤ n ≤ 70 000) — бројот на студенти.
Во вториот ред се дадени n различни цели броеви од 1 до n — ранговите од првиот колоквиум, по редоследот на новата ранг-листа.

Излез:
Во единствениот ред од излезот да се испечати бројот на парови студенти што ги замениле местата.
Внимавајте: резултатот може да биде поголем од најголемата вредност на int.

Пример:

Влез:
5
3 1 5 2 4

Излез:
4

Паровите се (3, 1), (3, 2), (5, 2) и (5, 4).

After the first APS midterm, n students are ranked from 1 to n (the student with rank 1 has the most points; no two students share a rank).
After the second midterm a new ranking list is made.
The teaching assistant wrote the students down in the order of the new ranking list and, for each student, wrote their rank from the first midterm.
This gives a sequence of n distinct integers from 1 to n.

Two students have swapped places if the student who is higher on the new ranking list had a worse (larger) rank on the first midterm.
In other words, count the pairs (i, j) with i < j such that a[i] > a[j].

Write a program that computes the number of pairs of students who swapped places.
There can be up to 70 000 students, so the program must run in O(n log n) time in the worst case.

Input:
The first line contains the number n (1 ≤ n ≤ 70 000) — the number of students.
The second line contains n distinct integers from 1 to n — the first-midterm ranks, in the order of the new ranking list.

Output:
Print the number of pairs of students who swapped places on a single line. Note: the result can be larger than the maximum value of int.

Example:

Input:
5
3 1 5 2 4

Output:
4

The pairs are (3, 1), (3, 2), (5, 2) and (5, 4).

For example:
Input 	Result

5
3 1 5 2 4

4
*/

// [3, 1, 5, 2, 4]
// Merge Sort divides it into:
//
// Left:  [3, 1]
// Right: [5, 2, 4]
//
// After recursively sorting both halves:
// Left:  [1, 3]
// Right: [2, 4, 5]
//
// After merging:
// 3 > 2 → inversion.
// 1 > 2 → no.
// 1 > 4 → no.
// 1 > 5 → no.

public class ExeHome {
    /**
     * Counts the pairs of students whose relative order changed between
     * the two ranking lists.
     *
     * @param ranks ranks[i] is the first-midterm rank of the student at
     *              position i on the second-midterm ranking list
     * @return the number of pairs (i, j), i &lt; j, with ranks[i] &gt; ranks[j]
     */
    public static long countSwappedPairs(int[] ranks) {
        int[] temp = new int[ranks.length];
        return mergeSort(ranks, temp, 0, ranks.length - 1);
    }

    private static long mergeSort(int[] arr, int[] temp, int left, int right) {
        if (left >= right) {
            return 0;
        }

        int mid = (left + right) / 2;

        long inversions = 0;

        inversions += mergeSort(arr, temp, left, mid);
        inversions += mergeSort(arr, temp, mid + 1, right);
        inversions += merge(arr, temp, left, mid, right);

        return inversions;
    }

    private static long merge(int[] arr, int[] temp, int left, int mid, int right) {
        int n = right - left + 1;

        System.arraycopy(arr, left, temp, left, n);

        int i = left;
        int j = mid + 1;
        int k = left;

        long inversions = 0;

        while (i <= mid && j <= right) {
            if (temp[i] <= temp[j]) {
                arr[k] = temp[i];
                i++;
            } else {
                arr[k] = temp[j];
                j++;

                inversions += mid - i + 1;
            }

            k++;
        }

        while (i <= mid) {
            arr[k] = temp[i];
            i++;
            k++;
        }

        while (j <= right) {
            arr[k] = temp[j];
            j++;
            k++;
        }

        return inversions;
    }

    static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        int[] ranks = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            ranks[i] = Integer.parseInt(st.nextToken());
        }

        System.out.println(countSwappedPairs(ranks));
    }
}
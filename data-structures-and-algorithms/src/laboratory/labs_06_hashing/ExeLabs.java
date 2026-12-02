package laboratory.labs_06_hashing;

import implementations.Hash.CBHT;
import implementations.Hash.MapEntry;
import implementations.SLL.SLLNode;

import java.util.Scanner;

/*
    Дадени се N GPGPU кластери, секој со единствено име и најмалку четири
    GPUs од моделот NVIDIA 5080. Секој GPU има вкупен VRAM капацитет од 16 GB.
    За секој кластер е дадена низа од цели броеви што ја претставуваат тековно
    зафатената VRAM меморија на неговите GPUs, во GB. Секоја вредност е во
    интервалот [0, 16].

    За секој кластер е даден позитивен цел број X, кој ја претставува меморијата
    во GB потребна за една задача. Задачата мора да се изврши на еден GPU.
    Ако барем еден GPU има најмалку X GB слободна VRAM меморија, состојбата
    на кластерот е AVAILABLE. Ако ниту еден GPU нема доволно слободна меморија,
    но вкупната слободна меморија на сите GPUs е најмалку X GB, состојбата е
    FRAGMENTED. Ако и вкупната слободна меморија е помала од X GB, состојбата
    е INSUFFICIENT.

    Потоа се зададени M барања, секое со име на кластер. За секое барање да се
    испечати состојбата на тој кластер во посебен ред, според редоследот на
    барањата. Секој кластер се задава еднаш, секое барање се однесува на постоен
    кластер и има барем едно барање. Барањата не ја менуваат состојбата на
    кластерите.

    Фрагментирана меморија: Слободната меморија на еден GPU е
    16 − зафатена меморија. Слободната меморија на различни GPUs не може
    да се спои за извршување на задачата. Затоа доволна вкупна меморија
    не значи дека задачата може да се изврши на еден GPU.

    Објаснување на тест случајот даден како пример: Во тест случајот даден
    како пример има три кластери. За cuda-0 зафатената меморија е
    8, 8, 8, 8 GB и X = 12. За gpgpu-1 вредностите се
    0, 16, 16, 16 GB и X = 12.

    Барања и излез во тест случајот даден како пример: Барањата се cuda-0
    и gpgpu-1. Во cuda-0 секој GPU има 16 − 8 = 8 GB слободна меморија,
    а вкупно има 32 GB. Задачата бара 12 GB. Вкупната меморија е доволна,
    но ниту еден GPU нема 12 GB слободна меморија, па одговорот е FRAGMENTED.
    Аналогно, за gpgpu-1 одговорот е AVAILABLE. Двата излезни реда се
    FRAGMENTED и AVAILABLE.

    Влез: Во првиот ред е даден бројот N на кластери. За секој кластер
    следуваат два реда. Првиот го содржи името на кластерот, по кое следуваат
    зафатените VRAM вредности на неговите GPUs, одделени со празни места.
    Вториот го содржи бројот X за тој кластер. Потоа е даден бројот M,
    по кој следуваат M редови со имињата на кластерите за кои се поставуваат
    барања. N и M се позитивни. Имињата на кластерите не содржат празни места.

    Излез: За секое барање да се испечати само соодветната ознака:
    AVAILABLE, FRAGMENTED, INSUFFICIENT. Секој одговор е во нов ред,
    без името на кластерот.
---------------------------------------------------------------------------------------
    You are given N GPGPU clusters, each with a unique name and at least four
    NVIDIA 5080 GPUs. Each GPU has a total VRAM capacity of 16 GB.
    Each cluster is described by a sequence of integers giving the currently
    occupied VRAM of its GPUs, in GB. Each value belongs to the interval [0, 16].

    Each cluster has a positive integer X, representing the memory in GB required
    for a task. The task must run on one GPU. If at least one GPU has at least
    X GB of free VRAM, the cluster’s status is AVAILABLE. If no individual GPU
    has enough free memory, but the combined free memory of all GPUs is at least
    X GB, the status is FRAGMENTED. If even the combined free memory is less
    than X GB, the status is INSUFFICIENT.

    Then M queries are given, each containing a cluster name. For each query,
    print that cluster’s status on a separate line, in query priorityQueOrder.
    Each cluster is defined once, every queried cluster exists, and there is at
    least one query. Queries do not change the cluster states.

    Fragmented memory: A GPU’s free memory is 16 − occupied memory. Free memory
    on different GPUs cannot be combined to run the task. Enough total free
    memory therefore does not guarantee that the task fits on one GPU.

    Example test case explained: The example test case contains three clusters.
    For cuda-0, occupied memory is 8, 8, 8, 8 GB and X = 12.
    For gpgpu-1, the values are 0, 16, 16, 16 GB and X = 12.

    Queries and output in the example test case: The queries are cuda-0 and
    gpgpu-1. In cuda-0, each GPU has 16 − 8 = 8 GB free, for a total of 32 GB.
    The task requires 12 GB. There is enough free memory in total, but no
    individual GPU has 12 GB free, so the answer is FRAGMENTED. The query for
    gpgpu-1 is answered analogously with AVAILABLE. The two output lines are
    FRAGMENTED and AVAILABLE.

    Input: The first line contains the number of clusters, N. Two lines follow
    for each cluster. The first contains the cluster name followed by its GPUs’
    occupied VRAM values, separated by spaces. The second contains that
    cluster’s value of X. Next comes M, followed by M lines containing the
    queried cluster names. N and M are positive. Cluster names do not contain
    spaces.

    Output: For each query, print only the appropriate status:
    AVAILABLE, FRAGMENTED, INSUFFICIENT. Print each answer on a separate line,
    without the cluster name.

    For example:
    Input  Result

    3
    cuda-0 8 8 8 8
    12
    gpgpu-1 0 16 16 16
    12
    cuda-1 16 16 0 0
    12
    2
    cuda-0
    gpgpu-1

    FRAGMENTED
    AVAILABLE
*/

public class ExeLabs {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = Integer.parseInt(scanner.nextLine().trim());

        CBHT<String, String> clusters = new CBHT<>(n);

        for (int i = 0; i < n; i++) {
            String[] data = scanner.nextLine().trim().split(" ");
            String cluster = data[0];

            int maxFree = 0;
            int totalFree = 0;

            for (int j = 1; j < data.length; j++) {
                int free = 16 - Integer.parseInt(data[j]);

                maxFree = Math.max(maxFree, free);
                totalFree += free;
            }

            int x = Integer.parseInt(scanner.nextLine().trim());

            String status;

            if (maxFree >= x) {
                status = "AVAILABLE";
            } else if (totalFree >= x) {
                status = "FRAGMENTED";
            } else {
                status = "INSUFFICIENT";
            }

            clusters.insert(cluster, status);
        }


        int m = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 0; i < m; i++) {
            String cluster = scanner.nextLine().trim();
            SLLNode<MapEntry<String, String>> node = clusters.search(cluster);
            System.out.println(node.getElement().value);
        }

        scanner.close();
    }
}
package laboratory.labs_06_hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/*
Дадени се повеќе GPGPU кластери, секој со одреден број графички процесори (GPUs).
Секој кластер има единствено име, а секој GPU има идентификатор што е единствен во рамките на неговиот кластер.
За секој GPU се добиваат мерења на тековно зафатената VRAM меморија.
Потоа е даден каталог со вкупниот VRAM капацитет на секој GPU во секој кластер.
Сите количини на меморија се цели броеви изразени во GB.

Потребно е да се зачува последното мерење за секој GPU и да се одговорат M барања од системскиот администратор.
Ако барањето содржи само име на кластер, да се испечати вкупната слободна VRAM меморија на сите GPUs во тој кластер, во обликот cluster totalFreeVram.
Ако барањето содржи име на кластер и идентификатор на GPU, да се испечати слободната VRAM меморија само за тој GPU, во обликот cluster gpu freeVram.
Секој одговор се печати во нов ред, според редоследот на барањата.

Сите кластери и GPUs наведени во мерењата и барањата постојат во каталогот.
За секој GPU од каталогот има барем едно мерење, а неговата зафатена меморија е во интервалот [0, вкупен капацитет].
Во каталогот секој GPU во одреден кластер се појавува точно еднаш.

Последно мерење: Мерењата пристигнуваат по ред и можат да се однесуваат на ист GPU во ист кластер повеќе пати.
Новото мерење ја заменува претходната вредност за тој GPU во тој кластер.
Зафатената меморија не се собира низ мерењата.
Каталогот и барањата се задаваат по сите мерења.

Слободна меморија: Слободната VRAM меморија на еден GPU е разликата меѓу неговиот капацитет од каталогот и зафатената меморија од последното мерење.
Вкупната слободна меморија на кластер е збирот на слободната меморија на сите негови GPUs.

Влез: Во првиот ред е даден бројот N на мерења. Во следните N редови е дадено по едно мерење од обликот cluster gpu occupiedVram.
Потоа е даден бројот K на записи во каталогот, по кој следуваат K редови од обликот cluster gpu capacity.
На крај е даден бројот M на барања, по кој следуваат M редови, секој со cluster или cluster gpu.
Броевите N, K и M се позитивни. Имињата на кластерите и идентификаторите на GPUs не содржат празни места.

Излез:
За секое барање да се испечати по еден ред. За барање за цел кластер, редот е од обликот cluster totalFreeVram.
За барање за конкретен GPU, редот е од обликот cluster gpu freeVram.
--------
You are given several GPGPU clusters, each containing a number of graphics processing units (GPUs).
Each cluster has a unique hostname, and each GPU has an identifier that is unique within its cluster.
Readings report the currently occupied VRAM of individual GPUs.
A catalog then provides the total VRAM capacity of every GPU in every cluster.
All memory amounts are integers expressed in GB.

Store the latest reading for each GPU and answer M queries from the system administrator.
If a query contains only a cluster hostname, print the total free VRAM across all GPUs in that cluster, in the format cluster totalFreeVram.
If a query contains a cluster hostname and a GPU identifier, print the free VRAM of that GPU only, in the format cluster gpu freeVram.
Print each answer on a separate line, in query priorityQueOrder.

Every cluster and GPU mentioned in the readings and queries exists in the catalog.
Every GPU in the catalog has at least one reading, and its occupied memory is in the interval [0, total capacity].
Each GPU within a particular cluster appears exactly once in the catalog.

Latest reading: Readings arrive in priorityQueOrder and may refer to the same GPU in the same cluster multiple times.
A new reading replaces the previous value for that GPU in that cluster; occupied memory is not added across readings.
The catalog and queries are given after all readings.

Free memory: A GPU’s free VRAM is its catalog capacity minus its occupied memory from the latest reading.
A cluster’s total free memory is the sum of the free memory of all its GPUs.

Input: The first line contains the number of readings, N.
Each of the next N lines contains a reading in the format cluster gpu occupiedVram.
Next comes the number of catalog entries, K, followed by K lines in the format cluster gpu capacity.
Finally, the number of queries, M, is given, followed by M lines, each containing cluster or cluster gpu. N, K, and M are positive.
Cluster hostnames and GPU identifiers do not contain spaces.

Output: Print one line for each query.
For a whole-cluster query, use cluster totalFreeVram.
For a specific-GPU query, use cluster gpu freeVram.

For example:
Input 	Result

2
gpgpu01 nvidia-a100-1 10
gpgpu02 nvidia-a100-1 30
2
gpgpu02 nvidia-a100-1 80
gpgpu01 nvidia-a100-1 40
4
gpgpu01 nvidia-a100-1
gpgpu02 nvidia-a100-1
gpgpu01
gpgpu02


gpgpu01 nvidia-a100-1 30
gpgpu02 nvidia-a100-1 50
gpgpu01 30
gpgpu02 50
*/

public class ExeHome {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, GPU> gpus = new HashMap<>();

        int N = scanner.nextInt();

        for (int i = 0; i < N; i++) {
            String cluster = scanner.next();
            String id = scanner.next();
            int occupied = scanner.nextInt();

            String key = getKey(cluster, id);
            gpus.put(key, new GPU(cluster, id, occupied));
        }


        int K = scanner.nextInt();

        for (int i = 0; i < K; i++) {
            String cluster = scanner.next();
            String id = scanner.next();
            int capacity = scanner.nextInt();

            String key = getKey(cluster, id);
            gpus.get(key).capacity = capacity;
        }


        int M = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < M; i++) {
            String[] query = scanner.nextLine().split(" ");
            String cluster = query[0];

            if (query.length == 2) {
                String id = query[1];
                GPU gpu = gpus.get(getKey(cluster, id));
                System.out.println(cluster + " " + id + " " + gpu.freeVram());
            } else {
                int totalFreeVram = 0;

                for (GPU gpu : gpus.values()) {
                    if (gpu.cluster.equals(cluster)) {
                        totalFreeVram += gpu.freeVram();
                    }
                }

                System.out.println(cluster + " " + totalFreeVram);
            }
        }

        scanner.close();
    }

    static String getKey(String cluster, String id) {
        return cluster + "|" + id;
    }

    static class GPU {
        String cluster;
        String id;
        int occupied;
        int capacity;

        GPU(String cluster, String id, int occupied) {
            this.cluster = cluster;
            this.id = id;
            this.occupied = occupied;
        }

        int freeVram() {
            return capacity - occupied;
        }
    }
}

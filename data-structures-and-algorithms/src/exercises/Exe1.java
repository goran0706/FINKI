package exercises;

/*
PriorityQueue – кратко потсетување

Приоритетна редица е редица во која не излегува тој што дошол прв, туку тој со најголем приоритет.
Во Java е класата java.util.PriorityQueue. Внатре е хип (heap), па додавање и вадење се O(log N), а гледање на врвот O(1).

Основни операции
PriorityQueue<Integer> pq = new PriorityQueue<>(); – min-heap: секогаш излегува најмалиот.
new PriorityQueue<>(Collections.reverseOrder()) – max-heap: излегува најголемиот.
        pq.add(x) / pq.offer(x) – додава, O(log N).
        pq.poll() – го вади и враќа најприоритетниот (null ако е празна), O(log N).
        pq.peek() – го враќа најприоритетниот без да го вади, O(1).
        pq.size(), pq.isEmpty().
Свои објекти (Comparator)
class Patient {
    String name; int prio; int order;
}

PriorityQueue<Patient> pq =
        new PriorityQueue<>((a, b) -> {
            // помал број = поитно
            if (a.prio != b.prio)
                return a.prio - b.prio;
            // ист приоритет: кој дошол прв
            return a.order - b.order;
        });
pq.add(new Patient(...));
Patient p = pq.poll();

// ВНИМАВАЈ: печатење со for-each
// или toString() НЕ е во подреден
// редослед! Подредено се добива
// само со poll() еден по еден.

Кога да се користи: кога секогаш ти треба „најмалиот/најголемиот досега“ – K најголеми, спојување на подредени листи,
greedy со најевтин избор (јажиња, задачи), Dijkstra.
*/

public class Exe1 {
}

package exams;

/*
Испит јуни 2025 · втор термин · влезна · Queue
Printer

Во една компанија постои споделен принтер на кој се пуштаат документи за принтање од повеќе канцеларии.
Ваша задача е да имплементирате решение кое ќе овозможи додавање на нов документ за принтање во принтерот,
извршување на печатење на одреден број на страници, како и приказ на состојбата на документите.

Влез
Прво е даден број N, бројот на команди кои стигнуваат до принтерот. Потоа во секој ред има една од три команди:

ADD document broj_strani – додава документ за печатење, со одреден број на страници.
PRINT broj_strani – команда до принтерот да испечати одреден број на страници.
STATUS – приказ на статусот на секоја страница: дали чека за печатење или е веќе испечатена.
Излез
Секоја наредба STATUS го печати статусот на документите, како во примерот.

Пример
10
ADD Dogovor 3
STATUS
ADD Spisok 2
STATUS
PRINT 2
STATUS
PRINT 2
STATUS
PRINT 1
STATUS


Current status:
Dogovor waiting
Dogovor waiting
Dogovor waiting

Current status:
Dogovor waiting
Dogovor waiting
Dogovor waiting
Spisok waiting
Spisok waiting

Current status:
Dogovor printed
Dogovor printed
Dogovor waiting
Spisok waiting
Spisok waiting

Current status:
Dogovor printed
Dogovor printed
Dogovor printed
Spisok printed
Spisok waiting

Current status:
Dogovor printed
Dogovor printed
Dogovor printed
Spisok printed
Spisok printed
*/

public class Exe22 {
}

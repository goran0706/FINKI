package exams;

/*
Испит јуни 2026 · прва група · влезна · Queue
TicketOffice

Има ticket office со 2 редици: VIP и Regular.
Оние кои чекаат во VIP редицата секогаш се услужуваат пред оние во Regular, во редоследот по кој се дојдени.
Во првиот ред се внесува број N кој означува колку вкупно команди се внесуваат.

Команди
arrive <id> REG – доаѓа човек со ID <id> во Regular редицата.
arrive <id> VIP – доаѓа човек со ID <id> во VIP редицата.
status – покажува кои луѓе чекаат за услуга, по редослед како ќе бидат услужени, во формат Waiting: <id1> <id2> .... Ако нема никој, печати Waiting: empty.
serve – го услужува првиот кој е на ред и печати Serving: <id>. Ако нема никој, печати Serving: empty.

Пример
9
arrive 101 REG
arrive 102 VIP
arrive 103 REG
status
serve
arrive 104 VIP
status
serve
serve


Waiting: 102 101 103
Serving: 102
Waiting: 104 101 103
Serving: 104
Serving: 101
*/

public class Exe16 {
}

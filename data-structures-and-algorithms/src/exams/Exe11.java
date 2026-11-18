package exams;

/*
Има ticket office со 2 редици: VIP и Regular.
Оние кои чекаат во VIP редица секогаш се услужуваат пред оние во Regular, во редоследот по кој се дојдени.
Во првиот ред се внесува број N кој означува колку вкупно команди се внесуваат.

Команди:
arrive <id> REG: доаѓа човек со ID <id> во Regular queue
arrive <id> VIP: доаѓа човек со ID <id> во VIP queue
status: покажува колку луѓе чекаат за услуга по редослед како ќе бидат услужени во формат Waiting: <id1> <id2> ...,
ако нема никој во queue печати Waiting: empty
serve: го услужува првиот кој е на ред во редицата, принта во формат Serving: <id>, ако нема никој принта Serving: empty

Пример:

Input:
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

Output:
Waiting: 102 101 103
Serving: 102
Waiting: 104 101 103
Serving: 104
Serving: 101
*/

public class Exe11 {
}

package exams;

/*
Испит јануари 2026 · прв термин · влезна · Queue
CallCenter

Кол центар чува дневник од извршени повици и операторите кои ги извршиле повиците.
Има n записи и m оператори.
Записите се во формат:

call (број на телефон) – додавање на повик во редицата на чекање.
start (оператор) – операторот започнува со повик од редицата.
end (оператор) – операторот завршува со повикот.
status – да се испечати колку чекаат во редицата во моментот и колку оператори во моментот работат.

Влез
Во првиот ред се n (број на записи) и m (број на оператори). Во следните n редови е по еден запис.

Пример
12 2
call 123
call 223
call 345
start op1
call 456
start op2
status
call 67
end op 1
status
end op 2
status

Излез
status:
busy operators: 2
clients waiting: 2

status:
busy operators: 1
clients waiting: 3

status:
busy operators: 0
clients waiting: 3
*/

public class Exe14 {
}

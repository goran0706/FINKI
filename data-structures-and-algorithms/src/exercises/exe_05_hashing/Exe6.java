package exercises.exe_05_hashing;

/*
    Потребно е да се направи регистар за тековно исчезнати клучеви.
    Секој клуч има единствен идентификатор keyIDод обликот buildingCode:roomNumber:keyTag,
    каде што buildingCode е кодот на зградата, roomNumber е бројот на просторијата, а keyTag е тагот на клучот.

    Даден е позитивен цел број N, кој го означува бројот на настани.
    Настаните се зададени по хронолошки редослед и се од обликот LOST keyID person или FOUND keyID person.
    Вредноста person го означува лицето што го изгубило или го пронашло клучот.

    При настан LOST, клучот станува тековно исчезнат и се поврзува со лицето што го изгубило.
    Ако истиот клуч повторно е пријавен како изгубен, се памети последното лице што го изгубило.
    При настан FOUND, клучот се отстранува од регистарот, без разлика кое лице го пронашло.
    Ако клучот во тој момент не е во регистарот, настанот FOUNDсе игнорира.

    По обработката на сите настани е даден позитивен цел број Q, кој го означува бројот на барања за состојба на клуч.
    Секое барање содржи еден keyID.
    Ако клучот тековно недостасува, да се испечати MISSING person, каде што person е последното лице што го изгубило.
    Во спротивно, да се испечати NOT MISSING. Одговорите се печатат по редоследот на барањата, секој во нов ред.
    Секое барање треба да се обработува со просечна сложеност O(1).

    Идентификација на клуч:Во идентификаторот B:101:blue, кодот на зградата е B, бројот на просторијата е 101, а тагот на клучот е blue.
    Состојбата се однесува на целиот keyID, односно на конкретната комбинација од овие три делови.

    Влез на тест случајот даден како пример:

    8
    LOST B:101:blue Elena
    LOST A:12:silver Petar
    FOUND B:101:blue Marko
    FOUND A:12:silver Petar
    FOUND A:12:silver Ana
    LOST LAB:3:master Ana
    LOST B:101:blue Viktor
    FOUND LAB:3:master Simona
    4
    B:101:blue
    A:12:silver
    LAB:3:master
    A:99:red

    Излез на тест случајот даден како пример:

    MISSING Viktor
    NOT MISSING
    NOT MISSING
    NOT MISSING

    Објаснување на тест случајот даден како пример:Клучот B:101:blueнајпрво е изгубен од Elena, потоа е пронајден од Marko и повторно е изгубен од Viktor.
    Затоа одговорот за него е MISSING Viktor. Клучевите A:12:silverи LAB:3:masterсе пронајдени, а A:99:redне е пријавен како изгубен, па за нив одговорот е NOT MISSING.
    Вториот настан FOUNDза A:12:silverсе игнорира бидејќи клучот веќе не е во регистарот.

    Идеја за решавање:Користете хеш-табела во која се чуваат само тековно исчезнатите клучеви.
    Клуч во хеш-табелата е целиот keyID, а неговата вредност е името на лицето што последно го изгубило клучот.
    Така, по обработката на сите настани, табелата ја претставува тековната состојба и овозможува просечно константно време за пребарување.

    Чекори за решавање:

        Подгответе празна хеш-табела за регистарот на исчезнати клучеви.
        Прочитајте го бројот на настани Nи обработувајте ги настаните еден по еден, по зададениот редослед.
        За настан LOST, зачувајте го лицето personпод соодветниот keyID. Ако веќе има запис за тој клуч, заменете го претходното лице со новото.
        За настан FOUND, отстранете го записот за соодветниот keyID, ако постои.
        По сите настани, прочитајте го бројот на барања Q. За секој побаран keyID, проверете дали постои во хеш-табелата.
        Ако записот постои, испечатете MISSINGи зачуваното име на лицето. Ако не постои, испечатете NOT MISSING.

    Влез:
        Во првиот ред е даден бројот на настани N. Во следните N редови е даден по еден настан од обликот LOST keyID personили FOUND keyID person.
        Потоа е даден бројот на барања Q, по кој следуваат Q редови со по еден keyID. Броевите N и Q се позитивни.
        Вредностите buildingCode, keyTagи personсе низи од знаци без празни места. Бројот на просторијата roomNumberе цел број запишан како дел од keyID.

    Излез:
        За секое барање да се испечати MISSING personако клучот тековно недостасува, или NOT MISSINGво спротивно.
        Секој одговор се печати во посебен ред.
    ---------------------------------------------------------------------
    Create a registry of currently missing keys.
    Each key has a unique identifier keyID in the format buildingCode:roomNumber:keyTag,
    where buildingCode is the building code, roomNumber is the room number, and keyTag is the key's tag.

    You are given a positive integer N, representing the number of events.
    Events are provided in chronological order and have the form LOST keyID person or FOUND keyID person.
    The value person identifies the person who lost or found the key.

    A LOST event makes the key currently missing and associates it with the person who lost it.
    If the same key is reported lost again, remember the most recent person who lost it.
    A FOUND event removes the key from the registry, regardless of who found it.
    If the key is not in the registry at that moment, ignore the FOUND event.

    After all events have been processed, a positive integer Q gives the number of key-status queries.
    Each query contains one keyID.
    If the key is currently missing, print MISSING person, where person is the most recent person who lost it.
    Otherwise, print NOT MISSING. Print answers in query order, each on a separate line.
    Each query should be processed in O(1) time on average.

    Key identification: In the identifier B:101:blue, the building code is B, the room number is 101, and the key tag is blue.
    The status belongs to the complete keyID, identifying that particular combination of all three parts.

    Input of the example test case:

    8
    LOST B:101:blue Elena
    LOST A:12:silver Petar
    FOUND B:101:blue Marko
    FOUND A:12:silver Petar
    FOUND A:12:silver Ana
    LOST LAB:3:master Ana
    LOST B:101:blue Viktor
    FOUND LAB:3:master Simona
    4
    B:101:blue
    A:12:silver
    LAB:3:master
    A:99:red

    Output of the example test case:

    MISSING Viktor
    NOT MISSING
    NOT MISSING
    NOT MISSING

    Example test case explained: Key B:101:blue is first lost by Elena, then found by Marko, and then lost again by Viktor.
    Its answer is therefore MISSING Viktor.
    Keys A:12:silver and LAB:3:master have been found, while A:99:red has not been reported lost, so their answers are NOT MISSING.
    The second FOUND event for A:12:silver is ignored because that key is no longer in the registry.

    Solution idea: Use a hash table containing only currently missing keys.
    Each table key is the complete keyID, and its value is the name of the most recent person who lost that key.
    After processing all events, the table represents the current state and supports lookups in constant time on average.

    Steps to solve the exercise:

        Prepare an empty hash table for the missing-key registry.
        Read the number of events N and process the events one at a time, in the given order.
        For a LOST event, store person under the corresponding keyID. If an entry already exists, replace the previous person's name with the new one.
        For a FOUND event, remove the entry for the corresponding keyID, if it exists.
        After all events, read the number of queries Q. For each queried keyID, check whether it exists in the hash table.
        If the entry exists, print MISSING followed by the stored person's name. Otherwise, print NOT MISSING.

    Input:
        The first line contains the number of events N.
        Each of the next N lines contains an event in the form LOST keyID person or FOUND keyID person.
        Next comes the number of queries Q, followed by Q lines, each containing one keyID. N and Q are positive.
        The values buildingCode, keyTag, and person are strings without spaces.
        The room number roomNumber is an integer written as part of keyID.

    Output:
        For each query, print MISSING person if the key is currently missing, or NOT MISSING otherwise.
        Print each answer on a separate line.

    For example:
    Input 	Result

    8
    LOST B:101:blue Elena
    LOST A:12:silver Petar
    FOUND B:101:blue Marko
    FOUND A:12:silver Petar
    FOUND A:12:silver Ana
    LOST LAB:3:master Ana
    LOST B:101:blue Viktor
    FOUND LAB:3:master Simona
    4
    B:101:blue
    A:12:silver
    LAB:3:master
    A:99:red


    MISSING Viktor
    NOT MISSING
    NOT MISSING
    NOT MISSING
*/

public class Exe6 {
}

package exams;

/*
Испит јануари 2025 · втор термин · влезна · Stack
BeginEndChecker

Даден е документ од N редови со ознаки /begin{x} и /end{x}, каде x е section, subsection, subsubsection или text, и редови со обичен текст.
Со помош на стек провери дали документот е правилно структуриран: секој /begin има соодветен /end по точен редослед,
а нивоата не се прескокнуваат (section → subsection → subsubsection).

Влез
Во првиот ред е N, а во следните N редови е по еден ред од документот.

Излез
TRUE ако документот е правилен, FALSE ако не е.

Примери
18
/begin{section}
/begin{text}
more text
/end{text}
/begin{subsection}
/begin{text}
text text
text text
/end{text}
/begin{subsubsection}
/begin{text}
text text
/end{text}
/end{subsubsection}
/begin{text}
text text
/end{text}
/end{subsection}
/end{section}
→ TRUE

4
/begin{text}
text text
/end{text}
/end{section}
→ FALSE

7
/begin{section}
/begin{subsubsection}
/begin{text}
text text
/end{text}
/end{subsubsection}
/end{section}
→ FALSE
*/

public class Exe19 {
}

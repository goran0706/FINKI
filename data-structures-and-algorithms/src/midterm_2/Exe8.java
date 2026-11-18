package midterm_2;

/*
Potrebno e da se testira statusot na klucot (dali e missing, ili ne e missing).
Sekoj kluc se karakterizira so poseben keyID. keyID e objekt
sostaven od:
kod za zgrada
broj na soba
tag

primer B:101:blue (B - zgrada, 101 - soba, tag - blue)

sekoj kluc moze da bide prijaven kako zaguben ili pronajden. Pokraj keyID se
zapisuva i imeto na sopstvenikot koj posledno go prijavil klucot.
Primer:
LOST <keyID, Person>
FOUND <keyID, Person>
Dokolku ima obid za
prijavuvanje na klucot kako pronajden, no prethodno klucot NE bil prijaven kako izguben
togas obidot se ignorira

vlez n, vo narednite n redovi prijavuvanje na klucevite, q, vo narednite q redovi
testiranje na statusot na klucevite (Missing + ime na koj go prijavil ili Not missing)

test case:
input:
6
LOST B:101:blue Elena
LOST A:12:silver Peter
FOUND B:101:blue Marko
FOUND A:12:silver Ana
LOST B:101:blue Viktor
FOUND LAB:3:master Simona
4
B:101:blue
A:12:silver
LAB:3:master
A:99:red

output:
Missing Viktor
Not missing
Not missing
Not missing
*/

public class Exe8 {
}

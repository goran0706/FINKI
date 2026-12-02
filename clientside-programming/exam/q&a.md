# Интернет програмирање – Прашања и одговори

### 1. Која е вредноста на `x`?

**What is the value of `x`?**

```javascript
var f = function (a, b) {
    return a + b;
};

var x = f("Hello World");
```

Select one:

a. `"HelloWorld"`  
b. `"Hello"`  
c. `undefined`  
d. `"Hello World"`

**Точен одговор: Ниту една од понудените опции.**

**Correct answer:** `"Hello Worldundefined"`

Објаснување: Вториот аргумент `b` не е проследен, па неговата вредност е `undefined`. При конкатенација со стринг,
резултатот е `"Hello Worldundefined"`.

---

### 2. Што работи следната функција?

**What does this function do?**

```javascript
function whatDoesItDo(val) {
    return val ? 1 : 2;
}
```

Select one:

**a. Враќа 1 ако val е точно и 2 во спротивно. // Return 1 if val is truthy, otherwise return 2.**  
b. Враќа вредност 2 // Returns value 2  
c. Враќа 1 // Returns 1  
d. Враќа val // Returns val

**Точен одговор: a.**

Објаснување: Тернарниот оператор враќа `1` ако `val` е truthy, а `2` ако е falsy.

---

### 3. Што ќе биде прикажано на компјутерската конзола?

**What does the following code print to the console?**

```javascript
love_story = function (x, y) {
    console.log(arguments);
};

love_story("princess", "frog");
```

Select one:

a. `["princess"]`  
**b. `["princess", "frog"]`**  
c. `2`  
d. `undefined`

**Точен одговор: b.**

Објаснување: `arguments` е array-like објект кој ги содржи сите аргументи проследени при повикување на функцијата.

---

### 4. Која линија од кодот ќе предизвика грешка?

**Which line in this code will cause an error?**

```javascript
a = new Array();    // 1
a[0] = 12;          // 2
a[1] = false;       // 3
a[2] = "text";      // 4
a[3] = a;           // 5
```

Select one:

a. 5  
b. 3  
**c. Кодот ќе се изврши без грешка // This code will execute without errors.**  
d. 4

**Точен одговор: c.**

Објаснување: JavaScript низите можат да содржат различни типови податоци, вклучувајќи броеви, Boolean вредности,
стрингови и референци кон други објекти, дури и кон самата себе.

---

### 5. Што ќе биде прикажано на конзолата?

**What will this output?**

```javascript
var a = [1, 2, 3];
a[10] = 99;

console.log(a[6]);
```

Select one:

a. `10`  
**b. `undefined`**  
c. `6`  
d. `99`

**Точен одговор: b.**

Објаснување: Индексот `6` нема доделена вредност. Елементите на низата помеѓу индексите `3` и `9` се празни позиции
(holes), а пристапувањето до нив враќа `undefined`.

---

### 6. Кој првично го развил JavaScript?

**The JavaScript language was originally developed by which of the following?**

Select one:

a. European Computer Manufacturer's Association (ECMA)  
**b. Netscape Corporation**  
c. JScript  
d. Java

**Точен одговор: b. Netscape Corporation.**

Објаснување: JavaScript бил развиен од Brendan Eich во Netscape во 1995 година. Подоцна јазикот бил стандардизиран од
ECMA како ECMAScript.

---

### 7. Кој е правилниот начин за дефинирање JavaScript низа?

**Which is the correct way to write a JavaScript array?**

Select one:

a. `var txt = new Array = "arr", "kim", "jim"`  
**b. `var txt = new Array("arr", "kim", "jim")`**  
c. `var txt = new Array:1 = ("arr")2 = ("kim")3 = ("jim")`  
d. `var txt = new Array(1:"arr", 2:"kim", 3:"jim")`

**Точен одговор: b.**

Објаснување: `new Array()` е валиден начин за креирање низа со наведени елементи. Може да се користи и пократката
синтакса `var txt = ["arr", "kim", "jim"];`.

---

### 8. Кој ќе биде последниот број што ќе се испечати во документот?

**What will be the last number printed to the document?**

```javascript
for (let x = 0; x < 26; x += 5) {
    document.write(x + "");

    if (x == 10)
        break;
}
```

**Точен одговор: `10`**

Објаснување: Циклусот ги печати броевите `0`, `5` и `10`. Кога `x` ќе стане `10`, условот `if (x == 10)` е исполнет и
`break` го прекинува циклусот.

---

### 9. Како да се напише `if` наредба ако `i` НЕ е еднакво на 5?

**How to write an `if` statement if `i` is NOT equal to 5?**

Select one:

**a. `if (i != 5)`**  
b. `if (i <> 5)`  
c. `if i <> 5`  
d. `if i != 5`

**Точен одговор: a.**

Објаснување: Операторот `!=` проверува дали две вредности не се еднакви. JavaScript поддржува и `!==`, кој проверува
нееднаквост без конверзија на типови.

---

### 10. Која ќе биде вредноста на `myVar` по извршувањето на кодот?

**What will be the value of `myVar` after execution of this code?**

```javascript
var myVar = 123 ? 456 : 789;
```

**Точен одговор: `456`**

Објаснување: Бројот `123` е truthy вредност, па тернарниот оператор ја враќа вредноста `456`.

---

### 11. Која ќе биде вредноста на `myVar` по извршувањето на кодот?

**What will be the value of `myVar` after execution of this code?**

```javascript
var myVar = 123 === "123";
```

**Точен одговор: `false`**

Објаснување: Операторот `===` проверува дали вредностите се еднакви и по вредност и по тип. Првата вредност е `number`,
а втората е `string`, па резултатот е `false`.

---

### 12. Што означува кратенката IP?

**What does IP stand for?**

Select one:

a. Idam Proxima  
b. Internet Program  
c. Individual Person  
**d. Internet Protocol**

**Точен одговор: d.**

Објаснување: IP (Internet Protocol) е мрежен протокол кој овозможува адресирање и пренос на пакети помеѓу уреди во
мрежа.

---

### 13. DNS серверот НЕ чува:

**The DNS server does not store:**

Select one:

a. Записи за адреси // Address records  
**b. Записи за сервери за размена на видео пораки // Records for video messaging servers**  
c. Записи за сервери за размена на електронска пошта // Records for email servers  
d. Записи за имиња на доменски сервери // Records for domain name servers

**Точен одговор: b.**

Објаснување: DNS чува записи за доменски имиња, IP адреси и мрежни услуги, како A, AAAA, MX и NS записи. Не складира
видео пораки или нивна содржина.

---

### 14. Од каков податочен тип е променливата `document`?

**What sort of data type does the `document` variable store?**

Select one:

**a. object**  
b. function  
c. string  
d. number

**Точен одговор: a.**

Објаснување: `document` е објект кој го претставува тековниот HTML документ и овозможува пристап и манипулација со
неговите елементи преку DOM API.

---

### 15. Издвој ги сите елементи во кои се дефинирани двете класи `example` и `color`.

**Get all elements with both the `example` and `color` classes.**

**Точен одговор:**

```javascript
document.querySelectorAll(".example.color");
```

Објаснување: Селекторот `.example.color` ги избира сите елементи кои истовремено ги имаат двете CSS класи.

---

### 16. Кое име на глобална променлива се користи за репрезентација на DOM?

**When writing JavaScript on a webpage, what is the name of the global variable that represents the DOM?**

Select one:

a. global  
**b. document**  
c. dom  
d. window

**Точен одговор: b. `document`.**

Објаснување: `document` го претставува тековниот HTML документ во DOM. `window` го претставува прозорецот на
прелистувачот и е глобалниот објект во browser JavaScript околината.

---

### 17. Како правилно се менува содржината на следниот HTML елемент?

**What is the correct JavaScript syntax to change the content of the HTML element below?**

```html
<p id="demo">This is a demonstration.</p>
```

Select one:

a. `document.getElement("p").innerHTML = "Hello World!";`  
b. `#demo.innerHTML = "Hello World!";`  
**c. `document.getElementById("demo").innerHTML = "Hello World!";`**  
d. `document.getElementByName("p").innerHTML = "Hello World!";`

**Точен одговор: c.**

Објаснување: `getElementById()` го пронаоѓа елементот според неговиот `id`, а `innerHTML` ја менува неговата содржина.

---

### 18. AJAX е програмски јазик.

**AJAX is a programming language.**

Select one:

- True
- **False**

**Точен одговор: False.**

Објаснување: AJAX не е програмски јазик, туку техника за асинхрона размена на податоци помеѓу веб-прелистувачот и
серверот без повторно вчитување на целата веб-страница.

---

### 19. Која е улогата на `XMLHttpRequest` објектот во AJAX?

**What does the XMLHttpRequest accomplish in AJAX?**

Select one:

a. Програмски јазик кој се користи за развој на AJAX апликации. // It is the programming language used to develop AJAX
applications.

b. Овозможува да се означи и стилизира текстот на веб-страницата. // It provides the ability to mark up and style the
display of web-page text.

c. Овозможува метод за разменување на структурирани податоци меѓу веб-серверот и клиентот. // It provides a means of
exchanging structured data between the web server and client.

**d. Овозможува асинхрона размена на податоци меѓу веб-прелистувачот и веб-серверот. // It provides the ability to
asynchronously exchange data between web browsers and a web server.**

**Точен одговор: d.**

Објаснување: `XMLHttpRequest` овозможува испраќање HTTP барања и примање одговори асинхроно, без потреба од повторно
вчитување на целата веб-страница.

---

### 20. Кога се појавува AJAX?

**When did AJAX appear?**

Select one:

a. 1950  
**b. 2005**  
c. 2001  
d. 2020

**Точен одговор: b. 2005.**

Објаснување: Терминот AJAX бил популаризиран во 2005 година од Jesse James Garrett, иако технологиите што го
овозможуваат постоеле и претходно.

---

### 21. Со кој израз се бројат пронајдените елементи?

**Which property is used to count the selected elements?**

Select one:

a. `$("p").size()`  
**b. `$("p").length`**  
c. `$("p").count()`  
d. `$("p").calculate()`

**Точен одговор: b.**

Објаснување: `.length` е својство (property) кое го враќа бројот на избрани елементи. Не се повикува како функција.
Постари верзии на jQuery имале и `.size()`, но таа е отстранета од jQuery 3.0.

---

### 22. Која функционалност е можна со jQuery?

**What can jQuery do?**

Select one:

a. Промена на нешто во веб-страницата // Change something in a document  
b. Ефекти и работа со AJAX // Create effects or work with AJAX  
**c. Сето споменато во останатите одговори // All of the above**  
d. Селекција на елементи // Accessing elements

**Точен одговор: c.**

Објаснување: jQuery овозможува селекција на HTML елементи, манипулација со DOM, додавање ефекти и анимации, како и
асинхрона комуникација преку AJAX.

---

### 23. При вклучена jQuery библиотека, што прави командата `empty()`?

**With jQuery library included, what does the command `empty()` do?**

Select one:

a. Го отстранува само елементот за кој е повикана // Removes the element for which the command is called.

**b. Ги отстранува децата на елементот за кој е повикана // Removes the children of the element for which the command is
called.**

c. Го отстранува елементот за кој е повикана заедно со неговите деца // Removes the element together with its children.

**Точен одговор: b.**

Објаснување: `empty()` ги отстранува сите child елементи и содржината на избраниот елемент, но самиот елемент останува
во DOM. За отстранување на самиот елемент се користи `remove()`.

---

### 24. Како се дефинира низа во JSON?

**How is an array defined in JSON?**

Select one:

a. Мали загради `()` // Parentheses `()`  
**b. Средни загради `[]` // Square brackets `[]`**  
c. Големи загради `{}` // Curly braces `{}`

**Точен одговор: b.**

Објаснување: JSON низите се дефинираат со `[]`, додека JSON објектите се дефинираат со `{}`.

---

### 25. Дали следниот код е правилно форматиран JSON објект?

**Is the following code a correctly formatted JSON object?**

```json
{
  "fruit": "Apple",
  "size": "Large",
  "color": "Red"
}
```

Select one:

- **True**
- False

**Точен одговор: True.**

Објаснување: JSON објектот е валиден бидејќи клучевите и стринг вредностите се во двојни наводници, а својствата се
разделени со запирки.

---

### 26. Дополнете го кодот за правилно да се вчита функцијата `calculate` од модулот.

**Complete the code to correctly import the `calculate` function from a module.**

```javascript
import ________ {calculate} from './module.js';
```

**Точен одговор:**

```javascript
import {calculate} from './module.js';
```

Објаснување: Named export се увезува со името на функцијата во виткасти загради `{}`. Клучниот збор `from` следи по нив.

---

### 27. Дополнете го кодот за да се врати наредниот елемент од генераторот.

**Complete the code to return the next element from the generator.**

```javascript
const g = generator();

let value = g.next().value;
```

**Точен одговор:**

```javascript
g.next().value;
```

Објаснување: Методот `next()` го продолжува извршувањето на генераторот до следната `yield` наредба и враќа објект со
својствата `value` и `done`. Својството `value` ја содржи следната генерирана вредност.

---

### 28. Која е почетната состојба на Promise?

**What is the initial state of a Promise?**

**Точен одговор: `Pending`.**

Објаснување: Секој Promise започнува во состојба `pending`, што значи дека асинхроната операција сè уште не е завршена.

---

### 29. Кои се можните крајни состојби на Promise?

**What are the possible final states of a Promise?**

**Точен одговор: `Fulfilled` или `Rejected`.**

Објаснување:

- `Pending` – операцијата сè уште трае.
- `Fulfilled` – операцијата е успешно завршена.
- `Rejected` – операцијата е неуспешна.

Promise преминува од `pending` во една од двете конечни состојби: `fulfilled` или `rejected`.

---

### 30. Кои функции се користат за справување со резултатот од Promise?

**Which methods are used to handle the result of a Promise?**

**Точен одговор:**

```javascript
new Promise()
    .then(successHandlingFunction, errorHandlingFunction)
    .catch(errorHandlingFunction)
    .finally(callback)
```

Објаснување:

- `.then()` – обработува успешно завршен Promise, а може да прима и функција за обработка на грешка.
- `.catch()` – обработува одбиен Promise (rejected) и грешки.
- `.finally()` – се извршува кога Promise ќе заврши, без разлика дали е fulfilled или rejected.

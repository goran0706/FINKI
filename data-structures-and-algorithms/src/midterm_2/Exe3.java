package midterm_2;

/*
На семафорите низ градот планирано е да се постават радари со камери, кои ќе ги забележуваат возилата што возат на дозволената брзина.
За таа цел, во Хеш табела се чуваат регистарските таблички со информациите на сопственикот на возилото (име и презиме),
така што во моментот кога ќе биде забележана регистарска табличка на возило што ја надминало дозволената брзина со сложеност O(1),
да се добијат информациите за сопственикот на возилото.

Забелешка: Може да користите и готови Java класи за податочните структури.
Hint: За времето може да искористите некоја од готовите класи на Java како SimpleDateFormat или Date.

(Задачата се смета за точна ако 7/10 тест примери се точни)

Влез:
Во првиот ред е даден бројот на регистарски таблички - N кои ќе се внесуваат во хеш табелата.
Во секој нареден нов ред сè до N дадена е регистарската табличка, името и презимето на сопственикот на возилото одвоени со празно место.

Во следниот ред е дадена максималната дозволена брзина, а потоа во нов ред е даден дневниот извештај од радарот,
односно листа од возила со регистарски таблички што биле забележани од радарот, со која брзина поминале и точното време,
одвоени со празно место (редоследот не е хронолошки).

Излез:
Дневниот извештај од радарот треба да се преработи, така што треба да се добијат информации за возачите кои направиле престап.
Излезот треба да биде во формат: име и презиме на сопствениците на возила кои ја надминале дозволената брзина,
одвоени со празно место и подредени според времето кога радарот ги забележал.

Пример:

Влез:
5
SK1234AA Anita Angelovska
OH1212BE Aleksandar Antov
ST0989OO Ognen Spirovski
ST0000AB Sara Spasovska
SK8888KD Dino Ackov
50
SK8888KD 48 14:00:00 ST0000AB 55 12:00:02 ST0989OO 60 08:10:00 SK1234AA 65 20:00:10 OH1212BE 50 22:00:21

Излез:
Ognen Spirovski
Sara Spasovska
Anita Angelovska

Test cases ^
5
SK1234AA Anita Angelovska
OH1212BE Aleksandar Antov
ST0989OO Ognen Spirovski
ST0000AB Sara Spasovska
SK8888KD Dino Ackov
50
SK8888KD 48 14:00:00 ST0000AB 55 12:00:02 ST0989OO 60 08:10:00 SK1234AA 65 20:00:10 OH1212BE 50 22:00:21
Ognen Spirovski
Sara Spasovska
Anita Angelovska
10
SK9990VD Vladimir Davidovski
OH1232KK Andrej Aleksovski
ST8787BB Bojana Ristoska
SK5666VV Ana Stojkoska
OH2323BE Vesna Mitroska
SK8888EE Elena Angelovska
SK2828HA Kristijan Krsteski
SK2323SS Sara Sotiroska
OH5555AB Bosko Angleovski
OH7878LE Angela Stefanovska
60
SK9990VD 50 14:10:00 SK2828HA 65 14:10:11 SK8888EE 65 14:10:10 SK5666VV 70 12:10:11 OH1232KK 80 10:10:10 ST8787BB 45 11:10:00 OH2323BE 55 15:00:00 SK8888EE 65 12:10:10 SK9990VD 60 20:20:20
Andrej Aleksovski
Elena Angelovska
Ana Stojkoska
Elena Angelovska
Kristijan Krsteski
10
SK9990VD Vladimir Davidovski
OH1232KK Andrej Aleksovski
ST8787BB Bojana Ristoska
SK5666VV Ana Stojkoska
OH2323BE Vesna Mitroska
SK8888EE Elena Angelovska
SK2828HA Kristijan Krsteski
SK2323SS Sara Sotiroska
OH5555AB Bosko Angleovski
OH7878LE Angela Stefanovska
55
SK9990VD 52 12:10:00 SK2828HA 60 14:10:11 SK8888EE 50 11:10:10 SK9990VD 40 21:10:00 SK2828HA 80 14:11:11 SK8888EE 65 15:10:10 SK9990VD 65 20:10:00 SK2828HA 70 22:10:11 SK8888EE 54 16:10:10 SK9990VD 70 09:10:00 SK2828HA 40 12:12:12 SK8888EE 75 19:10:10
Vladimir Davidovski
Kristijan Krsteski
Kristijan Krsteski
Elena Angelovska
Elena Angelovska
Vladimir Davidovski
Kristijan Krsteski
--- nivno reshenie na istata ----

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.ParseException;
import java.util.*;
import java.text.SimpleDateFormat;

public class zadaca_kolok {
    public static void main(String[] args) throws IOException, ParseException {
        HashMap<String,String> registracii = new HashMap<String, String>();
        BufferedReader bf = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(bf.readLine());
        for(int i = 0;i<N;i++){
            String pom [] = bf.readLine().split(" ");
            registracii.put(pom[0],pom[1]+" "+pom[2]);
        }
        SimpleDateFormat formatter=new SimpleDateFormat("HH:mm:ss");

        int brzina = Integer.parseInt(bf.readLine());
        String soobrakjaj [] =  bf.readLine().split(" ");
        LinkedList<Vozac> vozaci = new LinkedList<Vozac>();
        for(int i = 0;i<(soobrakjaj.length-2);i+=3){
            String registracija = soobrakjaj[i];
            int brzina_vozac = Integer.parseInt(soobrakjaj[i+1]);
            String vreme = soobrakjaj[i+2];
            if(brzina_vozac>brzina){
                String pom[] = registracii.get(registracija).split(" ");
                vozaci.add(new Vozac(pom[0],pom[1],formatter.parse(vreme)));
            }
        }
        Collections.sort(vozaci,new Comparator<Vozac>() {
            public int compare(Vozac o1, Vozac o2) {
                return o1.getTime().compareTo(o2.getTime());
            }
        });

        ListIterator<Vozac> listIterator = vozaci.listIterator();
        while (listIterator.hasNext()) {
            System.out.println(listIterator.next().toString());
        }

    }
}

class Vozac{
    String ime;
    String prezime;
    Date time;

    public Vozac(String ime, String prezime,Date time) {
        this.ime = ime;
        this.prezime = prezime;
        this.time = time;
    }

    public Date getTime() {
        return time;
    }

    @Override
    public String toString() {
        return ime+" "+prezime;
    }
}
*/

public class Exe3 {
}


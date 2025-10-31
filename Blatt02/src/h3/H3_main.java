package h3;

public class H3_main {

    public static void main(String[] args) {

        int i = 140;
        int j = 150;
        int k;


        //In allen anderen Fällen hat k den Wert -10 nach Abschluss des Programms.
        k = -10;

        //Ist Ausdruck 1 wahr und Ausdruck 2 und Ausdruck 3 sind nicht wahr, dann wird k auf 1 gesetzt.
        if (i>j && !(i>200) && !(j>100)) {
            k=1;
        }

        //Sind Ausdruck 1 und Ausdruck 2 wahr und ist Ausdruck 3 nicht wahr, dann wird k auf 2 gesetzt.
        if (i>j && i>200 && !(j>100)) {
            k=2;
        }

        //Sind Ausdruck 1 und Ausdruck 2 und Ausdruck 3 wahr, dann wird k auf 3 gesetzt.
        if (i>j && i>200 && j>100) {
            k=3;
        }        

        //Sind alle drei Ausdrücke nicht wahr, dann hat k den Wert 4 nach Abschluss des Programms.
        if (!(i>j) && !(i>200) && !(j>100)) {
            k=4;
        }

        //System.out.println(k);
    }

}

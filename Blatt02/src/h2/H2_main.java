package h2;

public class H2_main {

    public static void main(String[] args) {

        int i = 10;
        int j = 9;
        int k = 11;
        int min;
        int max;

        //startwerte für min und max
        max = i;
        min = i;

        //vergleiche i,j,k um max zu finden
        if (j>max) {
            max = j;
        }

        if (k>max) {
            max = k;
        }

        //vergleiche i,j,k um min zu finden
        if (j<min) {
            min = j;
        }

        if (k<min) {
            min = k;
        }

        //System.out.println("Min: "+min);
        //System.out.println("Max: "+max);
        //System.out.println("i: "+i);
        //System.out.println("j: "+j);
        //System.out.println("k: "+k);
    }

}

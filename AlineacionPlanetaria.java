package OPTATIVA.UD2;

import java.util.Scanner;

public class AlineacionPlanetaria {

    public static int lcm(int a, int b){
        return(a * (b / gcd(a,b)));
    }
    public static int gcd(int a, int b) {
        return (b == 0) ? a : gcd(b, a % b);
    }
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int planetas = sc.nextInt();

        if(planetas == 0 ){
            System.err.println("Programa acabado");
        }else {
            if(planetas < 2 || planetas >5){
                System.err.println("ERROR, el numero de planetas tiene que estar entre 2 y 5");
            }else {
                int[] dias = new int[planetas];
                for (int i = 0; i < planetas; i++) {
                    dias[i] = sc.nextInt();
                }
                int resultado = dias[0];
                for (int i = 1; i < planetas; i++) {
                    resultado = lcm(resultado, dias[i]);
                }

                System.out.println("La alineacion se producira como minimo en: " + resultado + " dias");   
            }
            
        }
    }
}

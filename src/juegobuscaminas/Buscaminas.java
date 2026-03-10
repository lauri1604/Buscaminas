package juegobuscaminas;
import java.util.Random;
import java.util.Scanner;
/**
 * @author Laura
 */
public class Buscaminas {
    //Atributos
    private int[][] xogo = new int[6][6];
    //Constructor
    public Buscaminas() {
    }
    //Métodos
    public int[][] getXogo() {
        return xogo;
    }
    public void setXogo(int[][] xogo) {
        this.xogo = xogo;
    }
    //Meter 10 minas de forma aleatoria
    private void meterMinas() {
        /*for (int cont = 0; cont < 10; cont++) {
            int ValorFila = (int) Math.floor(Math.random() * (6));
            int valorColumna = (int) Math.floor(Math.random() * (6));
            //Comprobar si la posición generado está ocupada, si no genera otro
            boolean ocupado = false;
            while (!ocupado) {
                if (xogo[ValorFila][valorColumna] == 0) {
                    xogo[ValorFila][valorColumna] = 1;
                    ocupado = true;
                } else {
                    ValorFila = (int) Math.floor(Math.random() * (6));
                    valorColumna = (int) Math.floor(Math.random() * (6));
                }
            }
        }
    }*/
        Random randomNumber = new Random();
        for (int cont = 0; cont < 10; cont++) {
            int numeroRandom1 = randomNumber.nextInt(6);
            int numeroRandom2 = randomNumber.nextInt(6);
            boolean ocupado = false;
            while (!ocupado) {
                if (xogo[numeroRandom1][numeroRandom2] == 0) {
                    xogo[numeroRandom1][numeroRandom2] = 1;
                    ocupado = true;
                } else {
                    numeroRandom1 = randomNumber.nextInt(6);
                    numeroRandom2 = randomNumber.nextInt(6);
                }
            }
        }
    }
    private void mostrarMatriz() {   
        //Recorrer la mtriz (xogo), n -> Fila, i -> Colmna
        for (int n = 0; n < xogo.length; n++) {
            System.out.println();
            for (int i = 0; i < xogo[n].length; i++) {
                System.out.print(xogo[n][i] + " ");
            }
        } 
    }
    /*Mostrar la matriz de forma que los valores ya visitados aparezcan con una
representación diferente de los que faltan por visitar,(por ej. __ los que
faltan por destapar e x os destapados.)*/
    private void mostrarXogo() {
        Scanner pedirMatriz = new Scanner(System.in);
        //Recorrer la mtriz (xogo), n -> Fila, i -> Colmna
        for (int n = 0; n < xogo.length; n++) {
            System.out.println();
            for (int i = 0; i < xogo[n].length; i++) {
                System.out.print(" ");
                if (xogo[n][i] == 2) {
                    System.out.print('_');
                } else {
                    System.out.print('x');
                }
            }
        }
    }
    private int destapar() {
        System.out.println();
        Scanner pedirnumero = new Scanner(System.in);
        System.out.println("Introduzca fila y columna para destapar el lugar "
                + "que quiera");
        System.out.print("Fila: ");
        int fila = pedirnumero.nextInt();
        System.out.print("Columna: ");
        int columna = pedirnumero.nextInt();
        /*Mientras el lugar introducido este fuera de los límites que siga
        preguntado*/
        while (fila < 0 || fila >= 6 && columna < 0 || columna >= 6
                || xogo[fila][columna] == 2) {
            System.out.print("Fila: ");
            fila = pedirnumero.nextInt();
            System.out.print("Columna: ");
            columna = pedirnumero.nextInt();
        }
        /*Si la posición es = 0 que cambie el 0 (posión no visitada) a 
        2 (posión visitada)*/
        if (xogo[fila][columna] == 0) {
            xogo[fila][columna] = 2;
            return 0;
        } else {  
            return 1;
        }   
    }
    public void xogar(){
        meterMinas();
        //mostrarMatriz();
        /*Ver si el usuario consigue durante 10 veces que no explote 
        ninguna mina*/
        int intentos = 0;
        boolean explotado = false;
        while (intentos < 10 && !explotado) {
            mostrarXogo();
            /*Si al destapar el usuario explota 1 mina destapar() será igual
            a 1, si no será igual a 0 y explotado dará false*/
            explotado = destapar() == 1;
            intentos++;
            if (explotado) {
                System.out.println("Expotó 1 mina, perdiste la partida");
            } else {
                System.out.println("Sigue la partida");
            }
        }
        //Si no explotó ninguna mina
        if(!explotado){
            System.out.println("Enhorabuena, ganaste la partida!");
        }
    }
}

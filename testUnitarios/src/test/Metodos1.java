package test;

import java.util.ArrayList;

public class Metodos1 {
	public static boolean isBisiesto(int year) {
        return (year % 4 == 0) && ((year % 100 != 0) || (year % 400 == 0));
    }

    public static boolean isPrimo(int num) {
        if (num == 2) {
            return true;
        } else if (num <= 1 || num % 2 == 0) {
            return false;
        }
        for (int i = 3; i <= Math.sqrt(num); i+=2) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isPalindromo(String cadena) {
        String clean = cadena.replaceAll("\\s+", "").toLowerCase();
        int longitud = clean.length();
        int inicio = 0;
        int fin = longitud - 1;
        while (fin > inicio) {
            char inicioChar = clean.charAt(inicio++);
            char finChar = clean.charAt(fin--);
            if (inicioChar != finChar)
                return false;
        }
        return true;

    }

    public static void burbuja(int[] V){
        int i, j;
        int aux;
        for(i=0;i<V.length-1;i++)
            for(j=0;j<V.length-i-1;j++)
                if(V[j+1]<V[j]){
                    aux=V[j+1];
                    V[j+1]=V[j];
                    V[j]=aux;
                }
    }

    public static int busquedaSecuencial(int[] A, int x){
        int i;
        for(i=0;i<A.length;i++)
            if(A[i]==x)
                return i;
        return -1;
    }
    public static int analizarLista(ArrayList<Integer> lista) {

        if (lista == null) {
            throw new IllegalArgumentException("La lista no puede ser null");
        }

        if (lista.isEmpty()) {
            return -1;
        }

        for (Integer n : lista) {
            if (n < 0) {
                return -2;
            }
        }

        int suma = 0;
        for (Integer n : lista) {
            suma += n;
        }

        return suma;
    }
    public static Integer buscarPositivo(ArrayList<Integer> lista) {

        if (lista == null || lista.isEmpty()) {
            return null;
        }

        for (Integer n : lista) {
            if (n != null && n > 0) {
                return n;
            }
        }

        return null;
    }
}


}

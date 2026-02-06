package principal;

import java.util.ArrayList;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import test.Metodos1;

public class TestMetodos1 {
	
@test
	public void testIsBisiesto() {
	assertTrue (Metodos1.isBisiesto(2020));
	
}
@test
	public void testIsPrimo() {
		assertTrue (Metodos1.isPrimo(2));
		assertFalse (Metodos1.isPrimo(1));
		assertFalse (Metodos1.isPrimo(10));
		assertFalse (Metodos1.isPrimo(9));
		assertFalse (Metodos1.isPrimo(7));
	}
@test
	public void testIsPalindromo() {
		String mesa;
		String ana;
		assertFalse (Metodos1.isPalindromo(mesa));
		assertTrue  (Metodos1.isPalindromo(ana));
	}
@test
	public void testBurbuja() {
		int lista1[]={1, 8, 4};
		int lista2[]={1, 4, 8};
		
		assertArrayEquals (Metodos1.burbuja(lista1));
	}
@test
	public void testBusquedaSecuencial() {
		int lista1[] = {4, 7, 9, 6, 2};
		
		int numero = Metodos1.busquedaSecuencial(lista1, 5);
		assertEquals (Metodos1.busquedaSecuencial(-1, resultado));
		
}
@test
		
@Test
public void testAnalizarLista() {
    boolean lanzaExcepcion = false;

    try {
        Metodos1.analizarLista(null);   
    } catch (IllegalArgumentException e) {
        lanzaExcepcion = true;         
    }

    assertTrue(lanzaExcepcion);
}

}		
@Test
public void testAnalizarListaLista() {
    
    ArrayList<Integer> lista1 = new ArrayList<>();

    int resultado = Metodos1.analizarLista(lista1);

    assertEquals(-1, resultado);
}
@Test
public void testAnalizarLista() {
	ArrayList<Integer> lista1 = new ArrayList<>();
	lista1.add(2);
	lista1.add(-1);
	lista1.add(4);
	int resultado = Metodos1.analizarLista(lista1); 
	assertEquals(-2, resultado);
}
@Test
public void testListaValida() {
    ArrayList<Integer> lista = new ArrayList<>();
    lista.add(3);
    lista.add(7);
    lista.add(2);

    int resultado = Metodos1.analizarLista(lista);

    assertEquals(1, resultado);
}
@test

public void testBuscarPositivo() {
    boolean devuelveNull = false;

    Integer resultado = Metodos1.buscarPositivo(null);

    if (resultado == null) {
        devuelveNull = true;
    }

    assertTrue(devuelveNull);
}
@Test
public void testBuscarPositivo() {
    ArrayList<Integer> lista = new ArrayList<>();

    Integer resultado = Metodos1.buscarPositivo(lista);

    assertTrue(resultado == null);
}
@Test
public void testBuscarPositivo() {
    ArrayList<Integer> lista = new ArrayList<>();
    lista.add(-3);
    lista.add(0);
    lista.add(7);  
    lista.add(10);

    Integer resultado = Metodos1.buscarPositivo(lista);

    assertEquals(7, resultado);
}
@Test
public void testBuscarPositivo() {
    ArrayList<Integer> lista = new ArrayList<>();
    lista.add(-3);
    lista.add(0);
    lista.add(-8);

    Integer resultado = Metodos1.buscarPositivo(lista);

    assertTrue(resultado == null);
}


}

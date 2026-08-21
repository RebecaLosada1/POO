package pabmart2reblosa;

/**
 * @author pabmart2
 * @author reblosa
 */

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class PlazaTest {
	private Plaza plaza;
	
	@Before
	public void setUp() {
		plaza = new Plaza("P001");
	}
	
	@Test
	public void testInicializacionPlazaValido() {
		assertEquals("P001", plaza.getIdPlaza());
		assertEquals(Plaza.Estado.DISPONIBLE, plaza.getEstado());
	}
	
	@Test (expected = IllegalArgumentException.class)
	public void testPlazaConArgumentoNulo() {
		Plaza plaza = new Plaza(null);
	}
	
	@Test
	public void testSetEstadoValido() {
		plaza.setEstado(Plaza.Estado.OCUPADA);
		assertEquals(Plaza.Estado.OCUPADA, plaza.getEstado());
	}
	
	@Test (expected = NullPointerException.class)
	public void testSetEstadoVacio() {
		plaza.setEstado(null);
	}
	
	@Test
	public void testgetEstado() {
		assertEquals(Plaza.Estado.DISPONIBLE, plaza.getEstado());
		plaza.setEstado(Plaza.Estado.OCUPADA);
		assertEquals(Plaza.Estado.OCUPADA, plaza.getEstado());
		plaza.setEstado(Plaza.Estado.INOPERATIVA);
		assertEquals(Plaza.Estado.INOPERATIVA, plaza.getEstado());
		plaza.setEstado(Plaza.Estado.RESERVADA);
		assertEquals(Plaza.Estado.RESERVADA, plaza.getEstado());
	}
	
	@Test
	public void testgetIdPlaza() {
		String id = "P001";	
		Plaza plaza = new Plaza(id);
		assertEquals(id, plaza.getIdPlaza());
	}
	
	@Test
	public void testConsultaCuandoDisponible() {  
		assertTrue(plaza.estaDisponible());
		assertFalse(plaza.estaOcupada());
		assertFalse(plaza.estaInoperativa());
		assertFalse(plaza.estaReservada());
	}
	
	@Test
	public void testConsultaCuandoOcupada() {
		plaza.setEstado(Plaza.Estado.OCUPADA);
		assertFalse(plaza.estaDisponible());
		assertTrue(plaza.estaOcupada());
		assertFalse(plaza.estaInoperativa());
		assertFalse(plaza.estaReservada());
	}
	
	@Test
	public void testConsultaCuandoInoperativa() {
		plaza.setEstado(Plaza.Estado.INOPERATIVA);
		assertFalse(plaza.estaDisponible());
		assertFalse(plaza.estaOcupada());
		assertTrue(plaza.estaInoperativa());
		assertFalse(plaza.estaReservada());
	}
	
	@Test
	public void testConsultaCuandoReservada() {
		plaza.setEstado(Plaza.Estado.RESERVADA);
		assertFalse(plaza.estaDisponible());
		assertFalse(plaza.estaOcupada());
		assertFalse(plaza.estaInoperativa());
		assertTrue(plaza.estaReservada());
	}
	
}

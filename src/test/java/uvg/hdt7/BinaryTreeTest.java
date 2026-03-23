package uvg.hdt7;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BinaryTreeTest {

    private BinaryTree<Association<String, String>> arbol;

    // esto se ejecuta antes de cada test, arma el arbol con datos de prueba
    @BeforeEach
    void setUp() {
        arbol = new BinaryTree<>();
        arbol.insert(new Association<>("house",    "casa"));
        arbol.insert(new Association<>("dog",      "perro"));
        arbol.insert(new Association<>("woman",    "mujer"));
        arbol.insert(new Association<>("homework", "tarea"));
        arbol.insert(new Association<>("town",     "pueblo"));
        arbol.insert(new Association<>("yes",      "si"));
    }

    // --- tests de insert ---

    @Test
    void insertarSeisElementosDaListaDeSeis() {
        assertEquals(6, arbol.inOrder().size());
    }

    @Test
    void insercionMantienOrdenAlfabetico() {
        var lista = arbol.inOrder();
        // el primero en in-order debe ser dog
        assertEquals("dog", lista.get(0).getKey());
        // el ultimo debe ser yes
        assertEquals("yes", lista.get(lista.size() - 1).getKey());
    }

    @Test
    void insertarDuplicadoNoAgregaMasElementos() {
        arbol.insert(new Association<>("dog", "can"));
        // sigue siendo 6, no 7
        assertEquals(6, arbol.inOrder().size());
    }

    // --- tests de search ---

    @Test
    void buscarPalabraQueExisteDevuelveTraducccion() {
        Association<String, String> resultado = arbol.search(new Association<>("town", ""));
        assertNotNull(resultado);
        assertEquals("pueblo", resultado.getValue());
    }

    @Test
    void buscarPalabraQueNoExisteDevuelveNull() {
        Association<String, String> resultado = arbol.search(new Association<>("cat", ""));
        assertNull(resultado);
    }

    @Test
    void buscarRaizFunciona() {
        Association<String, String> resultado = arbol.search(new Association<>("house", ""));
        assertNotNull(resultado);
        assertEquals("casa", resultado.getValue());
    }
}

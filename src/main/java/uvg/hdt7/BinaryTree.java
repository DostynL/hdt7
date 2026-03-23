package uvg.hdt7;

import java.util.ArrayList;
import java.util.List;

// arbol binario de busqueda generico
// referencia: Bailey, D. Java Structures, cap 12
public class BinaryTree<E extends Comparable<E>> {

    private BSTNode<E> root;

    public BinaryTree() {
        root = null;
    }

    // insertar un elemento en el arbol
    public void insert(E data) {
        root = insertHelper(root, data);
    }

    private BSTNode<E> insertHelper(BSTNode<E> node, E data) {
        // si llegue a null, aqui va el nodo nuevo
        if (node == null) {
            return new BSTNode<>(data);
        }

        int comparacion = data.compareTo(node.data);

        if (comparacion < 0) {
            // es menor, va a la izquierda
            node.left = insertHelper(node.left, data);
        } else if (comparacion > 0) {
            // es mayor, va a la derecha
            node.right = insertHelper(node.right, data);
        }
        // si es igual no lo inserto de nuevo (no quiero duplicados)

        return node;
    }

    // buscar un elemento, devuelve null si no lo encuentra
    public E search(E data) {
        return searchHelper(root, data);
    }

    private E searchHelper(BSTNode<E> node, E data) {
        // si el nodo es null, no esta en el arbol
        if (node == null) {
            return null;
        }

        int comparacion = data.compareTo(node.data);

        if (comparacion == 0) {
            // lo encontre
            return node.data;
        } else if (comparacion < 0) {
            // busco a la izquierda
            return searchHelper(node.left, data);
        } else {
            // busco a la derecha
            return searchHelper(node.right, data);
        }
    }

    // recorrido in-order: izquierda, raiz, derecha
    // esto nos da las palabras ordenadas alfabeticamente
    public List<E> inOrder() {
        List<E> lista = new ArrayList<>();
        inOrderHelper(root, lista);
        return lista;
    }

    private void inOrderHelper(BSTNode<E> node, List<E> lista) {
        if (node == null) {
            return;
        }
        inOrderHelper(node.left, lista);
        lista.add(node.data);
        inOrderHelper(node.right, lista);
    }
}
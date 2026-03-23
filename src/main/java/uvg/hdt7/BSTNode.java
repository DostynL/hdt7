package uvg.hdt7;

// nodo del arbol, guarda el dato y apunta a izquierda y derecha
public class BSTNode<E> {

    E data;
    BSTNode<E> left;
    BSTNode<E> right;

    public BSTNode(E data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}
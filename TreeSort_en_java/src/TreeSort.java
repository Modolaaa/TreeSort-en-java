public class TreeSort {

    // Clase interna que representa un nodo del Árbol Binario de Búsqueda (BST)
    static class Node {
        int value;
        Node left, right;


        Node(int value) {
            this.value = value;
            left = right = null;
        }
    }
// Raíz del árbol
    private Node root;


    public TreeSort() {
        root = null;
    }


    // Método principal: ordena un arreglo de enteros usando TreeSort
    public void sort(int[] array) {
// 1. Insertamos todos los elementos en el árbol binario de búsqueda
        for (int value : array) {
            root = insert(root, value);
        }


// 2. Recorremos el árbol en orden (inorder traversal) y guardamos los elementos ordenados en el array
        index = 0; // reiniciamos el índice global
        inorderTraversal(root, array);
    }


    // Inserta un valor en el árbol BST
    private Node insert(Node node, int value) {
// Si el nodo es nulo, creamos uno nuevo
        if (node == null) {
            return new Node(value);
        }
// Si el valor es menor, va al subárbol izquierdo
        if (value < node.value) {
            node.left = insert(node.left, value);
        }
// Si el valor es mayor o igual, va al subárbol derecho
        else {
            node.right = insert(node.right, value);
        }
        return node;
    }


    // Índice para ir llenando el arreglo durante el recorrido en orden
    private int index = 0;


    // Recorrido en orden (Inorder Traversal): izquierda -> nodo -> derecha
// Esto garantiza que los elementos salgan en orden ascendente
    private void inorderTraversal(Node node, int[] array) {
        if (node != null) {
            inorderTraversal(node.left, array); // visitar subárbol izquierdo
            array[index++] = node.value; // visitar nodo actual
            inorderTraversal(node.right, array); // visitar subárbol derecho
        }
    }


    // Método main para probar el TreeSort
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 3, 7};


        System.out.println("Arreglo original:");
        for (int num : arr) {
            System.out.print(num + " ");
        }


        TreeSort treeSort = new TreeSort();
        treeSort.sort(arr);


        System.out.println("\n\nArreglo ordenado con TreeSort:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }



}





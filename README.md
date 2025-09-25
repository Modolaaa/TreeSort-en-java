# TreeSort en Java

Este proyecto implementa el algoritmo **TreeSort** en Java utilizando un Árbol Binario de Búsqueda (BST).  
El algoritmo funciona en dos pasos principales:
1. Insertar todos los elementos del arreglo en un **árbol binario de búsqueda**.
2. Recorrer el árbol en **orden (inorder traversal)** para obtener los elementos ordenados.

---

## Archivo principal

- `TreeSort.java`: Contiene la clase `TreeSort` junto con la clase interna `Node`, el algoritmo de ordenamiento y un `main` de prueba.

---

## Ejecución

### Compilar
```bash
javac TreeSort.java
```

### Ejecutar
```bash
java TreeSort
```

---

## Ejemplo de salida

Dado el arreglo:
```
5 2 9 1 3 7
```

La salida será:
```
Arreglo original:
5 2 9 1 3 7 

Arreglo ordenado con TreeSort:
1 2 3 5 7 9
```

---

## Complejidad

- **Caso promedio:** O(n log n)  
- **Peor caso:** O(n²) (cuando el árbol se desbalancea, por ejemplo si el arreglo ya estaba ordenado)  

---

## Notas

- Todo está implementado en una sola clase (`TreeSort`).  
- Este algoritmo es más una **curiosidad académica** que una opción práctica en producción.  
- Para usos reales se recomiendan algoritmos como **MergeSort**, **QuickSort** o simplemente `Arrays.sort()` de Java, que está altamente optimizado.  

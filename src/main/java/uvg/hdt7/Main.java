package uvg.hdt7;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {

        // creo el arbol donde voy a guardar el diccionario
        BinaryTree<Association<String, String>> arbol = new BinaryTree<>();

        // ---- leer el diccionario y meterlo al arbol ----
        BufferedReader lectorDic = new BufferedReader(new FileReader("diccionario.txt"));
        String linea;

        while ((linea = lectorDic.readLine()) != null) {
            linea = linea.trim();
            if (linea.isEmpty()) continue;

            // el formato es (palabra,traduccion) entonces quito los parentesis
            linea = linea.replace("(", "").replace(")", "");
            String[] partes = linea.split(",", 2);

            if (partes.length == 2) {
                String ingles  = partes[0].trim().toLowerCase();
                String espanol = partes[1].trim();
                arbol.insert(new Association<>(ingles, espanol));
            }
        }
        lectorDic.close();

        // ---- imprimir el diccionario en orden (in-order) ----
        System.out.println("=== Diccionario ordenado (in-order) ===");
        List<Association<String, String>> ordenado = arbol.inOrder();
        for (Association<String, String> a : ordenado) {
            System.out.print(a + " ");
        }
        System.out.println("\n");

        // ---- traducir el texto ----
        System.out.println("=== Texto traducido ===");
        BufferedReader lectorTexto = new BufferedReader(new FileReader("texto.txt"));

        while ((linea = lectorTexto.readLine()) != null) {
            // separo por espacios
            String[] palabras = linea.split(" ");
            StringBuilder lineaTraducida = new StringBuilder();

            for (String token : palabras) {
                // quito la puntuacion al final si tiene (punto, coma, etc)
                String soloLetras = token.replaceAll("[^a-zA-Z]", "");
                String puntuacion = token.replaceAll("[a-zA-Z]", "");

                if (soloLetras.isEmpty()) {
                    lineaTraducida.append(token).append(" ");
                    continue;
                }

                // busco la palabra en el arbol (todo en minuscula)
                Association<String, String> clave = new Association<>(soloLetras.toLowerCase(), "");
                Association<String, String> resultado = arbol.search(clave);

                if (resultado != null) {
                    // la encontre, pongo la traduccion
                    lineaTraducida.append(resultado.getValue()).append(puntuacion).append(" ");
                } else {
                    // no esta en el diccionario, la pongo entre asteriscos
                    lineaTraducida.append("*").append(soloLetras).append("*").append(puntuacion).append(" ");
                }
            }
            System.out.println(lineaTraducida.toString().trim());
        }
        lectorTexto.close();
    }
}

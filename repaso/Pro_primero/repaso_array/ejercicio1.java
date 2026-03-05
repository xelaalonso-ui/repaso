package Pro_primero.repaso_array;

public class ejercicio1 {

    // vector tañano 10

    public static int[] crearVector(int n) {
        int[] vector = new int[n];
        for (int i = 0; i < vector.length; i++) {
            vector[i] = (int) (Math.random() * 4001) + 1000;
        }
        return vector;

    }

    public static void mostrar(int[] vector) {
        for (int i = 0; i < vector.length; i++) {
            System.out.println(vector[i]);
        }
    }

    public static void mostrar2(int[] vector) {
        for (int elemento : vector) {
            System.out.println(elemento);
        }
     
    }

    public static int valorMaximo(int[] n) {
        int max = 0;
        for (int i = 0; i < n.length; i++) {
            if (n[i] > max) {
                max = n[i];
            }

        }
       
        return max;

    }

    public static int vectormin(int[] n) {
        int min = n[0];
        for (int i = 0; i < n.length; i++) {

            if (n[i] < min) {
                min = n[i];
            }

        }
      
        return min;
    }

    public static int vectormin2(int[] n) {
        int min = n[0];
        for (int num : n) {

            if (num < min) {
                min = num;
            }

        }
        
        return min;
    }

    public static void main(String[] args) {
        int[] vector = crearVector(10);

        mostrar2(vector);
        System.out.println("el valor maximo es :" +valorMaximo(vector));
        System.out.println("el valor minimo es :" +vectormin2(vector));
       

    }

}
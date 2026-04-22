public class BubbleSortAvz {
    //Variable global
    int[] array;
    
    public BubbleSortAvz(int [] arreglo) {
        //Primera forma
        // array = new int[]{10, 5, 0};
        //Segunda forma
        this.array = arreglo;
    }

    public void sort(boolean asc){
            int tam = array.length;
            int contComparaciones = 0;
            for (int i = 0; i < tam-1; i++){
                boolean huboIntercambio = false;
                for (int j = 0; j < tam-1-i; j++) {
                    contComparaciones++;
                    if(array[j] > array[j+1]){
                        huboIntercambio = true;
                        int aux = array[j];
                        array[j] = array[j+1];
                        array[j+1] = aux;
                    }
                }
                if (!huboIntercambio) {
                    break;
                }
                
            }
            System.out.println("Comparaciones: " + contComparaciones);
    }

    public void printArray() {
    System.out.print('(');
        for (int i = 0; i < array.length; i++) {
        System.out.print(array[i]);
        // Solo imprime la coma si NO es el último elemento
        if (i < array.length - 1) {
            System.out.print(", ");
        }
    }
    System.out.println(')');
}
}

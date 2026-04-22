public class App {
    public static void main(String[] args) throws Exception {
        // int [] numeros = {10, 0, -5, -5, 15, 2};
        // runBubbleSort();
        
        // int[] array = new int[]{9,2,3,0,8,5};
        runBubbleSortAvz();
    }

    public static void runBubbleSort () {
        System.out.println("Metodo Burbuja");
        int[] numeros = {-5, 10, 2, 0, 7};
        //Instancia de la clase ----------------- 
        BubbleSort bubbleSort = new BubbleSort();
        bubbleSort.printArreglo(numeros);

        System.out.println("\nOrden Ascendente");
        bubbleSort.sortAscendente(numeros );
        bubbleSort.printArreglo(numeros);

        System.out.println("\nOrden Descendente");
        bubbleSort.sortDescendente(numeros);
        bubbleSort.printArreglo(numeros);

        bubbleSort.printArreglo(numeros);
        bubbleSort.sort(numeros,true);
        bubbleSort.printArreglo(numeros);
        bubbleSort.sort(numeros,false);
        bubbleSort.printArreglo(numeros);
    }   

    public static void runBubbleSortAvz(){
        int[] array = new int[]{9,2,3,0,8,5,10,50,100};

        //Instancia de la clase
        BubbleSortAvz bSortAvz = new BubbleSortAvz(array);
        bSortAvz.printArray();
        bSortAvz.sort(true);
        bSortAvz.printArray();
    }
}

import java.util.Arrays;

public class MainProgram {

    public static int smallest(int[] array){
        int smallest = array[0];
        for (int i = 0; i<array.length; i++){
            if (smallest > array[i]){
                smallest = array[i];
            }
        }
        return smallest;
    }

    public static int indexOfSmallest(int[] array){
        int indexOfSmallest = array[0];
        for (int i = 0; i< array.length; i++){
            if (array[i] == smallest(array)){
                indexOfSmallest = i;
            }
        }
        return indexOfSmallest;
    }

    public  static int indexOfSmallestFrom(int[] table, int startIndex){
        int indexOfSmallest = startIndex;
        int smallest = table[indexOfSmallest];
        for (int i = startIndex; i< table.length; i++){
                if (smallest> table[i]){
                    smallest = table[i];
                    indexOfSmallest = i;
                }
        }
        return indexOfSmallest;
    }

    public static void swap(int[] arraY, int index1, int index2){
        int buffer = arraY[index1];
        arraY[index1] = arraY[index2];
        arraY[index2] = buffer;
    }

    public static  void sort(int[] array){
        System.out.println(Arrays.toString(array));
             for (int i = 0; i < array.length; i++){
                 swap(array, i, indexOfSmallestFrom(array, i));
                 System.out.println(Arrays.toString(array));
             }

    }

}

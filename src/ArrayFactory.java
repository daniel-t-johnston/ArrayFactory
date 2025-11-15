import java.util.*;
public class ArrayFactory
{
    //instance variables

    /**
     * Constructor for objects of class ArrayFactory
     */
    public ArrayFactory() {

    }
    public static void main(String[] args) {
        System.out.println("Array Factory");
        ArrayFactory Factory = new ArrayFactory();
        int[] factoryArray = Factory.arrayCreate();
        int sumWOLargest = Factory.sumWithOutLargest(factoryArray);
        System.out.println("Sum with out largest element: " + sumWOLargest);
        System.out.println("Swapping largest and smallest elements");
        Factory.swapLargestSmallest(factoryArray);
    }

    /**
     * Returns sum of values in array without largest
     *
     * @param factoryArray input int array
     */
    int sumWithOutLargest(int[] factoryArray) {
        int large = 0;
        int sumArray = 0;
        for(int i = 0; i < factoryArray.length; i++)
            {
                if(factoryArray[i] > large)
                {
                    large = factoryArray[i];
                }
                sumArray += factoryArray[i];
            }
        return sumArray -  large;
    }

    /**
     * Returns array with largest and smallest values swapped
     *
     * @param factoryArray input int array
     * @return Updated array with largest and smallest swapped
     */
    int[] swapLargestSmallest(int[] factoryArray) {
        System.out.println("Start: \n" + Arrays.toString(factoryArray));
        int largePosition = 0;
        int smallestPosition = 0;
        int largeValue = factoryArray[0];
        int smallestValue = factoryArray[0];
        for(int i = 0; i < factoryArray.length; i++)
        {
            if(factoryArray[i] > largeValue)
            {
                largePosition = i;
                largeValue = factoryArray[i];
            }
            if(factoryArray[i] < smallestValue)
            {
                smallestPosition = i;
                smallestValue = factoryArray[i];
            }
        }
        factoryArray[largePosition] = smallestValue;
        factoryArray[smallestPosition] = largeValue;
        System.out.println("End: \n" + Arrays.toString(factoryArray));
        return factoryArray;
    }

    /**
     * Creates an array based on inputted values
     *
      */
    int[] arrayCreate() {
        Scanner in = new Scanner(System.in);
        boolean done = false;
        ArrayList<Integer> arrayList = new ArrayList<>();
        while(!done) {
            System.out.println("Enter an int array element, enter 'q' when done");
            if(in.hasNextInt()) {
                arrayList.add(in.nextInt());
            } else {
                done = true;
            }
        }
        int[] array = new int[arrayList.size()];
        for(int i = 0; i < arrayList.size(); i++) {
            array[i] = arrayList.get(i);
        }
        return array;
    }
}
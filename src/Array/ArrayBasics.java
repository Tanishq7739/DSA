package Array;

public class ArrayBasics {

    public static void main(String[] args) {
        //Creation of an array
        int[] x = {5,6,34,89,100,23,87};
        // indexing
        System.out.println(x[5]); // accessing
        //updating elements (mutability)
        x[3]= 15;
        System.out.println(x[3]);

        // 4 size array creation
        int[] arr = new int[4]; // 4 size ka array
        // Initializing values inside array
        arr[0]=15;
        arr[1]=16;
        arr[2]=18;
        arr[3]=-56;

    }
}

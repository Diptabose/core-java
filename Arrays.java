public class Arrays {
    public static void main(String[] args) {

        // 1D array
        int arr[] = { 12, 3, 4 };
        int arr1[] = new int[4];

        for (int i = 0; i < arr.length; i++) {
            System.out.println("Printing with for loop :" + arr[i]);
        }

        for (int num : arr) {
            System.out.println("Printing with for each (Enhanced for loop) :" + num);
        }

        arr1[0] = 89;
        arr1[1] = 56;
        arr1[2] = 59;

        for (int num : arr1) {
            System.out.println("Printing with for each (Enhanced for loop) :" + num);
        }

        // 2D array
        int arr2[][] = new int[3][3];

        for (int i = 0; i < arr2.length; i++) {
            for (int j = 0; j < arr2[i].length; j++) {
                arr2[i][j] = (int) (Math.random() * 100);
            }
        }

        for(int rowArr[] : arr2){
            for(int num : rowArr){
                    System.out.println(num);
            }
        }




        // Jagged array.
        // Here the rows are fixed, but the columns are not fixed.
        int arr3[][] = new int[3][];
        arr3[0] = new int[3];
        arr3[1] = new int[4];
        arr3[2] = new int[5];

        for(int rowArr[] : arr3){
            for(int num : rowArr){
                    System.out.println(num);
            }
        }



        // 3D array
        int arr4[][][] = new int[3][3][3];

        for(int i = 0; i < arr4.length; i++){
            for(int j = 0; j < arr4[i].length; j++){
                for(int k = 0; k < arr4[i][j].length; k++){
                    arr4[i][j][k] = (int) (Math.random() * 100);
                }
            }
        }

        for(int rowArr[][] : arr4){
            for(int num[] : rowArr){
                    for( int n: num){
                         System.out.println(n);       
                    }
            }
     System.out.println("-----------------------");
        }


    }
}

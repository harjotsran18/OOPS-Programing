// public class array {
//     public static void main(String[] args) {
//         int[][] arr = {
//             {1, 2, 3},
//             {4, 5, 6},
//             {7, 8, 9}
//         };
//         System.out.println("2D Array:");
//         for (int i = 0; i < arr.length; i++) {
//             for (int j = 0; j < arr[i].length; j++) {
//                 System.out.print(arr[i][j] + " ");
//             }
//             System.out.println();
//         }
//         System.out.println("\nDiagonal Elements:");
//         for (int i = 0; i < arr.length; i++) {
//             System.out.print(arr[i][i] + " ");
//         }
//     }
// }



// public class array {
//     public static void main(String[] args) {
//         int[][] arr = {
//             {1, 2, 3},
//             {4, 5, 6},
//             {7, 8, 9}
//         };
//         System.out.println("Array:");
//         for (int i = 0; i < arr.length; i++) {
//             for (int j = 0; j < arr[i].length; j++) {
//                 System.out.print(arr[i][j] + " ");
//             }
//             System.out.println();
//         }
//        System.out.println("\nDiagonal Elements:");
//         for (int i = 0; i < arr.length; i++) {
//         System.out.print(arr[i][arr.length - 1 - i] + " ");
//         }
//     }
// }



public class array {
    public static void main(String[] args) {
        int n = 3;
        int[][] arr = new int[n][n];

        for (int i = 0; i < n; i++) {
            arr[i][i] = i + 1; 
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
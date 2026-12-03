// public class sum_in_matrix {
//     public static void main(String[] args) {
//         int[][] matrix = {
//             {1, 2, 3},
//             {4, 5, 6},
//             {7, 8, 9}
//         };

//         for (int i = 0; i < matrix.length; i++) {
//             int sum = 0;
//             for (int j = 0; j < matrix[i].length; j++) {
//                 sum += matrix[i][j];
//             }
//             System.out.println("Sum of row " + (i+1) + " = " + sum);
//         }
//     }
// }

public class sum_in_matrix {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9},
        };

        int evenRowSum = 0;
        int oddRowSum = 0;

        for (int i = 0; i < matrix.length; i++) {
            int rowSum = 0;

            for (int j = 0; j < matrix[i].length; j++) {
                rowSum += matrix[i][j];
            }

            if (i % 2 == 0)
                evenRowSum += rowSum;
            else
                oddRowSum += rowSum;
        }

        System.out.println("Sum of Even Rows = " + evenRowSum);
        System.out.println("Sum of Odd Rows = " + oddRowSum);
}
}
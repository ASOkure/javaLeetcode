public class minMax {
    int[][] matrix = {
            {5, 2, 8},
            {1, 9, 3},
            {7, 4}
    };
    // expected: min = 1, max = 9
    public static int[] minMax2D(int[][] matrix){
    if (  matrix ==  null || matrix.length == 0 )
        throw new IllegalStateException("Array must not be null and array row cannot e 0");
        // interate row for row
         int min = matrix[0][0], max = matrix[0][0];

        for( int i = 0; i < matrix.length; i++ ){

            for( int j = 0; j < matrix[i].length; j++){

                if ( matrix[i][j] < min){
                    min = matrix[i][j];
                }
                else if( matrix[i][j] > max) {

                    max = matrix[i][j];
                }
            }


        }

        return new int[] {min, max};
    }
}

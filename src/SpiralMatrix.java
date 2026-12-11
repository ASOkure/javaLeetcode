import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {

    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int top = 0, bottom = matrix.length - 1;
        int left = 0, right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {

            // RIGHT: fixed row = top, c moves left → right
            for (int c = left; c <= right; c++) res.add(matrix[top][c]);
            top++;

            // DOWN: fixed col = right, r moves top → bottom
            for (int r = top; r <= bottom; r++) res.add(matrix[r][right]);
            right--;

            // LEFT: fixed row = bottom, c moves right → left
            if (top <= bottom) {
                for (int c = right; c >= left; c--) res.add(matrix[bottom][c]);
                bottom--;
            }

            // UP: fixed col = left, r moves bottom → top
            if (left <= right) {
                for (int r = bottom; r >= top; r--) res.add(matrix[r][left]);
                left++;
            }
        }
        return res;
    }
}

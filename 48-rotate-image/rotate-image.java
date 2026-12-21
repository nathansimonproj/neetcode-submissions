class Solution {
    public void rotate(int[][] matrix) {
        
        int l = 0;
        int r = matrix.length - 1;

        while(l <= r) {
            //submatrices

            int t = l;
            int b = r;

            for(int i = 0; i < r - l; i++) {

                int temp = matrix[t][l + i];

                matrix[t][l + i] = matrix[b - i][l];

                matrix[b - i][l] = matrix[b][r - i];

                matrix[b][r - i] = matrix[t + i][r];

                matrix[t + i][r] = temp;

            }

            l++;
            r--;
        }
    }
}

/*

    l 0
    t 0

    r 3
    b 3

    t l --> temp

    b, l --> t l

    b, r --> b l

    t, r --> b r

    temp --> t, r



    we allocate l, r, t, b

    and we loop from l to r, or t to b
    
    push one corner into a temp

    move the others

    push the temp in

        move l, r, t, b ptrs in accordingly and then we do that matrix

        we're always j modifying the outer layer of a matrix, move the ptrs to inner layers to be a new matrix

    

*/
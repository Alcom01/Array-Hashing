# Problem


## Solution
Solution

***Step 1 – Data structure***

We need a way to detect duplicates across rows, columns, and boxes efficiently.
We’ll use a `HashSet`, storing encoded strings like:

**"5 at row 0"**

**"5 at column 3"**

**"5 at sub-box 1,2"**

If we ever fail to add one of these, it means the number already exists → Sudoku is `invalid`.

***Step 2 – Traverse board***

Loop through each cell (row, col) of the board:

Skip if it’s a '.'.

Try to add its three encodings (row, column, sub-box) to the set.

If any add fails, return false immediately.

***Step 3 – Final check***

If we finish scanning without duplicates, return true.




## Code Implementation

```java
 public boolean isValidSudoku(char[][] board) {
    Set<String> seen = new HashSet<>();

    for(int rows = 0; rows  < 9; rows++){
        for(int columns = 0; columns < 9; columns++){
            char num = board[rows][columns];

            if( num != '.') {
                if(!seen.add(num + "at row "+ rows) ||
                        !seen.add(num + "at column "+ columns) ||
                        !seen.add(num + "at sub-box "+ (rows/3)+ "," + (columns/3))){
                    return false;

                }
            }
        }
    }
    return true;

}
````
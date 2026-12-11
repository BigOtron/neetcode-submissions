class Solution {
    public boolean isValidSudoku(char[][] board) {
        List<Set<Integer>> rows = new ArrayList<>(9);
        List<Set<Integer>> columns = new ArrayList<>(9);
        List<Set<Integer>> grids = new ArrayList<>(9);
        for (int i = 0; i < 9; i++) {
            rows.add(new HashSet<>());
            columns.add(new HashSet<>());
            grids.add(new HashSet<>());
        } // O(n)

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] != '.') {
                    int num = (int) (board[i][j] - '0');
                    if (!rows.get(i).add(num)) {
                        return false;
                    } // O(1)

                    if (!columns.get(j).add(num)) {
                        return false;
                    } // O(1)

                    if (i < 3 && j < 3) {
                        if (!grids.get(0).add(num)) {
                            return false;
                        }
                    } else if (i < 3 && j < 6) {
                        if (!grids.get(1).add(num)) {
                            return false;
                        }
                    } else if (i < 3 && j < 9) {
                        if (!grids.get(2).add(num)) {
                            return false;
                        }
                    } else if (i < 6 && j < 3) {
                        if (!grids.get(3).add(num)) {
                            return false;
                        }
                    } else if (i < 6 && j < 6) {
                        if (!grids.get(4).add(num)) {
                            return false;
                        }
                    } else if (i < 6 && j < 9) {
                        if (!grids.get(5).add(num)) {
                            return false;
                        }
                    } else if (i < 9 && j < 3) {
                        if (!grids.get(6).add(num)) {
                            return false;
                        }
                    } else if (i < 9 && j < 6) {
                        if (!grids.get(7).add(num)) {
                            return false;
                        }
                    } else if (i < 9 && j < 9) {
                        if (!grids.get(8).add(num)) {
                            return false;
                        }
                    }
                }

            }
        } // O(1) -> constant because loop will run at most 81 times

        return true;
    }
}

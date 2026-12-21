class Solution {
    private Boolean[][][] memo;
    private static final int OFFSET = 1000;
    public boolean possiblyEquals(String s1, String s2) {
        memo = new Boolean[s1.length() + 1][s2.length() + 1][OFFSET * 2 + 1];
        return dfs(s1, s2, 0, 0, 0);
    }
    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        int n1 = s1.length(), n2 = s2.length();
        if (i == n1 && j == n2) {
            return diff == 0;
        }
        int idx = diff + OFFSET;
        if (memo[i][j][idx] != null) {
            return memo[i][j][idx];
        }

        boolean ans = false;
        if (i < n1 && Character.isDigit(s1.charAt(i))) {
            int val = 0;
            for (int k = i; k < Math.min(i + 3, n1); k++) {
                char c = s1.charAt(k);
                if (!Character.isDigit(c)) break;
                val = val * 10 + (c - '0');
                if (dfs(s1, s2, k + 1, j, diff + val)) {
                    ans = true;
                    break;
                }
            }
        }
        else if (j < n2 && Character.isDigit(s2.charAt(j))) {
            int val = 0;
            for (int k = j; k < Math.min(j + 3, n2); k++) {
                char c = s2.charAt(k);
                if (!Character.isDigit(c)) break;
                val = val * 10 + (c - '0');
                if (dfs(s1, s2, i, k + 1, diff - val)) {
                    ans = true;
                    break;
                }
            }
        }
        else {
            if (diff > 0 && j < n2) {
                ans = dfs(s1, s2, i, j + 1, diff - 1);
            } else if (diff < 0 && i < n1) {
                ans = dfs(s1, s2, i + 1, j, diff + 1);
            } else if (diff == 0 && i < n1 && j < n2 && s1.charAt(i) == s2.charAt(j)) {
                ans = dfs(s1, s2, i + 1, j + 1, 0);
            }
        }
        return memo[i][j][idx] = ans;
    }
}
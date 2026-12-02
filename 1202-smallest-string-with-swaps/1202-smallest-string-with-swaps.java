class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();

        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (List<Integer> pair : pairs) {
            adj.get(pair.get(0)).add(pair.get(1));
            adj.get(pair.get(1)).add(pair.get(0));
        }

        char[] ans = new char[n];
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;   
            List<Integer> idx = new ArrayList<>();
            dfs(i, adj, visited, idx);
            Collections.sort(idx);

            char[] chars = new char[idx.size()];
            for (int k = 0; k < chars.length; k++)
                chars[k] = s.charAt(idx.get(k));
            Arrays.sort(chars);

            for (int k = 0; k < chars.length; k++)
                ans[idx.get(k)] = chars[k];
        }

        return new String(ans);
    }

    private void dfs(int i, List<List<Integer>> adj, boolean[] visited, List<Integer> idx) {
        visited[i] = true;
        idx.add(i);
        for (int j : adj.get(i))
            if (!visited[j]) dfs(j, adj, visited, idx);
    }
}
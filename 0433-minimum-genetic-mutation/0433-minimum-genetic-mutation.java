class Solution {
    public int bfs(HashMap<String , List<String>> adj , String startGene , String endGene) {
        Queue<String> q = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();

        q.offer(startGene);
        visited.add(startGene);

        int level = 0;

        while(!q.isEmpty()) {
            int size = q.size();

            for(int i = 0 ; i < size ; i++) {
                String gene = q.poll();

                if(gene.equals(endGene)) {
                    return level;
                }

                for(String nextGene : adj.get(gene)) {
                    if(!visited.contains(nextGene)) {
                        visited.add(nextGene);
                        q.offer(nextGene);
                    }
                }
            }
            level++;
        }
        return -1;
    }

    public int minMutation(String startGene, String endGene, String[] bank) {
        ArrayList<String> genes = new ArrayList<>();

        for(int i = 0 ; i < bank.length ; i++) {
            genes.add(bank[i]);
        }

        if(!genes.contains(startGene)) {
            genes.add(startGene);
        }

        HashMap<String , List<String>> adj = new HashMap<>();

        for(String gene : genes) {
            adj.put(gene , new ArrayList<>());
        }

        for(int i = 0 ; i < genes.size()-1 ; i++) {
            for(int j = 0 ; j < genes.size() ; j++) {
                String str1 = genes.get(i);
                String str2 = genes.get(j);

                int change = 0;

                for(int k = 0 ; k < 8 ; k++) {
                    if(str1.charAt(k) != str2.charAt(k)) {
                        change++;
                    }
                }

                if(change == 1) {
                    adj.get(str1).add(str2);
                    adj.get(str2).add(str1);                }
            }
        }

        return bfs(adj , startGene , endGene);
    }
}
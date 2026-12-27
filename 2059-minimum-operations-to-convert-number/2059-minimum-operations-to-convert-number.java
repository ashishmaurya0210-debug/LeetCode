class Solution {
    class Pair {
        int step;
        int node;

        Pair(int step , int node) {
            this.step = step;
            this.node = node;
        }
    }

    public int minimumOperations(int[] nums, int start, int goal) {
        Queue<Pair> q = new LinkedList<>();
        
        int[] steps = new int[1001];
        Arrays.fill(steps , Integer.MAX_VALUE);

        steps[start] = 0;
        q.offer(new Pair(0 , start));

        while(!q.isEmpty()) {
            Pair currNode = q.poll();

            int step = currNode.step;
            int node = currNode.node;

            if(node == goal) {
                return step;
            }

            if(step > steps[node]) {
                continue;
            }

            for(int i = 0 ; i < nums.length ; i++) {
                int addOperation = (node + nums[i]);
                int subOperation = (node - nums[i]);
                int xorOperation = (node ^ nums[i]);

                if(addOperation == goal || subOperation == goal || xorOperation == goal) {
                    return step + 1;
                }

                if (addOperation >= 0 && addOperation <= 1000 && step + 1 < steps[addOperation]) {
                    steps[addOperation] = step + 1;
                    q.offer(new Pair(step + 1, addOperation));
                }

                if (subOperation >= 0 && subOperation <= 1000 && step + 1 < steps[subOperation]) {
                    steps[subOperation] = step + 1;
                    q.offer(new Pair(step + 1, subOperation));
                }

                if (xorOperation >= 0 && xorOperation <= 1000 && step + 1 < steps[xorOperation]) {
                    steps[xorOperation] = step + 1;
                    q.offer(new Pair(step + 1, xorOperation));
                }
            }
        }
        return -1;
    }
}
class StockSpanner {
    class Pair {
        int price;
        int span;

        Pair(int price , int span) {
            this.price = price;
            this.span = span;
        }
    }

    Stack<Pair> s;

    public StockSpanner() {
        s = new Stack<>();
    }
    
    public int next(int price) {
        int currentSpan = 1; 
        
        while (!s.isEmpty() && s.peek().price <= price) { 
            currentSpan += s.pop().span; 
        } 
        
        s.push(new Pair(price, currentSpan)); 
        
        return currentSpan;
        // if(s.isEmpty()) {
        //     s.push(new Pair(price , 1));
        // }

        // int currentSpan = s.peek().span + 1;

        // while(!s.isEmpty() && s.peek().price <= price) {
        //     s.pop();
        // }

        // if(s.isEmpty()) {
        //     s.push(new Pair(price , currentSpan + 1));
        //     continue;
        // }

        // s.push(new Pair(price , currentSpan - s.peek().span));

        // return s.peek().span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */
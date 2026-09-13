class Solution {
    public String simplifyPath(String path) {

        String[] arr = path.split("/");

        Stack<String> s = new Stack<>();

        for(int i = 0 ; i < arr.length ; i++) {

            String str = arr[i];

            if(str.equals("") || str.equals(".")) {
                continue;
            }

            if(str.equals("..")) {

                if(!s.isEmpty()) {
                    s.pop();
                }

            } else {
                s.push(str);
            }
        }

        StringBuilder sb = new StringBuilder();

        while(!s.isEmpty()) {
            sb.insert(0, "/" + s.pop());
        }

        if(sb.length() == 0) {
            return "/";
        }

        return sb.toString();
    }
}
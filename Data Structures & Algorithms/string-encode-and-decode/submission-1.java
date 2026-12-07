class Solution {

    public String encode(List<String> strs) {
        StringBuilder joiner = new StringBuilder();
        for( String str : strs) {
            joiner.append(str.length());
            joiner.append("#");
            joiner.append(str);
        }
        System.out.println(joiner.toString());
        return joiner.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int j=0;
        while(j < str.length()) {
            int k=j;
            while((str.charAt(k)) != '#') {
                k++;
            }
            int length = Integer.parseInt(str.substring(j, k));
            k++;
            result.add(str.substring(k, k+length));
            j=k+ length;
        }
        return result;
    }
}

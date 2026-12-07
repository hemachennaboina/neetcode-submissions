class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> finalResult = new ArrayList<List<String>>();
        Map<String,List<String>> result = new HashMap<String, List<String>>();
        for(String word : strs) {
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);
            result.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }
        finalResult.addAll(result.values());
        return finalResult;
    }
}

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String sorted = new String(arr);
            map.computeIfAbsent(sorted, key -> new ArrayList<>())
            .add(str);
        }
        List<List<String>> output = new ArrayList<>();
        for (List<String> group : map.values()) {
            output.add(group);
        }
        return output;
    }
}

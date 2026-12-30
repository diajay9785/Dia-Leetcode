class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashSet<String> set = new HashSet<>();
        ArrayList<String> ar = new ArrayList<>();
        for (String a : arr) {
            if (set.contains(a)) {
                ar.remove(a);
                continue;
            }
            set.add(a);
            ar.add(a);
        }
        return k <= ar.size() ? ar.get(k - 1) : "";
    }
}

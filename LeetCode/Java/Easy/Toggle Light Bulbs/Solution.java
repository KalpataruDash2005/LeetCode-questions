class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        for (int val : bulbs) {
            if (list.contains(val)) {
                list.remove(Integer.valueOf(val));
                continue;
            }
            list.add(val);
        }
        Collections.sort(list);
        return list;
    }
}

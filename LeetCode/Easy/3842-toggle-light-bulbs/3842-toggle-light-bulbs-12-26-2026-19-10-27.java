class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> ans = new HashSet<>();

        for (int bulb : bulbs) {
            if (!ans.add(bulb))
                ans.remove(bulb);
        }
        List<Integer> res = new ArrayList<>(ans);
        Collections.sort(res);

        return res;
    }
}
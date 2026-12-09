
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        Arrays.sort(candidates);

        List<List<Integer>> res = new ArrayList<>();
        List<Integer> list = new ArrayList<>();

        com(candidates, target, res, list, 0);

        return res;
    }

    void com(int[] candidates, int target,
             List<List<Integer>> res,
             List<Integer> list, int i) {

        if (target == 0) {
            res.add(new ArrayList<>(list));
            return;
        }

        for (int j = i; j < candidates.length; j++) {

            // Skip duplicates at the same recursion level
            if (j > i && candidates[j] == candidates[j - 1]) {
                continue;
            }

            // Since array is sorted
            if (candidates[j] > target) {
                break;
            }

            list.add(candidates[j]);

            // j+1 because each element can be used only once
            com(candidates, target - candidates[j],
                res, list, j + 1);

            // Backtracking
            list.remove(list.size() - 1);
        }
    }
}

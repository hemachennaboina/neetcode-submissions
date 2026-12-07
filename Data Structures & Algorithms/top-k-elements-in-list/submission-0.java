class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> result = new HashMap<>();
        int[] finalResult = new int[k];
        int count=0;
        int index = 0;
        for(int num: nums) {
            result.put(num, result.getOrDefault(num, 0)+1);
        }
        List<Integer>[] sortedBucket = new List[nums.length+1];

        for(Map.Entry<Integer, Integer> entrySet : result.entrySet()){
            int number = entrySet.getKey();
            int frequency = entrySet.getValue();
            if(sortedBucket[frequency] == null) {
                sortedBucket[frequency] = new ArrayList<>();
            }
            sortedBucket[frequency].add(number);
        }
    for(int frequency = sortedBucket.length-1;frequency>0 && index<k;frequency--) {
        if(sortedBucket[frequency]!= null) {
            for(int num : sortedBucket[frequency])  {                            
                    finalResult[index++] = num;
                    if(index == k)
                     break;

            }
        }
        
    }
    return finalResult;
    }
}

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int front = 1;
        int back = numbers.length;
        while (numbers[front-1] + numbers[back-1] != target){
            if (numbers[front-1] + numbers[back-1] > target){
                back--;
            }
            else{
                front++;
            }
        }
        return new int[] { front, back };
    }
}

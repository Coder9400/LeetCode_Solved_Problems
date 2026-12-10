class Solution {
    public char binarySearch(char[] letters, char target) {
        int s = 0;
        int e = letters.length - 1;
        int mid = 0;
        while(s<=e){
            mid = (s+e)/2;
            if(letters[mid]>target){
                e = mid-1;
            }
            else
                s = mid + 1;
        }
        if(s==letters.length){
            return letters[0];
        }
        return letters[s];
    }

    public char nextGreatestLetter(char[] letters, char target) {
        return binarySearch(letters, target);
    }
}
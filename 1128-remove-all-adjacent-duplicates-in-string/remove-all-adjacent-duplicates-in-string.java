class Solution{
    public String removeDuplicates(String s) {
        //using somewhat two pointer
        char[] arr = s.toCharArray();
        int write = 0;

        for (char c : arr) {
            if (write > 0 && arr[write - 1] == c) {
                write--;
            } else {
                arr[write++] = c;
            }
        }

        return new String(arr, 0, write);
    }
}
package org.example;

public class ReverseString {
    public String reverseString(String str) {
        if (str == null) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int left = 0;
        int right = charArray.length - 1;

        while (left < right) {
            char temp = charArray[left];
            charArray[left] = charArray[right];
            charArray[right] = temp;

            left++;
            right--; // Fixed: decrement right pointer instead of incrementing
        }
        return new String(charArray);
    }
}

📏 Length of Last Word
📌 Problem Description
Given a string s consisting of words and spaces, return the length of the last word in the string.

A word is defined as a maximal substring consisting of non-space characters only.

📥 Input
A string s (1 <= s.length <= 10⁴)
The string contains only English letters and spaces ' '.
There may be leading or trailing spaces, and multiple spaces between words.
📤 Output
An integer representing the length of the last word in the string.
✅ Examples

Example 1:
Input: s = "Hello World"
Output: 5
Explanation: The last word is "World", which has length 5.

Example 2:
Input: s = "   fly me   to   the moon  "
Output: 4
Explanation: The last word is "moon", which has length 4.

Example 3:
Input: s = "luffy is still joyboy"
Output: 6
Explanation: The last word is "joyboy", which has length 6.

Complexity
Time Complexity: O(n)
Space Complexity: O(1)
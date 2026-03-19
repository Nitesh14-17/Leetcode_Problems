/*Write a function to find the longest common prefix string amongst an array of strings.

If there is no common prefix, return an empty string "".

 

Example 1:

Input: strs = ["flower","flow","flight"]
Output: "fl" */
class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs.length == 0)
      return "";

    for (int i = 0; i < strs[0].length(); ++i)
      for (int j = 1; j < strs.length; ++j)
        if (i == strs[j].length()||strs[j].charAt(i)!=strs[0].charAt(i))
          return strs[0].substring(0, i);

    return strs[0];
  }
}

import java.util.*;

public class Group_Anagram {

    // Helper method to generate a key from the string
    private static String generateKey(String str) {
        // Create an array of 26 elements to represent each letter of the alphabet
        int[] charCount = new int[26];

        // Traverse the string and increase the count of characters
        for (char c : str.toCharArray()) {
            charCount[c - 'a']++;
        }

        // Convert this array into a string key
        StringBuilder keyBuilder = new StringBuilder();
        for (int count : charCount) {
            keyBuilder.append(count).append("#"); // Separate counts with a special character
        }

        return keyBuilder.toString(); // This key represents the character count pattern of the string
    }

    // Method to group anagrams
    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramMap = new HashMap<>();

        for (String str : strs) {
            String key = generateKey(str); // Get the key for the current string

            // Add the string to the correct group in the map
            if (!anagramMap.containsKey(key)) {
                anagramMap.put(key, new ArrayList<>());
            }
            anagramMap.get(key).add(str);
        }

        // Convert the map values (which are lists of anagrams) to a list of lists
        List<List<String>> groupedAnagrams = new ArrayList<>(anagramMap.values());

        // Return the result as a list of lists
        return groupedAnagrams;
    }

    public static void main(String[] args) {
        // Sample input
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};

        // Grouping anagrams
        List<List<String>> groupedAnagrams = groupAnagrams(strs);

        // Printing the result
        System.out.println(groupedAnagrams);
    }
}


package org.example;

import java.util.Arrays;

public final class TextAnalyzer {

    // Private constructor to prevent instantiation
    private TextAnalyzer() {
    }

    /**
     * Analyze the given text and return a TextAnalysisResult.
     * <p>
     * Rules recap:
     * - Words are separated by one or more whitespace characters.
     * - Character count excludes all whitespace characters.
     * - Longest word is the first longest by length. If no words, it is null.
     * - Average word length = characterCountExcludingWhitespace / (double) wordCount.
     * If wordCount == 0, average is 0.0.
     * <p>
     * Edge cases:
     * - null, empty string, and whitespace-only string should yield:
     * wordCount = 0, charCount = 0, longestWord = null, average = 0.0
     */
    public static TextAnalysisResult analyze(String text) {
        // TODO: implement this method according to the specification.
        // Hints:
        // - Handle null / empty / whitespace-only first.
        // - Use text.trim().split("\\s+") to get words (if there are any).
        // - Use Character.isWhitespace(ch) to count non-whitespace characters.
        // - Track the longest word while iterating over the words array.
        // - Be careful with integer division when computing the average.


        TextAnalysisResult obj = new TextAnalysisResult(0,0,null,0.0);

        if (text == null || text.trim().isEmpty()) {
            return obj;
        }

        String[] arr = text.trim().split("\\s+");

        Arrays.stream(arr).forEach(System.out::println);

        int wordCount = arr.length;


        int charCount = 0;
        for (char c : text.toCharArray())
            if(!Character.isWhitespace(c)){
                charCount++;
            }
        System.out.println(charCount);


        String longestWord = arr[0];
        for (String word : arr) {
            if (word.length() > longestWord.length()) {
                longestWord = word;
            }
        }
        System.out.println(longestWord);

        double temp = 0.0; // nr of chars in the text

        for (String word : arr) {
            temp += word.length();
        }

        Double averageWordLength = temp / arr.length;
        System.out.println(averageWordLength);

        double x = (double) charCount /arr.length;  //mai usor
        System.out.println(x);

        TextAnalysisResult textAnalysisResult = new TextAnalysisResult(wordCount, charCount, longestWord, averageWordLength);

        return textAnalysisResult;
    }
}



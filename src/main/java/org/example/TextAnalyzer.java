package org.example;

public final class TextAnalyzer {

    // Private constructor to prevent instantiation
    private TextAnalyzer() {
    }

    /**
     * Analyze the given text and return a TextAnalysisResult.
     *
     * Rules recap:
     * - Words are separated by one or more whitespace characters.
     * - Character count excludes all whitespace characters.
     * - Longest word is the first longest by length. If no words, it is null.
     * - Average word length = characterCountExcludingWhitespace / (double) wordCount.
     *   If wordCount == 0, average is 0.0.
     *
     * Edge cases:
     * - null, empty string, and whitespace-only string should yield:
     *   wordCount = 0, charCount = 0, longestWord = null, average = 0.0
     */
    public static TextAnalysisResult analyze(String text) {
        // TODO: implement this method according to the specification.
        // Hints:
        // - Handle null / empty / whitespace-only first.
        // - Use text.trim().split("\\s+") to get words (if there are any).
        // - Use Character.isWhitespace(ch) to count non-whitespace characters.
        // - Track the longest word while iterating over the words array.
        // - Be careful with integer division when computing the average.
        throw new UnsupportedOperationException("Not implemented yet");
    }
}



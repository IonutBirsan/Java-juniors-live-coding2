# java-juniors-live-coding

Goal:
Implement a small text analysis utility in Java.
Business Problem
You need to analyze a block of text and calculate some basic statistics:
Given an input String text, you must compute:
1.	Word count
2.	Character count (excluding whitespace)
3.	The longest word
4.	Average word length
The results should be returned as a TextAnalysisResult object.

Definitions & Rules
1.	Words
o	A word is any sequence of characters separated by one or more whitespace characters.
o	We do not strip punctuation.
	Example: "Hello," and "world!" are counted as words.
2.	Word Count
o	Number of words as defined above.
o	If the string is null, empty, or contains only whitespace, the word count is 0.
3.	Character Count (excluding whitespace)
o	Count all characters in the string except whitespace characters (Character.isWhitespace(ch)).
o	Example: "Hello world"
	Raw length = 12
	Whitespace characters: 2 spaces
	Character count (excluding whitespace) = 10.
4.	Longest Word
o	Among all words, the one with the greatest length (based on String.length()).
o	If there is a tie, return the first longest word encountered.
o	If the input string is null, empty, or whitespace-only, the longest word is null.
5.	Average Word Length
o	Defined as:
averageWordLength = characterCountExcludingWhitespace / (double) wordCount
o	If wordCount == 0, average word length is 0.0.
6.	Input Edge Cases
o	null → treat as no text.
o	"" (empty) → treat as no text.
o	Whitespace only (e.g. " \n\t") → treat as no text.

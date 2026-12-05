# Autocomplete Two Approaches - Zoya Pryszlak
Build an autocomplete system in Java using two different data structures. Both versions must store words and their frequencies, find words that begin with a prefix, and return suggestions in the same order.


Java Version 27.0.1

Compile and Run Instructions: idrk what this means

# File Descriptions

## MapAutocomplete.java
Uses a HashMap<String, Interger> to organize the words and their frequencies.

## ArrayLinkedListAutocomplete.java
Uses an array of singly linked lists to organize the words and their frequencies. Each node contains the variables String word, int frequency, and Node next.

#  Tester.java
Runs through and tests every method to see if they pass or fail.

**Inputs for each Approach**
>autocomplete("ap", 3)
>autocomplete("ba", 2)
>autocomplete("zzz", 5)
>autocomplete("", 2)
>getFrequency("app")
>selectWord("apple")
>selectWord("apricot")

# Instructions for Runnng Tests
Run Tester.java.
The file should show which methods are being tested and whether or not the test passed. At the end it tells you how many total tests were passed.

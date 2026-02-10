package org.example;

/*
In this kata you are required to, given a string, replace every letter with its position in the alphabet.
If anything in the text isn't a letter, ignore it and don't return it.
"a" = 1, "b" = 2, etc.
*/

public class Main {
    static void main() {
            System.out.println(alphabetPosition("This is some more text"));
        }

    static String alphabetPosition(String text) {
        text = text.toLowerCase();
        String result = "";
        for(char letter : text.toCharArray()) {
            if(letter >= 'a' && letter <= 'z') {
                result += ((int) letter - 'a' + 1) + " ";
            }
        }
        if(result.isEmpty()) {
            return "";
        }
        return result.strip();
    }
}

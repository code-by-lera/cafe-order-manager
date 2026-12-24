package service;

import model.Review;

import java.util.ArrayList;

public class ReviewManager {
    private ArrayList<Review> reviews = new ArrayList<>();

    public void addReview(String email, String text){
        reviews.add(new Review(email, text));
    }

    public ArrayList<Review> getReviews(){
        return new ArrayList<>(reviews);
    }

    public Review getReview(int number){
        if (number < 1 || number > reviews.size()) {
            throw new IllegalArgumentException("No such review!");
        }
        return reviews.get(number - 1);
    }

    public ArrayList<Review> searchByWord(String word){
        if(word == null || word.isBlank()){
            throw new IllegalArgumentException("A word cannot be null or blank!");
        }
        ArrayList<Review> matches = new ArrayList<>();
        String target = word.trim().toLowerCase();
        for (int i = 0; i < reviews.size(); i++){
            Review current = reviews.get(i);
            String text = current.getText().toLowerCase();
            if(text.contains(target)){
                matches.add(current);
            }
        }
        return matches;
    }

    public static int countCharacters(String text){
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if(!Character.isWhitespace(c)){
                count++;
            }
        }
        return count;
    }

    public static int countWords(String text){
        int count = 0;
        boolean inWord = false;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isWhitespace(c)) {
                inWord = false;
            } else if (!inWord) {
                inWord = true;
                count++;
            }
        }
        return count;
    }

    public static int countVowels(String text){
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = Character.toLowerCase(text.charAt(i));
            if("aeoui".contains(String.valueOf(c))){
                count++;
            }

        }
        return count;
    }

    public static int countDigits(String text){
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if(Character.isDigit(c)){
                count++;
            }
        }
        return count;
    }

    public static char frequentLetter(String text){
        int[] counts = new int[26];
        for (char c : text.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                counts[c - 'a']++;
            }
        }
        int best = 0;
        for (int i = 1; i < 26; i++) {
            if (counts[i] > counts[best]) {
                best = i;
            }
        }
        return counts[best] == 0 ? '?' : (char) ('a' + best);
    }
}

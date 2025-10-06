package com.pluralsight;

import java.util.Scanner;

public class FamousQuotes {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String[] favoriteQuotes = new String[10];

        favoriteQuotes[0] = "The only way to do great work is to love what you do.";
        favoriteQuotes[1] = "Two things are infinite: the universe and human stupidity; and I'm not sure about the universe.";
        favoriteQuotes[2] = "Be the change that you wish to see in the world.";
        favoriteQuotes[3] = "The mind is everything. What you think you become.";
        favoriteQuotes[4] = "Where there is kindness, there is goodness. And where there is goodness, there is magic.";
        favoriteQuotes[5] = "If you look at what you have in life, you'll always have more. If you look at what you don't have, you'll never have enough.";
        favoriteQuotes[6] = "I have not failed. I've just found 10,000 ways that won't work.";
        favoriteQuotes[7] = "The future belongs to those who believe in the beauty of their dreams.";
        favoriteQuotes[8] = "Darkness cannot drive out darkness: only light can do that. Hate cannot drive out hate: only love can do that.";
        favoriteQuotes[9] = "It does not do to dwell on dreams and forget to live.";
        boolean done = false;
        while(!done) {
        try{
            System.out.println("Please pick a number between 1 - 10");
            System.out.println("Your quote is: " + favoriteQuotes[in.nextInt() - 1]);
            in.nextLine();
            System.out.println("Do you want to try one more time?(yes/no)");
            if(in.nextLine().equalsIgnoreCase("no")){
                done = true;
            }
        } catch (Exception ex) {
            System.out.println("Please pick number between 1-10 ONLY!");
            System.out.println("Do you want to try one more time?(yes/no)");
            if(in.nextLine().equalsIgnoreCase("no")){
                done = true;
            }
        }
        }
        System.out.println("Thank you for using this application!");
    }
}

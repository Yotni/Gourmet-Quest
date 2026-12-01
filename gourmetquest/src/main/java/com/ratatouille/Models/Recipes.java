package com.ratatouille.Models;

import java.util.*;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ratatouille.App;

@JsonIgnoreProperties({"id", "image"})
public class Recipes {

    Scanner scanner = new Scanner(System.in);
    
    private  String name;
    private List<String> ingredients;
    private List<String> instructions;
    private int prepTimeMinutes;
    private int cookTimeMinutes;
    private int servings;
    private String difficulty;
    private List<String> cuisine;
    private int caloriesPerServing;
    private List<String> tags;
    private List<String> mealType;
    @JsonProperty("Url")
    private String Url;

    Recipes(){}

    Recipes(String name, List<String> ingredients, List<String> instructions, int prepTimeMinutes, int cookTimeMinutes,
        int servings, String difficulty, List<String> cuisine, int caloriesPerServing, List<String> tags, List<String> mealTypes, String Url) {

            this.name = name;
            this.ingredients = ingredients;
            this.instructions = instructions;
            this.prepTimeMinutes = prepTimeMinutes;
            this.cookTimeMinutes = cookTimeMinutes;
            this.servings = servings;
            this.difficulty = difficulty;
            this.cuisine = cuisine;
            this.caloriesPerServing = caloriesPerServing;
            this.tags = tags;
            this.mealType = mealTypes;
            this.Url = Url;
     }

    // Getters
    public String getName () {
        return name;
    }
    public List<String> getIngredients () {
        return ingredients;
    }
    public List<String> getInstructions () {
        return instructions;
    }
    public int getPrepTimeMinutes (){
        return prepTimeMinutes;
    }
    public int getcookTimeMinutes (){
        return cookTimeMinutes;
    }
    public int getservings (){
        return servings;
    }
    public String getDifficulty (){
        return difficulty;
    }
    public List<String> getCuisine (){
        return cuisine;
    }
    public int getCaloriesPerServing(){
        return caloriesPerServing;
    }
    public List<String> getTags (){
        return tags;
    }
    public List<String> getMealType (){
        return mealType;
    }
    @JsonProperty("Url")
    public String getUrl () {
       return Url; 
    }
    
    public void DisplayFood(){
        App.clearScreen();
        while (true) {
            int i = 1;
            int j = 1;
            
            System.out.println("Name: " + name);
            String clickableLink = "\033]8;;" + Url + "\033\\" + Url + "\033]8;;\033\\";
        
            System.out.println("URL : " + clickableLink);
            System.out.println("Origin: " + cuisine);
            System.out.println("Difficulty: " + difficulty);
            
            System.out.print("Tags: ");
            for (String tag : tags) {System.out.print("[" + tag + "] ");}

            System.out.print("\nMeal Type: ");
            for (String type : mealType){System.out.print("[" + type + "] ");}

            System.out.println("\nPreparation Time: " + prepTimeMinutes + " minutes");
            System.out.println("Cooking Time: " + cookTimeMinutes + " minutes");
            System.out.println("Per Serving:" + servings);
            System.out.println("Calorie Per Serving: " + caloriesPerServing);
            System.out.println("-".repeat(30));
            System.out.println("Ingredients: ");
            for(String ingredient : ingredients){
                System.out.println(i +" - " + ingredient);
                i++;
            }
            System.out.println("-".repeat(30));
            System.out.println("Method: " );
            for(String steps : instructions){
                System.out.println("Step " + j + ":\n" +" \t- " + steps);
                j++;
            }
            
            System.out.print("Do you want to go back [X to exit]: ");
            String toExit = scanner.nextLine();

            if (toExit.equalsIgnoreCase("x")) {
                break;
            }
            else {
                App.handleError();
                continue;
            }
            
        }
        
    }
}


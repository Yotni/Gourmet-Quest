package com.ratatouille.Models;

import java.util.*;

import com.ratatouille.App;

public class MeatProduct extends FoodCategories{

    Scanner scanner = new Scanner(System.in);

    //https://www.onlyfoods.net/category/meat
    public static List<String> ListOfLandMeats = List.of("Pork", "Beef", "Veal", "Mutton", "Lamb", "Chicken", "Duck", "Turkey", "Goose", 
    "Pheasant", "Quail", "Rabbit", "Venison", "Egg"
);
                                                        
    //https://www.onlyfoods.net/category/meat
    public static List<String> ListOfFishes = List.of("Salmon", "Cod", "Fish Fillet", "Tuna", "Anchovies", "Haddock", "Trout", "Bass", "Mackerel", "Sardines", "Tilapia", "Catfish", "Milkfish", 
    "Herring", "Snapper", "Grouper","Tuyo",
    //fish at top ^
    // Crustaceans 
    "Lobster", "Crab", "Prawn", "Shrimp",

    // Shellfish
    "Mussels", "Scallops", "Oysters", "Clams", "Squid", "Octopus"
    );

    //https://www.onlyfoods.net/cured-meats
    public static List<String> ListOfProcessedMeats = List.of("Bacon", "Ham", "Salami", "Sausage", "Chorizo", "Meatloaf", "Hotdog", "Pepperoni", 
    "Corned Beef", "Pastrami", "Spam", "Tocino", "Longganisa", "Beef Jerky", "Vienna Sausage"
    );

    List<String> landMeats;
    List<String> fishes;
    List<String> processedMeats;

    public MeatProduct() {
        this.landMeats = new ArrayList<> ();
        this.fishes = new ArrayList<> ();
        this.processedMeats = new ArrayList<> ();

    }

    @Override
    public void gatherIngredients() {
        App.clearScreen();
        Meat: while (true) {
            System.out.println("What do you want to butcher? [X to Exit]");
            System.out.println("[1] Land meat \n[2] Fishes \n[3] Process meat");
            System.out.println("-".repeat(30));
            System.out.print("Select an option: ");
            String meatProductPath = scanner.nextLine();

            switch (meatProductPath.toLowerCase()) {
                case "1":
                    CategoriesPrintFormat(ListOfLandMeats);
                    ingredientList = ListOfLandMeats;
                    break;
                case "2":
                    CategoriesPrintFormat(ListOfFishes);
                    ingredientList = ListOfFishes;
                    break;
                case "3":
                    CategoriesPrintFormat(ListOfProcessedMeats);
                    ingredientList = ListOfProcessedMeats;
                    break;
                case "x":
                    break Meat;
            
                default:
                    App.handleError();
                    continue;
            }
            gatheringIngredients (meatProductPath, ingredientList);
            App.clearScreen();
        }
    }

    @Override
    protected boolean isduplicate(String ingredient) {
        if (landMeats.contains(ingredient) || fishes.contains(ingredient) || processedMeats.contains(ingredient)) {
            return true;
        }
        return false;
    }

    @Override
    protected void appendtoList (String ingredientPath, String ingredient) {
        if (ingredientPath.equals("1")) {
            landMeats.add(ingredient);
        }
        else if (ingredientPath.equals("2")) {
                    fishes.add(ingredient);
        }
        else {
            processedMeats.add(ingredient);
        }
        System.out.println ("The ingredient " + ingredient + " is added on the list");
    }


    // getters methods
    public List<String> getLandMeats() {
        return landMeats;
    }
    public List<String> getFishes() {
        return fishes;
    }
    public List<String> getProcessedMeats() {
        return processedMeats;
    }
}
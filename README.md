<h1 align="center">
  Gourmet-Quest
</h1>

<p align="center">
  <b>A Java-Based Recipe Discovery and Management Application</b><br>
  <i>Find recipes and search with the ingredients you already have.</i>
</p>

---

## About the Project

**GourmetQuest** is a Java-based recipe discovery and management application that helps users decide what to cook using the ingredients they already have at home.

Choosing what to prepare can be difficult, especially when users are unsure how to use the ingredients available in their kitchen. Searching through printed recipe books or browsing recipes one by one can take time. It may also lead to unnecessary grocery trips or ingredients being left unused.

GourmetQuest addresses this problem by allowing users to search for recipes by dish name or filter recipes according to available ingredients. Users can also save recipes they want to revisit, add selected recipes to a to-do list, and discover meal ideas through a random recipe feature.

The application is developed using Java and Object-Oriented Programming principles. Recipe information is stored in JSON files and mapped to Java objects with the help of the Jackson library. Maven is used to manage the project's structure and dependencies.

### Project Objectives

The main objective of GourmetQuest is to develop a Java-based application that provides users with an intuitive and efficient way to discover and manage recipes.

Specifically, the project aims to:

- Allow users to search for recipes by entering the name of a dish.
- Help users find recipes based on the ingredients available to them.
- Provide ingredient filtering that can match all selected ingredients or at least one selected ingredient.
- Allow users to save recipes for easier access.
- Provide a to-do list where users can keep track of recipes they plan to cook.
- Help users discover meal ideas through a random recipe generator based on their preferred meal type.

---

## Key Features

GourmetQuest provides the following functionalities:

| Feature | Description |
| --- | --- |
| **Search by Recipe Name** | Allows users to find a recipe by entering the name of a dish. |
| **Ingredient-Based Search** | Filters recipes according to the ingredients entered or selected by the user. |
| **All / Any Ingredient Matching** | Lets users choose whether a recipe must contain all selected ingredients or at least one of them. |
| **Saved Recipes** | Allows users to keep recipes they are interested in so they can access them again without searching repeatedly. |
| **Recipe To-Do List** | Lets users add saved recipes to a list of dishes they plan to cook. |
| **Random Recipe Generator** | Suggests a random recipe based on the user's selected meal type. |
| **Meal Type Selection** | Organizes random recipe discovery around breakfast, lunch, dinner, dessert, or appetizer. |
| **Recipe Information** | Displays recipe details such as ingredients, instructions, preparation time, cooking time, servings, difficulty, cuisine, and other available information. |
| **JSON Data Storage** | Keeps recipe data in JSON files that can be loaded and converted into Java objects. |

---

## Target Users

GourmetQuest is intended for people who want a convenient way to find recipes and organize the meals they plan to prepare.

| Target User | How They Can Use the System |
| --- | --- |
| **Parents** | Can look for meals using ingredients already available at home and explore other dishes they can prepare for their household. |
| **Students** | Can search for meals based on food preferences or ingredients they currently have available. |
| **Amateur Cooks** | Can discover new dishes and follow their listed ingredients and step-by-step cooking instructions to explore different recipes. |

---

## Object-Oriented Programming Principles

GourmetQuest applies the four fundamental principles of Object-Oriented Programming (OOP) to organize its classes, manage ingredient categories, and handle recipe information.

| OOP Principle | Application in GourmetQuest |
| --- | --- |
| **Encapsulation** | Keeps recipe attributes, such as ingredients and instructions, private. Getter methods provide controlled access to these attributes instead of allowing direct access from outside the class. |
| **Inheritance** | Uses `FoodCategories` as a parent class for ingredient category classes such as `Produced`, `Meatproduct`, `HerbsSpices`, `OilCondiments`, `Dairy`, and `Pantry`. These child classes reuse the common structure defined by the parent class. |
| **Polymorphism** | Allows child ingredient category classes to provide their own implementations of methods such as `gatherIngredient()` and `isDuplicate()`. |
| **Abstraction** | Uses the abstract `FoodCategories` class to define common methods that its child classes implement according to their ingredient categories. |

### Other Java Concepts Applied

Aside from the four fundamental OOP principles, GourmetQuest also demonstrates other Java programming concepts.

| Programming Concept | Application in GourmetQuest |
| --- | --- |
| **Classes and Objects** | Represents recipes and ingredient categories through Java classes. Each recipe loaded from the JSON data can be represented as a `Recipes` object. |
| **Methods** | Uses methods such as `gatherIngredients()`, `isDuplicate()`, `appendtoList()`, and `displayFood()` to organize tasks into separate operations. |
| **Exception Handling** | Uses `try-catch` blocks to handle possible errors, such as missing files, invalid JSON data, and incorrect user input. |
| **Lists and ArrayLists** | Organizes collections of recipes, ingredients, and instructions. |
| **File Handling** | Reads recipe information from JSON files and handles the project's saved recipe and to-do-list data files. |
| **JSON Deserialization** | Uses Jackson's `ObjectMapper` to convert JSON recipe data into Java objects. |
| **Maven Build Tool** | Uses `pom.xml` to manage project configuration and external dependencies. |

---

## Project Structure

GourmetQuest separates its Java source code, recipe data, and Maven configuration. The following is a general representation of the project files and classes described in the project proposal and current data-file naming.

```text
Gourmet-Quest/
├── .vscode/
├── gourmetquest/
│   ├── src/
│   │   ├── main/
│   │   │   └── java/
│   │   │       └── com/
│   │   │           └── ratatouille/
│   │   │               ├── Data/
│   │   │               │   └── RecipesData.json
│   │   │               ├── Models/
│   │   │               ├── App.java
│   │   │               └── FileHandler.java
│   │   └── test/
│   │       └── java/
│   │           └── com/
│   │               └── ratatouille/
│   ├── pom.xml
│   
├── .gitignore
└── README.md
```

### Main Classes

| Class | Purpose |
| --- | --- |
| **`Main`** | Serves as the program's entry point and handles main menu. |
| **`GourmetQuest`** | Handles the sub menu, application flow, and recipe search or filtering operations. |
| **`FileHandler`** | Loads and reads JSON recipe data and converts it into Java objects using Jackson. |
| **`Recipes`** | Represents recipe information and provides getter methods for its attributes. |
| **`FoodCategories`** | Abstract parent class that defines shared ingredient-category behavior. |
| **`Produced`** | Handles ingredient collection and filtering for fruits and vegetables. |
| **`Meatproduct`** | Handles ingredient collection and filtering for meat-related ingredients, including land meats, fish, and processed meats. |
| **`HerbsSpices`** | Handles ingredient collection and filtering for herbs and spices. |
| **`OilCondiments`** | Handles ingredient collection and filtering for oils, sauces, and condiments. |
| **`Dairy`** | Handles ingredient collection and filtering for milk, butter, cheese, and cream. |
| **`Pantry`** | Handles ingredient collection and filtering for grains, canned foods, and baking staples. |

---

## Technologies Used

| Technology | Purpose |
| --- | --- |
| **Java** | Main programming language used to develop the application. |
| **Maven** | Manages the project build configuration and dependencies through `pom.xml`. |
| **Jackson Library** | Uses `ObjectMapper` to deserialize JSON recipe data into Java objects. |
| **JSON** | Stores recipe information and related recipe-list data. |
| **Java Collections Framework** | Uses `List` and related collection classes to organize recipes and ingredients. |
| **Java Exception Handling** | Handles file-reading, JSON-processing, and invalid-input errors. |
| **Git and GitHub** | Support version control and collaborative project development. |

---

## How to Run the Program

### Prerequisites

Before running GourmetQuest, make sure you have:

- A Java Development Kit (JDK) compatible with the Java version configured in `pom.xml`.
- Apache Maven installed, or a Java IDE with Maven support.
- The GourmetQuest project folder, including its `pom.xml` and required data files.
- IDE Called Visual Studio Code to access the terminal.

Using an IDE:

1. Clone or download the GourmetQuest repository.
2. Open the project folder in your preferred Java IDE.
3. Allow the IDE to load or import the Maven project and its dependencies.
4. Locate `Main.java` in the source folder.
5. Make sure the required JSON data files are present in their expected locations.
6. Run the `Main` class.

---

## System Workflow

The general operation of GourmetQuest follows this process:

1. The user launches the application.
2. The program loads the available recipe data from the JSON file.
3. Jackson converts the JSON data into Java recipe objects.
4. The user chooses a feature from the main menu.
5. The user can search by recipe name, filter recipes using available ingredients, view saved recipes, open the recipe to-do list, or discover a random recipe.
6. For ingredient filtering, the user chooses whether the search should match all selected ingredients or at least one.
7. The program displays the matching recipe or selected recipe information.
8. The user can save a recipe or add it to the to-do list, where supported by the application.
9. The user can return to the main menu or exit the program.

---

## Project Limitations

The project proposal identifies the main functions of GourmetQuest, but does not specify every implementation limitation. The following are practical limitations to review against the current version of the program:

- Recipe discovery depends on the recipes available in the JSON data files.
- Ingredient searches can only match ingredient information recorded in the recipe data.
- The application uses project JSON files for its recipe data rather than a centralized online recipe database.
- The usefulness of recipe results depends on the completeness and accuracy of the stored recipe information.

---

## Future Improvements

The following enhancements may be considered for future versions of GourmetQuest:

- Add more recipes and expand the available cuisines and meal categories.
- Provide additional search and filtering options.
- Improve recipe recommendations based on the ingredients users commonly have available.
- Add options for editing or organizing saved recipes and the recipe to-do list.
- Improve the user interface and make recipe information easier to browse.
- Consider an online recipe database or synchronization feature in a future version.

---

## Team Members and Contributions

The following contributions are based on the project proposal.

| Team Member | Assigned Contribution |
| --- | --- |
| **James Lawrence F. Macagaling** | Development of the abstract `FoodCategories` parent class, its child ingredient-category classes (such as `Produced` and `Meatproduct`), and the class responsible for mapping JSON recipe data. |
| **Elrrev Luis B. Libera** | Maven setup and `pom.xml`, `FileHandler` with Jackson, `Recipes` class, and GitHub repository management. |
| **Jhon Guillian E. Magtibay** | Main menu and `GourmetQuest` class, including the logic for searching and filtering recipes and ingredients. |

---

## Acknowledgment

We would like to thank our instructor for all of his help and advice during GourmetQuest's development.

We also thank Batangas State University for giving us the chance to use our understanding of object-oriented programming and Java programming to create a useful application.

Lastly, we would like to express our gratitude to all of the GourmetQuest team members who helped with the project's planning, programming, testing, and documentation.


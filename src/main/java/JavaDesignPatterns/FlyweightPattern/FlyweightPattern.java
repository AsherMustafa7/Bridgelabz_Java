package JavaDesignPatterns.FlyweightPattern;

/*
Flyweight Design Pattern (Category: Structural)
Demonstrates minimizing memory usage when rendering large numbers of similar objects
by separating shared immutable intrinsic state (TreeType) from unique extrinsic state
(x, y coordinates) and caching flyweights in a factory.

Hint =>
1. Create an immutable Flyweight class (TreeType) holding shared intrinsic state (name, color, texture).
2. Create a Flyweight Factory (TreeFactory) with a Map cache to reuse existing TreeType instances.
3. Create a Context class (Tree) holding unique extrinsic coordinates and a reference to a shared TreeType.
4. Create a Forest container that plants many trees via TreeFactory and renders them.
5. In main, plant multiple trees of repeated types and verify far fewer TreeType objects are allocated.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Flyweight class storing shared, immutable intrinsic state
class TreeType {
    // Species name shared across all trees of this type
    private final String name;
    // Foliage color shared across all trees of this type
    private final String color;
    // Bark/leaf texture shared across all trees of this type
    private final String texture;

    // Initializes immutable intrinsic properties
    public TreeType(String name, String color, String texture) {
        this.name = name;
        this.color = color;
        this.texture = texture;
    }

    // Draws the tree using its shared intrinsic state combined with extrinsic coordinates
    public void draw(int x, int y) {
        System.out.println("Drawing " + name + " tree [color=" + color
                + ", texture=" + texture + "] at (" + x + ", " + y + ")");
    }
}

// Flyweight Factory managing a cache of shared TreeType instances
class TreeFactory {
    // Cache mapping a composite key to a reusable TreeType flyweight
    private static final Map<String, TreeType> treeTypes = new HashMap<>();

    // Returns an existing TreeType from the cache or creates and caches a new one
    public static TreeType getTreeType(String name, String color, String texture) {
        String key = name + "_" + color + "_" + texture;
        TreeType type = treeTypes.get(key);
        if (type == null) {
            type = new TreeType(name, color, texture);
            treeTypes.put(key, type);
            System.out.println("[Factory] Created new Flyweight TreeType: " + key);
        }
        return type;
    }

    // Returns total number of unique Flyweight objects stored in memory
    public static int getCachedTypeCount() {
        return treeTypes.size();
    }
}

// Context class storing unique extrinsic state along with a shared Flyweight reference
class Tree {
    // Unique X coordinate on the map (extrinsic state)
    private final int x;
    // Unique Y coordinate on the map (extrinsic state)
    private final int y;
    // Reference to the shared Flyweight instance (intrinsic state)
    private final TreeType type;

    // Creates a Tree at (x, y) linked to a shared TreeType
    public Tree(int x, int y, TreeType type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }

    // Delegates rendering to the shared TreeType with this tree's coordinates
    public void draw() {
        type.draw(x, y);
    }
}

// Client container managing a collection of Tree contexts
class Forest {
    // List of all planted trees in the forest
    private final List<Tree> trees = new ArrayList<>();

    // Obtains a shared TreeType from the factory and plants a Tree at (x, y)
    public void plantTree(int x, int y, String name, String color, String texture) {
        TreeType type = TreeFactory.getTreeType(name, color, texture);
        trees.add(new Tree(x, y, type));
    }

    // Renders every tree in the forest
    public void render() {
        for (Tree tree : trees) {
            tree.draw();
        }
    }

    // Returns total number of trees planted
    public int getTotalTrees() {
        return trees.size();
    }
}

// Main class demonstrating the Flyweight Design Pattern
public class FlyweightPattern {
    public static void main(String[] args) {
        // Create a forest to plant multiple trees
        Forest forest = new Forest();

        // Plant 6 trees using only 2 distinct TreeType flyweights
        forest.plantTree(10, 20, "Oak", "Green", "RoughBark");
        forest.plantTree(15, 35, "Oak", "Green", "RoughBark");
        forest.plantTree(40, 50, "Oak", "Green", "RoughBark");
        forest.plantTree(25, 60, "Pine", "DarkGreen", "NeedleTexture");
        forest.plantTree(70, 80, "Pine", "DarkGreen", "NeedleTexture");
        forest.plantTree(90, 10, "Oak", "Green", "RoughBark");

        // Render all planted trees
        System.out.println("\n--- Rendering Forest ---");
        forest.render();

        // Confirm memory savings: 6 tree contexts sharing only 2 Flyweight instances
        System.out.println("\nTotal Trees Planted       : " + forest.getTotalTrees());
        System.out.println("Unique TreeType Flyweights: " + TreeFactory.getCachedTypeCount());
    }
}

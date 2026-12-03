package JavaDesignPatterns.CompositePattern;

/*
Composite Design Pattern (Category: Structural)
Demonstrates composing objects into tree structures to represent part-whole hierarchies
so clients can treat individual leaf objects (FileItem) and composite containers
(DirectoryItem) uniformly through a common interface.

Hint =>
1. Define a common Component interface (FileSystemNode) for both leaves and composites.
2. Implement the Leaf class (FileItem) representing a single file with a fixed size.
3. Implement the Composite class (DirectoryItem) holding a list of child FileSystemNode objects.
4. Recursively compute total size and display indented hierarchy in DirectoryItem.
5. In main, assemble a nested directory tree and invoke uniform operations on the root node.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.ArrayList;
import java.util.List;

// Component interface shared by both Leaf (FileItem) and Composite (DirectoryItem)
interface FileSystemNode {
    // Returns the name of the file or directory
    String getName();

    // Returns the size in KB (direct size for file, recursive sum for directory)
    int getSizeInKB();

    // Displays the node structure with the given indentation prefix
    void showDetails(String indent);
}

// Leaf class representing an individual file with no child nodes
class FileItem implements FileSystemNode {
    // Name of the file
    private final String name;
    // Size of the file in kilobytes
    private final int sizeInKB;

    // Initializes a file with its name and size
    public FileItem(String name, int sizeInKB) {
        this.name = name;
        this.sizeInKB = sizeInKB;
    }

    // Returns the file name
    @Override
    public String getName() {
        return name;
    }

    // Returns the file's own size in KB
    @Override
    public int getSizeInKB() {
        return sizeInKB;
    }

    // Prints the file details with indentation
    @Override
    public void showDetails(String indent) {
        System.out.println(indent + "- File: " + name + " (" + sizeInKB + " KB)");
    }
}

// Composite class representing a directory that can contain files and subdirectories
class DirectoryItem implements FileSystemNode {
    // Name of the directory
    private final String name;
    // Child nodes stored uniformly via the FileSystemNode interface
    private final List<FileSystemNode> children = new ArrayList<>();

    // Initializes an empty directory with the given name
    public DirectoryItem(String name) {
        this.name = name;
    }

    // Adds a file or subdirectory to this directory
    public void add(FileSystemNode node) {
        children.add(node);
    }

    // Removes a file or subdirectory from this directory
    public void remove(FileSystemNode node) {
        children.remove(node);
    }

    // Returns the directory name
    @Override
    public String getName() {
        return name;
    }

    // Recursively calculates the total size of all nested children
    @Override
    public int getSizeInKB() {
        int totalSize = 0;
        for (FileSystemNode child : children) {
            totalSize += child.getSizeInKB();
        }
        return totalSize;
    }

    // Prints the directory header and recursively displays all children
    @Override
    public void showDetails(String indent) {
        System.out.println(indent + "+ Directory: " + name + " (Total: " + getSizeInKB() + " KB)");
        for (FileSystemNode child : children) {
            child.showDetails(indent + "    ");
        }
    }
}

// Main class demonstrating the Composite Design Pattern
public class CompositePattern {
    public static void main(String[] args) {
        // Create individual leaf files
        FileSystemNode readme = new FileItem("README.md", 12);
        FileSystemNode mainJava = new FileItem("Main.java", 45);
        FileSystemNode utilsJava = new FileItem("Utils.java", 30);
        FileSystemNode logoPng = new FileItem("logo.png", 250);
        FileSystemNode configJson = new FileItem("config.json", 8);

        // Create subdirectories and attach leaf files to them
        DirectoryItem srcDir = new DirectoryItem("src");
        srcDir.add(mainJava);
        srcDir.add(utilsJava);

        DirectoryItem assetsDir = new DirectoryItem("assets");
        assetsDir.add(logoPng);

        DirectoryItem resourcesDir = new DirectoryItem("resources");
        resourcesDir.add(configJson);
        // Nest assets directory inside resources directory
        resourcesDir.add(assetsDir);

        // Create the root project directory and add files and subdirectories
        DirectoryItem rootDir = new DirectoryItem("ProjectRoot");
        rootDir.add(readme);
        rootDir.add(srcDir);
        rootDir.add(resourcesDir);

        // Treat the entire tree uniformly through the root FileSystemNode
        System.out.println("--- File System Hierarchy ---");
        rootDir.showDetails("");

        // Compute total size transparently across leaves and nested composites
        System.out.println("\nTotal Project Size: " + rootDir.getSizeInKB() + " KB");
    }
}

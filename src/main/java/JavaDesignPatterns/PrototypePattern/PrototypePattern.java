package JavaDesignPatterns.PrototypePattern;

/*
Prototype Design Pattern (Category: Creational)
Demonstrates creating new objects by cloning existing prototype instances instead of
instantiating them from scratch. Shows both shallow copy (sharing nested mutable
references) and deep copy (cloning nested mutable objects independently).

Hint =>
1. Define a Prototype interface declaring a clone method for copying objects.
2. Create a nested mutable class (DocumentMetadata) to highlight shallow vs deep copying.
3. Implement a concrete DocumentPrototype supporting both shallowCopy and deepCopy operations.
4. Maintain a PrototypeRegistry to store and retrieve pre-configured prototype templates by key.
5. In main, clone prototypes using shallow and deep copies, mutate nested data, and observe the difference.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Prototype interface declaring cloning operations
interface Prototype<T> {
    // Creates a shallow copy sharing mutable nested references
    T shallowCopy();

    // Creates a deep copy with independent copies of mutable nested objects
    T deepCopy();
}

// Nested mutable object used to demonstrate shallow vs deep copy behavior
class DocumentMetadata {
    // Stores the document author name
    private String author;
    // Stores editable tags associated with the document
    private List<String> tags;

    // Initializes metadata with author and a defensive copy of tags
    public DocumentMetadata(String author, List<String> tags) {
        this.author = author;
        this.tags = new ArrayList<>(tags);
    }

    // Copy constructor used during deep cloning
    public DocumentMetadata(DocumentMetadata other) {
        this.author = other.author;
        this.tags = new ArrayList<>(other.tags);
    }

    // Updates the author name
    public void setAuthor(String author) {
        this.author = author;
    }

    // Adds a new tag to the mutable tags list
    public void addTag(String tag) {
        this.tags.add(tag);
    }

    // Returns a readable string representation of the metadata
    @Override
    public String toString() {
        return "Metadata{author='" + author + "', tags=" + tags + "}";
    }
}

// Concrete Prototype representing a reusable document template
class DocumentPrototype implements Prototype<DocumentPrototype> {
    // Title of the document
    private String title;
    // Body content of the document
    private String content;
    // Mutable nested metadata object
    private DocumentMetadata metadata;

    // Constructs a DocumentPrototype with title, content, and metadata
    public DocumentPrototype(String title, String content, DocumentMetadata metadata) {
        this.title = title;
        this.content = content;
        this.metadata = metadata;
    }

    // Performs a shallow copy by reusing the exact same DocumentMetadata reference
    @Override
    public DocumentPrototype shallowCopy() {
        return new DocumentPrototype(this.title, this.content, this.metadata);
    }

    // Performs a deep copy by creating an independent copy of DocumentMetadata
    @Override
    public DocumentPrototype deepCopy() {
        return new DocumentPrototype(this.title, this.content, new DocumentMetadata(this.metadata));
    }

    // Updates the document title
    public void setTitle(String title) {
        this.title = title;
    }

    // Returns the nested metadata object
    public DocumentMetadata getMetadata() {
        return metadata;
    }

    // Displays full document details including nested metadata
    @Override
    public String toString() {
        return "Document{title='" + title + "', content='" + content + "', " + metadata + "}";
    }
}

// Registry storing prototype templates for quick cloning by key
class PrototypeRegistry {
    // Map linking template names to prototype instances
    private final Map<String, DocumentPrototype> prototypes = new HashMap<>();

    // Registers a prototype under a lookup key
    public void register(String key, DocumentPrototype prototype) {
        prototypes.put(key, prototype);
    }

    // Retrieves a deep clone of the registered prototype
    public DocumentPrototype getDeepClone(String key) {
        DocumentPrototype prototype = prototypes.get(key);
        if (prototype == null) {
            throw new IllegalArgumentException("No prototype registered for key: " + key);
        }
        return prototype.deepCopy();
    }

    // Retrieves a shallow clone of the registered prototype
    public DocumentPrototype getShallowClone(String key) {
        DocumentPrototype prototype = prototypes.get(key);
        if (prototype == null) {
            throw new IllegalArgumentException("No prototype registered for key: " + key);
        }
        return prototype.shallowCopy();
    }
}

// Main class demonstrating the Prototype Design Pattern
public class PrototypePattern {
    public static void main(String[] args) {
        // Prepare initial tags for the template document
        List<String> initialTags = new ArrayList<>();
        initialTags.add("Template");
        initialTags.add("Draft");

        // Create the original prototype document with nested metadata
        DocumentMetadata baseMeta = new DocumentMetadata("Asher", initialTags);
        DocumentPrototype reportTemplate = new DocumentPrototype(
                "Monthly Report",
                "Executive Summary...",
                baseMeta
        );

        // Register the prototype in the PrototypeRegistry
        PrototypeRegistry registry = new PrototypeRegistry();
        registry.register("report", reportTemplate);

        // Print the original prototype state before cloning
        System.out.println("Original Template : " + reportTemplate);

        // Create a deep copy and modify its title and nested metadata
        DocumentPrototype deepClone = registry.getDeepClone("report");
        deepClone.setTitle("Deep Cloned Q4 Report");
        deepClone.getMetadata().setAuthor("Deep Clone Editor");
        deepClone.getMetadata().addTag("Final");

        // Verify that mutating the deep clone does NOT affect the original prototype
        System.out.println("\n--- After Deep Copy Mutation ---");
        System.out.println("Deep Clone        : " + deepClone);
        System.out.println("Original Template : " + reportTemplate);

        // Create a shallow copy and modify its title and nested metadata
        DocumentPrototype shallowClone = registry.getShallowClone("report");
        shallowClone.setTitle("Shallow Cloned Q4 Report");
        shallowClone.getMetadata().addTag("SharedTag");

        // Verify that mutating nested metadata in the shallow clone ALSO affects the original
        System.out.println("\n--- After Shallow Copy Mutation ---");
        System.out.println("Shallow Clone     : " + shallowClone);
        System.out.println("Original Template : " + reportTemplate);
    }
}

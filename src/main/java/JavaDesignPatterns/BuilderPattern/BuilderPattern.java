package JavaDesignPatterns.BuilderPattern;
/*
Demonstrate the Builder design pattern by constructing a Computer object step-by-step using a fluent static inner Builder class.

Hint =>
1. Define a Computer class with private fields (ram, Storage, processor, graphicsCard) and a private constructor taking a Builder.
2. Add a display method to print the configured computer specifications.
3. Define a static nested Builder class with matching fields and chainable setter methods returning this.
4. Provide a build method in Builder that returns a new Computer instance.
5. In main, chain Builder setter calls, invoke build(), and display the resulting Computer.

* Author: Asher Mustafa
* Date: 27-10-2026
*/

// Product class representing a configurable Computer
class Computer
{
    // Computer hardware specification fields
    private String ram;
    private String Storage;
    private String processor; 
    private String graphicsCard;

    // Private constructor to enforce creation via the Builder
    private Computer(Builder builder)
    {
        this.ram = builder.ram;
        this.Storage = builder.Storage;
        this.processor = builder.processor;
        this.graphicsCard = builder.graphicsCard;
    }
    // Display all configured specifications of the computer
    public void display()
    {
        System.out.println("RAM: " + ram);
        System.out.println("Storage: " + Storage);
        System.out.println("Processor: " + processor);
        System.out.println("Graphics Card: " + graphicsCard);
    }
    // Static nested Builder class for fluent step-by-step construction
    static class Builder
    {
        // Builder fields mirroring Computer fields
        private String ram;
        private String Storage;
        private String processor; 
        private String graphicsCard;

        // Set the RAM specification and return the builder for chaining
        public Builder setRam(String ram)
        {
            this.ram=ram;
            return this;
        }
        // Set the storage specification and return the builder for chaining
        public Builder setStorage(String Storage)
        {
            this.Storage=Storage;
            return this;
        }
        // Set the processor specification and return the builder for chaining
        public Builder setProcessor(String processor)
        {
            this.processor=processor;
            return this;
        }
        // Set the graphics card specification and return the builder for chaining
        public Builder setGraphicsCard(String graphicsCard)
        {
            this.graphicsCard=graphicsCard;
            return this;
        }
        // Construct and return the final Computer object
        public Computer build()
        {
            return new Computer(this);
        }

    }
}

// Client class demonstrating the Builder pattern
public class BuilderPattern 
{
    public static void main(String[] args) 
    {
        // Build a Computer instance using chained setter calls
        Computer computer =  new Computer.Builder()
                .setRam("16GB")
                .setStorage("1TB")
                .setProcessor("Intel i7")
                .setGraphicsCard("NVIDIA GTX 3080")
                .build();
        // Print the built computer's specifications
        computer.display();
    }
}

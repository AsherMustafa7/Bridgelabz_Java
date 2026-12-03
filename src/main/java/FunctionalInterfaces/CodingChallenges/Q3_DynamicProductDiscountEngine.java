package FunctionalInterfaces.CodingChallenges;

/*
Easy Question 3 (E-Commerce): Dynamic Product Discount Engine

An e-commerce pricing engine computes final customer invoices by combining
membership discounts, category discounts, a maximum discount cap, and a
high-value cart flat discount.

Problem Statement:
Build a dynamic pricing pipeline using Java 8 functional interfaces and
functional composition (`andThen`):
- Define a custom `@FunctionalInterface` named `DiscountPolicy` with
  `double getDiscountPercentage(Product product)`.
- Membership discount policy:
  - REGULAR -> 0%, SILVER -> 5%, GOLD -> 10%, PLATINUM -> 15%
- Category discount policy:
  - ELECTRONICS -> 5%, FASHION -> 10%, GROCERY -> 2%
- Combine both discount percentages with `BinaryOperator<Double>` capped at
  a maximum of 25%.
- Compute discounted price from `originalPrice` and `totalDiscountPercent`
  using `BiFunction<Double, Double, Double>` (ensuring non-negative price).
- Apply an additional flat 100 discount ONCE using `UnaryOperator<Double>`
  only if the discounted price is strictly greater than 5,000.
- Use functional composition (`andThen`) to produce final invoices cleanly.

Hint =>
1. Create the `Product` model with `Category` and `Membership` enums and
   validate positive original price.
2. Express membership and category discount rules as two `DiscountPolicy`
   instances.
3. Combine percentages with `BinaryOperator<Double>` applying `Math.min(25.0, a + b)`.
4. Compose `BiFunction<Double, Double, Double>` and `UnaryOperator<Double>`
   using `andThen` to build the end-to-end pricing and invoice pipeline.

* Author: Asher Mustafa
* Date: 20-10-2026
*/

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public class Q3_DynamicProductDiscountEngine {

    // Enum representing supported e-commerce product categories
    enum Category {
        ELECTRONICS,
        FASHION,
        GROCERY
    }

    // Enum representing customer loyalty membership tiers
    enum Membership {
        REGULAR,
        SILVER,
        GOLD,
        PLATINUM
    }

    // Custom functional interface calculating a percentage discount for a product
    @FunctionalInterface
    interface DiscountPolicy {
        // Returns discount percentage (0.0 to 100.0) applicable to the product
        double getDiscountPercentage(Product product);
    }

    // Immutable data model representing a product being priced for a customer
    static class Product {
        // Unique product SKU/ID
        private final String productId;
        // Display name of the product
        private final String name;
        // Product category
        private final Category category;
        // Original retail price before discounts (must be > 0)
        private final double originalPrice;
        // Customer membership tier for the current checkout
        private final Membership membership;

        // Constructor validating product fields
        public Product(String productId, String name, Category category,
                       double originalPrice, Membership membership) {
            // Ensure product ID is present
            if (productId == null || productId.trim().isEmpty()) {
                throw new IllegalArgumentException("Product ID must not be null or empty.");
            }
            // Ensure product name is present
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Product name must not be null or empty.");
            }
            // Ensure category is provided
            if (category == null) {
                throw new IllegalArgumentException("Category must not be null.");
            }
            // Ensure original price is strictly positive
            if (originalPrice <= 0) {
                throw new IllegalArgumentException("Original price must be greater than 0: " + originalPrice);
            }
            // Ensure membership tier is provided
            if (membership == null) {
                throw new IllegalArgumentException("Membership must not be null.");
            }

            // Assign validated fields
            this.productId = productId.trim();
            this.name = name.trim();
            this.category = category;
            this.originalPrice = originalPrice;
            this.membership = membership;
        }

        // Getter for product ID
        public String getProductId() {
            return productId;
        }

        // Getter for product name
        public String getName() {
            return name;
        }

        // Getter for category
        public Category getCategory() {
            return category;
        }

        // Getter for original price
        public double getOriginalPrice() {
            return originalPrice;
        }

        // Getter for membership tier
        public Membership getMembership() {
            return membership;
        }
    }

    // Value object holding calculated invoice details for functional pipeline output
    static class Invoice {
        // Product being invoiced
        private final Product product;
        // Combined discount percentage after applying the 25% cap
        private final double totalDiscountPercent;
        // Price after percentage discount but before flat high-value discount
        private final double priceAfterPercentDiscount;
        // Whether the additional flat 100 discount was applied
        private final boolean flatDiscountApplied;
        // Final payable price after all discounts
        private final double finalPrice;

        // Constructor capturing all invoice calculation stages
        public Invoice(Product product, double totalDiscountPercent,
                       double priceAfterPercentDiscount, boolean flatDiscountApplied,
                       double finalPrice) {
            this.product = product;
            this.totalDiscountPercent = totalDiscountPercent;
            this.priceAfterPercentDiscount = priceAfterPercentDiscount;
            this.flatDiscountApplied = flatDiscountApplied;
            this.finalPrice = finalPrice;
        }

        // Formats the invoice as a readable summary line
        public String format() {
            return String.format(
                    "%s | %-18s | %-11s | %-8s | Original: %9.2f | Discount: %5.1f%% | After %%: %9.2f | Flat -100: %-3s | Final: %9.2f",
                    product.getProductId(),
                    product.getName(),
                    product.getCategory(),
                    product.getMembership(),
                    product.getOriginalPrice(),
                    totalDiscountPercent,
                    priceAfterPercentDiscount,
                    flatDiscountApplied ? "YES" : "NO",
                    finalPrice
            );
        }
    }

    public static void main(String[] args) {
        // Membership discount policy: REGULAR 0%, SILVER 5%, GOLD 10%, PLATINUM 15%
        DiscountPolicy membershipDiscountPolicy = product -> {
            switch (product.getMembership()) {
                case PLATINUM:
                    return 15.0;
                case GOLD:
                    return 10.0;
                case SILVER:
                    return 5.0;
                case REGULAR:
                default:
                    return 0.0;
            }
        };

        // Category discount policy: ELECTRONICS 5%, FASHION 10%, GROCERY 2%
        DiscountPolicy categoryDiscountPolicy = product -> {
            switch (product.getCategory()) {
                case FASHION:
                    return 10.0;
                case ELECTRONICS:
                    return 5.0;
                case GROCERY:
                default:
                    return 2.0;
            }
        };

        // BinaryOperator combining two discount percentages while enforcing a 25% cap
        BinaryOperator<Double> combineDiscountPercentages =
                (membershipPct, categoryPct) -> Math.min(25.0, membershipPct + categoryPct);

        // BiFunction computing non-negative price after applying combined percentage discount
        BiFunction<Double, Double, Double> applyPercentageDiscount =
                (originalPrice, totalDiscountPct) -> {
                    // Guard against negative prices if discount ever reached or exceeded 100%
                    double discounted = originalPrice * (1.0 - totalDiscountPct / 100.0);
                    return Math.max(0.0, discounted);
                };

        // UnaryOperator applying a one-time flat 100 discount only if price > 5000
        UnaryOperator<Double> applyFlatHighValueDiscount =
                price -> price > 5000.0 ? Math.max(0.0, price - 100.0) : price;

        // Functional composition: BiFunction chained with UnaryOperator using andThen
        BiFunction<Double, Double, Double> calculateFinalPrice =
                applyPercentageDiscount.andThen(applyFlatHighValueDiscount);

        // Functional pipeline: Product -> Invoice -> formatted invoice string via andThen
        Function<Product, Invoice> generateInvoice = product -> {
            // Compute individual discount percentages
            double memDiscount = membershipDiscountPolicy.getDiscountPercentage(product);
            double catDiscount = categoryDiscountPolicy.getDiscountPercentage(product);
            // Combine discounts with 25% cap
            double totalDiscount = combineDiscountPercentages.apply(memDiscount, catDiscount);
            // Compute intermediate discounted price before flat deduction
            double afterPercent = applyPercentageDiscount.apply(product.getOriginalPrice(), totalDiscount);
            // Compute final payable price using composed BiFunction.andThen(UnaryOperator)
            double finalPrice = calculateFinalPrice.apply(product.getOriginalPrice(), totalDiscount);
            // Track whether the one-time flat 100 discount was applied
            boolean flatApplied = afterPercent > 5000.0;

            return new Invoice(product, totalDiscount, afterPercent, flatApplied, finalPrice);
        };

        // Compose invoice generation with formatting using Function.andThen
        Function<Product, String> invoiceReportPipeline = generateInvoice.andThen(Invoice::format);

        // Sample products covering Platinum+Electronics, Gold+Fashion, boundary 5000, cap, etc.
        List<Product> products = Arrays.asList(
                new Product("PR101", "Laptop", Category.ELECTRONICS, 80000.0, Membership.PLATINUM),
                new Product("PR102", "Shirt", Category.FASHION, 2000.0, Membership.GOLD),
                new Product("PR103", "Designer Coat", Category.FASHION, 12000.0, Membership.PLATINUM),
                new Product("PR104", "Organic Rice Pack", Category.GROCERY, 1500.0, Membership.REGULAR),
                new Product("PR105", "Leather Boots", Category.FASHION, 6250.0, Membership.GOLD),
                new Product("PR106", "Smartwatch", Category.ELECTRONICS, 15000.0, Membership.SILVER)
        );

        // Execute the composed pipeline across all sample products using Streams
        System.out.println("=== E-Commerce Dynamic Discount Invoices ===");
        products.stream()
                .map(invoiceReportPipeline)
                .forEach(System.out::println);

        // Explicitly verify the 25% cap behavior in combineDiscountPercentages
        System.out.println("\n=== Discount Cap Verification (Max 25%) ===");
        double cappedDemo = combineDiscountPercentages.apply(20.0, 12.0);
        System.out.printf("Combining 20.0%% + 12.0%% with BinaryOperator cap -> %.1f%%%n", cappedDemo);
    }
}

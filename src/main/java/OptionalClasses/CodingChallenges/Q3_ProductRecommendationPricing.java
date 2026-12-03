package OptionalClasses.CodingChallenges;

/*
Easy Q3: Product Recommendation and Fallback Pricing (E-Commerce)
Build an e-commerce product lookup and promotional pricing resolver using Java 8 Optional.
Available products validate optional promotional offers (must be >= 0 and strictly less than
the original price) and fall back to the original price when no offer exists or when an offer
is invalid. Out-of-stock products report unavailability without displaying full pricing, and
missing products produce a fallback message using Optional.orElseGet().

Hint =>
1. Create a Product model with productId, name, originalPrice (> 0), Optional<Double>
   promotionalPrice, availability (AVAILABLE / OUT_OF_STOCK), and category.
2. Implement ProductRepository with Optional<Product> findById(String productId).
3. Use Optional.map() to retrieve the product name, Optional.flatMap() to unwrap
   Optional<Double> promotionalPrice, and Optional.filter() to verify 0 <= promo < originalPrice.
4. Use Optional.orElseGet() for fallback messaging ("No product information available.") when
   a product is not found and for falling back to originalPrice when promo is absent or invalid.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Q3_ProductRecommendationPricing {

    // Enum representing product inventory availability
    enum Availability {
        AVAILABLE,
        OUT_OF_STOCK
    }

    // Data model representing an e-commerce catalog product
    static class Product {
        private final String productId;
        private final String name;
        private final double originalPrice;
        private final Optional<Double> promotionalPrice;
        private final Availability availability;
        private final String category;

        // Constructor validating required product attributes and positive original price
        public Product(String productId, String name, double originalPrice,
                       Optional<Double> promotionalPrice, Availability availability, String category) {
            if (productId == null || productId.trim().isEmpty()) {
                throw new IllegalArgumentException("Product ID must not be empty.");
            }
            if (name == null || name.trim().isEmpty()) {
                throw new IllegalArgumentException("Product name must not be empty.");
            }
            if (originalPrice <= 0) {
                throw new IllegalArgumentException("Original price must be greater than zero: " + originalPrice);
            }
            if (availability == null) {
                throw new IllegalArgumentException("Availability status must not be null.");
            }
            if (category == null || category.trim().isEmpty()) {
                throw new IllegalArgumentException("Category must not be empty.");
            }
            this.productId = productId.trim();
            this.name = name.trim();
            this.originalPrice = originalPrice;
            // Ensure promotionalPrice is never a null Optional reference
            this.promotionalPrice = (promotionalPrice != null) ? promotionalPrice : Optional.empty();
            this.availability = availability;
            this.category = category.trim();
        }

        public String getProductId() {
            return productId;
        }

        public String getName() {
            return name;
        }

        public double getOriginalPrice() {
            return originalPrice;
        }

        public Optional<Double> getPromotionalPrice() {
            return promotionalPrice;
        }

        public Availability getAvailability() {
            return availability;
        }

        public String getCategory() {
            return category;
        }

        // Helper checking whether the product is currently in stock
        public boolean isAvailable() {
            return this.availability == Availability.AVAILABLE;
        }
    }

    // Repository storing products keyed by unique productId
    static class ProductRepository {
        private final Map<String, Product> catalog = new HashMap<>();

        // Registers a product ensuring unique product IDs
        public void addProduct(Product product) {
            if (product == null) {
                throw new IllegalArgumentException("Product cannot be null.");
            }
            if (catalog.containsKey(product.getProductId())) {
                throw new IllegalArgumentException("Duplicate product ID: " + product.getProductId());
            }
            catalog.put(product.getProductId(), product);
        }

        // Searches catalog by productId and returns Optional (never null)
        public Optional<Product> findById(String productId) {
            if (productId == null || productId.trim().isEmpty()) {
                return Optional.empty();
            }
            return Optional.ofNullable(catalog.get(productId.trim()));
        }
    }

    // Searches for a product and resolves availability and promotional pricing safely
    private static void searchProduct(ProductRepository repository, String productId) {
        System.out.println("========== PRODUCT SEARCH ==========");
        System.out.println("Search Product ID: " + productId);

        // Fetch product wrapped in Optional
        Optional<Product> productOpt = repository.findById(productId);

        // Use Optional.map() to extract product name and orElseGet() for missing product fallback
        String productNameOrFallback = productOpt
                .map(Product::getName)
                .orElseGet(() -> "No product information available.");

        // Handle case when product ID does not exist in catalog
        if (!productOpt.isPresent()) {
            System.out.println("Status           : NOT FOUND");
            System.out.println("Message          : " + productNameOrFallback);
            System.out.println();
            return;
        }

        // Filter for AVAILABLE products using Optional.filter()
        Optional<Product> availableProduct = productOpt.filter(Product::isAvailable);

        // Do not display full pricing for OUT_OF_STOCK products
        if (!availableProduct.isPresent()) {
            productOpt.ifPresent(product -> {
                System.out.println("Product Name     : " + productNameOrFallback);
                System.out.println("Category         : " + product.getCategory());
                System.out.println("Status           : NOT AVAILABLE");
            });
            System.out.println();
            return;
        }

        // Extract raw promotional price using Optional.flatMap()
        Optional<Double> rawPromoPrice = availableProduct.flatMap(Product::getPromotionalPrice);

        // Validate promotional price (>= 0 and < originalPrice) using flatMap() + filter()
        Optional<Double> validPromoPrice = availableProduct.flatMap(product ->
                product.getPromotionalPrice()
                        .filter(promo -> promo >= 0 && promo < product.getOriginalPrice())
        );

        // Display complete pricing details for the available product
        availableProduct.ifPresent(product -> {
            // Fall back to original price via orElseGet() when promo is missing or invalid
            double finalPrice = validPromoPrice.orElseGet(product::getOriginalPrice);

            // Determine promotional price status text
            String promoDisplay;
            if (!rawPromoPrice.isPresent()) {
                promoDisplay = "Not Available";
            } else if (!validPromoPrice.isPresent()) {
                promoDisplay = "Invalid Offer";
            } else {
                promoDisplay = validPromoPrice
                        .map(price -> String.format("%.2f", price))
                        .orElse("Not Available");
            }

            System.out.println("Status           : AVAILABLE");
            System.out.println("Product Name     : " + productNameOrFallback);
            System.out.println("Category         : " + product.getCategory());
            System.out.printf("Original Price   : %.2f%n", product.getOriginalPrice());
            System.out.println("Promotional Price: " + promoDisplay);
            System.out.printf("Final Price      : %.2f%n", finalPrice);
        });
        System.out.println();
    }

    public static void main(String[] args) {
        // Initialize product catalog with sample e-commerce products
        ProductRepository repository = new ProductRepository();
        repository.addProduct(new Product("PR101", "Laptop", 80000,
                Optional.of(70000.0), Availability.AVAILABLE, "ELECTRONICS"));
        repository.addProduct(new Product("PR102", "Mobile", 30000,
                Optional.empty(), Availability.AVAILABLE, "ELECTRONICS"));
        repository.addProduct(new Product("PR103", "Headphones", 5000,
                Optional.of(6000.0), Availability.AVAILABLE, "ACCESSORIES"));
        repository.addProduct(new Product("PR104", "Monitor", 15000,
                Optional.of(12000.0), Availability.OUT_OF_STOCK, "ELECTRONICS"));

        // Run sample product searches covering all pricing and stock scenarios
        searchProduct(repository, "PR101");
        searchProduct(repository, "PR102");
        searchProduct(repository, "PR103");
        searchProduct(repository, "PR104");
        searchProduct(repository, "PR105");
    }
}

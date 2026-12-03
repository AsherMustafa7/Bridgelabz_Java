package OptionalClasses.CodingChallenges;

/*
Question 8 (Medium) - Supply Chain: Multi-Level Supplier Contact Resolution
Problem Statement:
Build a multi-level supplier contact resolution system for a supply chain platform. For a given
supplier ID, verify the supplier is ACTIVE, lazily resolve the primary contact if available, and
fall back to the secondary contact only when the primary contact is missing or unavailable.
Return a fallback procurement escalation message if no contact can be reached. Extend the system
with a Stream API method that identifies the highest-rated ACTIVE supplier for a given material
category that also has an available contact.

Hint =>
1. Create immutable Contact (with 10-digit phone validation) and Supplier (rating 0..5, status ACTIVE/INACTIVE, Optional primary & secondary contacts) models.
2. Implement SupplierRepository with Optional<Supplier> findById(String id) and List<Supplier> findAll().
3. Filter ACTIVE suppliers and lazily resolve primary -> secondary available contact using Optional.flatMap() and orElseGet().
4. Use Optional.map() to extract the contact phone number and return a procurement fallback message if unavailable.
5. Use Java Streams to find the highest-rated ACTIVE supplier with an available contact for a material category.

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class Q8_SupplierContactResolution {

    // Enum representing supplier operational status
    public enum SupplierStatus {
        ACTIVE,
        INACTIVE
    }

    // Immutable Contact entity with 10-digit phone validation
    public static final class Contact {
        private final String contactId;
        private final String name;
        private final String phone;
        private final String email;
        private final boolean available;
        private final int priority;

        // Constructor validates required fields and 10-digit phone format
        public Contact(String contactId, String name, String phone, String email, boolean available, int priority) {
            if (contactId == null || contactId.trim().isEmpty()) {
                throw new IllegalArgumentException("Contact ID must not be empty.");
            }
            if (phone == null || !phone.matches("\\d{10}")) {
                throw new IllegalArgumentException("Phone number must be exactly 10 digits: " + phone);
            }
            this.contactId = contactId;
            this.name = Objects.requireNonNull(name, "Contact name must not be null.");
            this.phone = phone;
            this.email = Objects.requireNonNull(email, "Email must not be null.");
            this.available = available;
            this.priority = priority;
        }

        // Getter for contact ID
        public String getContactId() {
            return contactId;
        }

        // Getter for contact person's name
        public String getName() {
            return name;
        }

        // Getter for validated 10-digit phone number
        public String getPhone() {
            return phone;
        }

        // Getter for contact email
        public String getEmail() {
            return email;
        }

        // Indicates whether the contact is currently reachable
        public boolean isAvailable() {
            return available;
        }

        // Getter for contact priority level (1 = primary, 2 = secondary)
        public int getPriority() {
            return priority;
        }
    }

    // Immutable Supplier entity holding status, rating, and optional primary/secondary contacts
    public static final class Supplier {
        private final String supplierId;
        private final String name;
        private final String materialCategory;
        private final SupplierStatus status;
        private final Optional<Contact> primaryContact;
        private final Optional<Contact> secondaryContact;
        private final double rating;

        // Constructor validates rating range [0.0, 5.0] and initializes fields
        public Supplier(String supplierId, String name, String materialCategory, SupplierStatus status,
                        Optional<Contact> primaryContact, Optional<Contact> secondaryContact, double rating) {
            if (supplierId == null || supplierId.trim().isEmpty()) {
                throw new IllegalArgumentException("Supplier ID must not be empty.");
            }
            if (rating < 0.0 || rating > 5.0) {
                throw new IllegalArgumentException("Supplier rating must be between 0.0 and 5.0.");
            }
            this.supplierId = supplierId;
            this.name = Objects.requireNonNull(name, "Supplier name must not be null.");
            this.materialCategory = Objects.requireNonNull(materialCategory, "Material category must not be null.");
            this.status = Objects.requireNonNull(status, "Supplier status must not be null.");
            this.primaryContact = Objects.requireNonNull(primaryContact, "Primary contact Optional must not be null.");
            this.secondaryContact = Objects.requireNonNull(secondaryContact, "Secondary contact Optional must not be null.");
            this.rating = rating;
        }

        // Getter for supplier ID
        public String getSupplierId() {
            return supplierId;
        }

        // Getter for supplier name
        public String getName() {
            return name;
        }

        // Getter for material category supplied
        public String getMaterialCategory() {
            return materialCategory;
        }

        // Getter for supplier status
        public SupplierStatus getStatus() {
            return status;
        }

        // Getter for optional primary contact
        public Optional<Contact> getPrimaryContact() {
            return primaryContact;
        }

        // Getter for optional secondary contact
        public Optional<Contact> getSecondaryContact() {
            return secondaryContact;
        }

        // Getter for supplier rating
        public double getRating() {
            return rating;
        }
    }

    // Repository managing supplier records
    public static class SupplierRepository {
        private final Map<String, Supplier> supplierStore = new HashMap<>();

        // Populates repository from a list of suppliers
        public SupplierRepository(List<Supplier> suppliers) {
            if (suppliers != null) {
                for (Supplier supplier : suppliers) {
                    supplierStore.put(supplier.getSupplierId(), supplier);
                }
            }
        }

        // Looks up a supplier by ID, returning Optional.empty() when absent or null
        public Optional<Supplier> findById(String id) {
            if (id == null) {
                return Optional.empty();
            }
            return Optional.ofNullable(supplierStore.get(id));
        }

        // Returns an unmodifiable snapshot of all suppliers
        public List<Supplier> findAll() {
            return Collections.unmodifiableList(new ArrayList<>(supplierStore.values()));
        }
    }

    // Service implementing multi-level contact resolution and best-supplier discovery
    public static class SupplierContactService {
        private final SupplierRepository repository;

        // Constructor injects SupplierRepository
        public SupplierContactService(SupplierRepository repository) {
            this.repository = Objects.requireNonNull(repository, "SupplierRepository must not be null.");
        }

        // Lazily resolves an available contact for a supplier: primary first, secondary only if needed
        public Optional<Contact> resolveAvailableContact(Supplier supplier) {
            // Check primary contact first and filter by availability
            Optional<Contact> availablePrimary = supplier.getPrimaryContact()
                    .filter(Contact::isAvailable);

            // Java 8 lazy fallback: inspect secondary contact only if primary is absent or unavailable
            return availablePrimary
                    .map(Optional::of)
                    .orElseGet(() -> supplier.getSecondaryContact().filter(Contact::isAvailable));
        }

        // Resolves contact phone details for a supplier ID using Optional pipeline
        public String resolveSupplierContactMessage(String supplierId) {
            Optional<Supplier> supplierOpt = repository.findById(supplierId);

            // Handle unknown supplier ID
            if (!supplierOpt.isPresent()) {
                return String.format("Supplier %s -> NOT FOUND | Escalate to Procurement Desk.", supplierId);
            }

            // Filter ACTIVE supplier, flatMap to available contact, and map to phone details
            Optional<Contact> resolvedContact = supplierOpt
                    .filter(s -> s.getStatus() == SupplierStatus.ACTIVE)
                    .flatMap(this::resolveAvailableContact);

            Supplier supplier = supplierOpt.orElseThrow(IllegalStateException::new);

            // If supplier is inactive, report clear status instead of attempting contact
            if (supplier.getStatus() != SupplierStatus.ACTIVE) {
                return String.format("Supplier %s (%s) -> INACTIVE | Contact resolution skipped; select an active supplier.",
                        supplier.getSupplierId(), supplier.getName());
            }

            // Use Optional.map() to extract phone number and contact metadata, or fallback message
            return resolvedContact
                    .map(contact -> {
                        String level = contact.getPriority() == 1 ? "Primary" : "Secondary (Fallback)";
                        String phoneNumber = Optional.of(contact).map(Contact::getPhone).orElse("N/A");
                        return String.format(
                                "Supplier %s (%s) -> %s Contact: %s | Phone: %s | Email: %s",
                                supplier.getSupplierId(), supplier.getName(), level,
                                contact.getName(), phoneNumber, contact.getEmail()
                        );
                    })
                    .orElseGet(() -> String.format(
                            "Supplier %s (%s) -> NO CONTACT AVAILABLE | Escalate to Procurement Team for manual outreach.",
                            supplier.getSupplierId(), supplier.getName()
                    ));
        }

        // Stream API extension: finds highest-rated ACTIVE supplier for a material category with an available contact
        public Optional<Supplier> findBestSupplierByCategory(String materialCategory) {
            if (materialCategory == null || materialCategory.trim().isEmpty()) {
                return Optional.empty();
            }

            return repository.findAll().stream()
                    .filter(s -> s.getStatus() == SupplierStatus.ACTIVE)
                    .filter(s -> s.getMaterialCategory().equalsIgnoreCase(materialCategory))
                    .filter(s -> resolveAvailableContact(s).isPresent())
                    .max(Comparator.comparingDouble(Supplier::getRating));
        }
    }

    // Entry point running sample contact resolutions and best-supplier selection
    public static void main(String[] args) {
        // Construct sample contacts
        Contact rahul = new Contact("CT101", "Rahul", "9876543210", "rahul@abcmetals.com", true, 1);
        Contact priya = new Contact("CT102", "Priya", "9876543219", "priya@abcmetals.com", true, 2);
        Contact arjun = new Contact("CT103", "Arjun", "9876543218", "arjun@globalsteel.com", false, 1);
        Contact sneha = new Contact("CT104", "Sneha", "9876543211", "sneha@globalsteel.com", true, 2);
        Contact kiran = new Contact("CT105", "Kiran", "9876543212", "kiran@metrometals.com", true, 1);

        // Construct sample suppliers
        List<Supplier> suppliers = Arrays.asList(
                new Supplier("S101", "ABC Metals", "STEEL", SupplierStatus.ACTIVE,
                        Optional.of(rahul), Optional.of(priya), 4.5),
                new Supplier("S102", "Global Steel", "STEEL", SupplierStatus.ACTIVE,
                        Optional.of(arjun), Optional.of(sneha), 4.8),
                new Supplier("S103", "Metro Metals", "STEEL", SupplierStatus.INACTIVE,
                        Optional.of(kiran), Optional.empty(), 4.9),
                new Supplier("S104", "Prime Materials", "STEEL", SupplierStatus.ACTIVE,
                        Optional.empty(), Optional.empty(), 4.2)
        );

        // Initialize repository and contact resolution service
        SupplierRepository repository = new SupplierRepository(suppliers);
        SupplierContactService service = new SupplierContactService(repository);

        // Resolve contacts for each supplier
        System.out.println("========== SUPPLIER CONTACT RESOLUTION ==========");
        for (String id : Arrays.asList("S101", "S102", "S103", "S104")) {
            System.out.println(service.resolveSupplierContactMessage(id));
        }

        // Discover the highest-rated ACTIVE supplier for STEEL with a reachable contact
        System.out.println();
        System.out.println("========== BEST SUPPLIER ==========");
        String targetCategory = "STEEL";
        Optional<Supplier> bestSupplier = service.findBestSupplierByCategory(targetCategory);

        String bestSupplierSummary = bestSupplier
                .map(supplier -> {
                    String contactDetails = service.resolveAvailableContact(supplier)
                            .map(c -> c.getName() + " (" + c.getPhone() + ")")
                            .orElse("Unavailable");
                    return String.format(
                            "Category        : %s%n"
                                    + "Best Supplier   : %s (%s)%n"
                                    + "Rating          : %.1f%n"
                                    + "Active Contact  : %s",
                            targetCategory, supplier.getName(), supplier.getSupplierId(),
                            supplier.getRating(), contactDetails
                    );
                })
                .orElse("No active supplier with an available contact found for category: " + targetCategory);

        System.out.println(bestSupplierSummary);
        System.out.println("===================================");
    }
}

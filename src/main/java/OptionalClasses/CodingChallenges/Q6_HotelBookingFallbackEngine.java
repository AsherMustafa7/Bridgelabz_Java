package OptionalClasses.CodingChallenges;

/*
Question 6 (Medium) - Travel: Intelligent Hotel Booking Fallback Engine
Problem Statement:
Build an intelligent hotel booking engine that first searches for a customer's preferred hotel
and validates it against city, maximum budget, minimum rating, required room type, and room
availability. If the preferred hotel is missing or does not satisfy the booking criteria, the
engine lazily falls back to searching alternative hotels in the same city and selects the best
candidate by highest rating and lowest price per night (tie-breaker). Never recommend a hotel
in a different city or one with zero available rooms.

Hint =>
1. Create immutable Hotel and BookingRequest data models with validation and getters.
2. Implement HotelRepository with Optional<Hotel> findById(String id) and List<Hotel> findAll().
3. Search the preferred hotel first and chain Optional.filter() for city, budget, rating, room type, and availability.
4. Use Java 8 lazy fallback (preferred.map(Optional::of).orElseGet(...)) so alternative search runs only when needed.
5. Sort eligible alternative hotels by rating descending, then pricePerNight ascending, and print the recommendation.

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

public class Q6_HotelBookingFallbackEngine {

    // Immutable Hotel entity representing a hotel inventory record
    public static final class Hotel {
        private final String hotelId;
        private final String name;
        private final String city;
        private final String roomType;
        private final double pricePerNight;
        private final int availableRooms;
        private final double rating;

        // Constructor validates and initializes all hotel fields
        public Hotel(String hotelId, String name, String city, String roomType,
                     double pricePerNight, int availableRooms, double rating) {
            if (hotelId == null || hotelId.trim().isEmpty()) {
                throw new IllegalArgumentException("Hotel ID must not be empty.");
            }
            if (pricePerNight < 0) {
                throw new IllegalArgumentException("Price per night cannot be negative.");
            }
            if (availableRooms < 0) {
                throw new IllegalArgumentException("Available rooms cannot be negative.");
            }
            if (rating < 0.0 || rating > 5.0) {
                throw new IllegalArgumentException("Rating must be between 0.0 and 5.0.");
            }
            this.hotelId = hotelId;
            this.name = Objects.requireNonNull(name, "Hotel name must not be null.");
            this.city = Objects.requireNonNull(city, "City must not be null.");
            this.roomType = Objects.requireNonNull(roomType, "Room type must not be null.");
            this.pricePerNight = pricePerNight;
            this.availableRooms = availableRooms;
            this.rating = rating;
        }

        // Getter for hotel ID
        public String getHotelId() {
            return hotelId;
        }

        // Getter for hotel name
        public String getName() {
            return name;
        }

        // Getter for hotel city
        public String getCity() {
            return city;
        }

        // Getter for room type
        public String getRoomType() {
            return roomType;
        }

        // Getter for price per night
        public double getPricePerNight() {
            return pricePerNight;
        }

        // Getter for number of available rooms
        public int getAvailableRooms() {
            return availableRooms;
        }

        // Getter for hotel rating
        public double getRating() {
            return rating;
        }
    }

    // Immutable BookingRequest entity holding customer search preferences
    public static final class BookingRequest {
        private final String preferredHotelId;
        private final String city;
        private final double maxBudget;
        private final double minRating;
        private final String requiredRoomType;

        // Constructor validates and stores customer booking constraints
        public BookingRequest(String preferredHotelId, String city, double maxBudget,
                              double minRating, String requiredRoomType) {
            if (city == null || city.trim().isEmpty()) {
                throw new IllegalArgumentException("City must not be empty.");
            }
            if (maxBudget <= 0) {
                throw new IllegalArgumentException("Max budget must be positive.");
            }
            if (minRating < 0.0 || minRating > 5.0) {
                throw new IllegalArgumentException("Minimum rating must be between 0.0 and 5.0.");
            }
            this.preferredHotelId = preferredHotelId;
            this.city = city;
            this.maxBudget = maxBudget;
            this.minRating = minRating;
            this.requiredRoomType = Objects.requireNonNull(requiredRoomType, "Required room type must not be null.");
        }

        // Getter for preferred hotel ID
        public String getPreferredHotelId() {
            return preferredHotelId;
        }

        // Getter for requested city
        public String getCity() {
            return city;
        }

        // Getter for maximum allowed budget per night
        public double getMaxBudget() {
            return maxBudget;
        }

        // Getter for minimum acceptable hotel rating
        public double getMinRating() {
            return minRating;
        }

        // Getter for required room type
        public String getRequiredRoomType() {
            return requiredRoomType;
        }
    }

    // Immutable wrapper describing a matched hotel and whether fallback was triggered
    public static final class BookingRecommendation {
        private final Hotel hotel;
        private final boolean fallbackUsed;
        private final String reason;

        // Constructor stores the recommended hotel and resolution metadata
        public BookingRecommendation(Hotel hotel, boolean fallbackUsed, String reason) {
            this.hotel = Objects.requireNonNull(hotel, "Recommended hotel must not be null.");
            this.fallbackUsed = fallbackUsed;
            this.reason = reason;
        }

        // Getter for recommended hotel
        public Hotel getHotel() {
            return hotel;
        }

        // Indicates whether alternative fallback search was used
        public boolean isFallbackUsed() {
            return fallbackUsed;
        }

        // Getter for explanation of how this recommendation was chosen
        public String getReason() {
            return reason;
        }
    }

    // Repository managing hotel records with null-safe Optional lookup
    public static class HotelRepository {
        private final Map<String, Hotel> hotelStore = new HashMap<>();

        // Initializes repository with a list of hotels
        public HotelRepository(List<Hotel> hotels) {
            if (hotels != null) {
                for (Hotel hotel : hotels) {
                    hotelStore.put(hotel.getHotelId(), hotel);
                }
            }
        }

        // Looks up a hotel by ID, returning Optional.empty() if absent or null
        public Optional<Hotel> findById(String id) {
            if (id == null) {
                return Optional.empty();
            }
            return Optional.ofNullable(hotelStore.get(id));
        }

        // Returns an unmodifiable snapshot of all hotels in the repository
        public List<Hotel> findAll() {
            return Collections.unmodifiableList(new ArrayList<>(hotelStore.values()));
        }
    }

    // Service implementing preferred-first lookup with lazy fallback selection
    public static class HotelBookingService {
        private final HotelRepository repository;

        // Constructor injects the HotelRepository dependency
        public HotelBookingService(HotelRepository repository) {
            this.repository = Objects.requireNonNull(repository, "HotelRepository must not be null.");
        }

        // Checks whether a hotel satisfies every constraint of the booking request
        private boolean isSuitableHotel(Hotel hotel, BookingRequest request) {
            return hotel.getCity().equalsIgnoreCase(request.getCity())
                    && hotel.getRoomType().equalsIgnoreCase(request.getRequiredRoomType())
                    && hotel.getPricePerNight() <= request.getMaxBudget()
                    && hotel.getRating() >= request.getMinRating()
                    && hotel.getAvailableRooms() > 0;
        }

        // Searches for the preferred hotel and filters it against all booking criteria
        private Optional<Hotel> findSuitablePreferredHotel(BookingRequest request) {
            return repository.findById(request.getPreferredHotelId())
                    .filter(hotel -> hotel.getCity().equalsIgnoreCase(request.getCity()))
                    .filter(hotel -> hotel.getRoomType().equalsIgnoreCase(request.getRequiredRoomType()))
                    .filter(hotel -> hotel.getPricePerNight() <= request.getMaxBudget())
                    .filter(hotel -> hotel.getRating() >= request.getMinRating())
                    .filter(hotel -> hotel.getAvailableRooms() > 0);
        }

        // Searches alternative hotels in the same city, choosing highest rating then lowest price
        private Optional<Hotel> findBestAlternativeHotel(BookingRequest request) {
            // Comparator ranks highest rating first, then lowest price per night as tie-breaker
            Comparator<Hotel> bestMatchComparator = Comparator
                    .comparingDouble(Hotel::getRating).reversed()
                    .thenComparingDouble(Hotel::getPricePerNight);

            // Stream through all hotels, apply strict criteria, and pick the top candidate
            return repository.findAll().stream()
                    .filter(hotel -> !hotel.getHotelId().equals(request.getPreferredHotelId()))
                    .filter(hotel -> isSuitableHotel(hotel, request))
                    .sorted(bestMatchComparator)
                    .findFirst();
        }

        // Resolves a hotel booking using preferred hotel first and lazy orElseGet() fallback
        public Optional<BookingRecommendation> recommendHotel(BookingRequest request) {
            Objects.requireNonNull(request, "BookingRequest must not be null.");

            // Check preferred hotel first
            Optional<BookingRecommendation> preferredRecommendation = findSuitablePreferredHotel(request)
                    .map(hotel -> new BookingRecommendation(
                            hotel,
                            false,
                            "Preferred hotel meets all booking criteria."
                    ));

            // Java 8 lazy fallback: alternative search executes ONLY if preferredRecommendation is empty
            return preferredRecommendation
                    .map(Optional::of)
                    .orElseGet(() -> findBestAlternativeHotel(request)
                            .map(hotel -> new BookingRecommendation(
                                    hotel,
                                    true,
                                    "Preferred hotel unavailable or unsuitable; selected highest-rated, lowest-priced alternative in "
                                            + request.getCity() + "."
                            )));
        }
    }

    // Formats and prints the booking recommendation report cleanly
    private static void printRecommendation(BookingRequest request, Optional<BookingRecommendation> recommendation) {
        System.out.println("========== HOTEL RECOMMENDATION ==========");
        System.out.printf("Request          : Preferred=%s | City=%s | Room=%s | Max Budget=%.0f | Min Rating=%.1f%n",
                request.getPreferredHotelId(), request.getCity(), request.getRequiredRoomType(),
                request.getMaxBudget(), request.getMinRating());

        // Use Optional.map() and orElse() to format output without calling get() unchecked
        String output = recommendation
                .map(rec -> {
                    Hotel h = rec.getHotel();
                    return String.format(
                            "Status           : %s%n"
                                    + "Recommended Hotel: %s (%s)%n"
                                    + "City             : %s%n"
                                    + "Room Type        : %s%n"
                                    + "Price Per Night  : %.2f%n"
                                    + "Available Rooms  : %d%n"
                                    + "Rating           : %.1f%n"
                                    + "Reason           : %s",
                            rec.isFallbackUsed() ? "FALLBACK ALTERNATIVE SELECTED" : "PREFERRED HOTEL CONFIRMED",
                            h.getName(), h.getHotelId(), h.getCity(), h.getRoomType(),
                            h.getPricePerNight(), h.getAvailableRooms(), h.getRating(), rec.getReason()
                    );
                })
                .orElse("Status           : NO SUITABLE HOTEL FOUND\n"
                        + "Message          : No hotels in " + request.getCity()
                        + " match your room type, budget, rating, and availability criteria.");

        System.out.println(output);
        System.out.println("==========================================");
    }

    // Entry point demonstrating the sample booking fallback scenario and edge cases
    public static void main(String[] args) {
        // Initialize sample hotel inventory
        List<Hotel> hotels = Arrays.asList(
                new Hotel("H101", "Grand Palace", "Chennai", "DELUXE", 6000.0, 0, 4.8),
                new Hotel("H102", "Royal Stay", "Chennai", "DELUXE", 4500.0, 5, 4.5),
                new Hotel("H103", "Comfort Inn", "Chennai", "DELUXE", 4000.0, 3, 4.5),
                new Hotel("H104", "Sea View", "Mumbai", "DELUXE", 3500.0, 8, 4.9)
        );

        // Create repository and booking service
        HotelRepository repository = new HotelRepository(hotels);
        HotelBookingService bookingService = new HotelBookingService(repository);

        // Primary sample request: Preferred H101 fails (budget & 0 rooms); H103 wins tie-breaker over H102
        BookingRequest sampleRequest = new BookingRequest("H101", "Chennai", 5000.0, 4.0, "DELUXE");
        Optional<BookingRecommendation> sampleResult = bookingService.recommendHotel(sampleRequest);
        printRecommendation(sampleRequest, sampleResult);

        // Additional scenario 1: Preferred hotel directly satisfies criteria (alternative search skipped lazily)
        BookingRequest preferredMatchRequest = new BookingRequest("H104", "Mumbai", 4000.0, 4.5, "DELUXE");
        printRecommendation(preferredMatchRequest, bookingService.recommendHotel(preferredMatchRequest));

        // Additional scenario 2: No hotel meets strict criteria (never crosses cities or picks 0 rooms)
        BookingRequest noMatchRequest = new BookingRequest("H101", "Chennai", 3000.0, 4.0, "DELUXE");
        printRecommendation(noMatchRequest, bookingService.recommendHotel(noMatchRequest));
    }
}

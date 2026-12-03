package JavaDesignPatterns.ProxyPattern;

/*
Proxy Design Pattern (Category: Structural)
Demonstrates providing a surrogate or placeholder (ProxyImage) for another expensive
or protected object (RealImage) to control access and defer costly disk/network loading
until the resource is actually requested (virtual + protection proxy).

Hint =>
1. Define a common Subject interface (Image) implemented by both the real object and its proxy.
2. Implement the RealSubject (RealImage) that performs expensive loading during construction.
3. Implement the Proxy (ProxyImage) holding a lazy reference to RealImage and checking user roles.
4. Enforce access control for restricted files and instantiate RealImage only on the first display call.
5. In main, demonstrate access denial for unauthorized users and lazy loading + caching for authorized users.

* Author: Asher Mustafa
* Date: 03-12-2026
*/

// Subject interface defining operations common to both RealImage and ProxyImage
interface Image {
    // Displays the image to the caller
    void display();
}

// RealSubject representing a heavy high-resolution image resource
class RealImage implements Image {
    // Name of the image file on disk
    private final String fileName;

    // Constructor immediately performs the costly image loading operation
    public RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk();
    }

    // Simulates an expensive disk I/O operation
    private void loadFromDisk() {
        System.out.println("[RealImage] Loading high-resolution image from disk: " + fileName);
    }

    // Renders the loaded image
    @Override
    public void display() {
        System.out.println("[RealImage] Displaying image: " + fileName);
    }
}

// Proxy class adding both lazy initialization (Virtual Proxy) and role checks (Protection Proxy)
class ProxyImage implements Image {
    // Name of the target image file
    private final String fileName;
    // Role of the user requesting the image
    private final String userRole;
    // Flag indicating whether admin privileges are required
    private final boolean restricted;
    // Lazily initialized reference to the RealImage
    private RealImage realImage;

    // Stores metadata without loading the heavy RealImage yet
    public ProxyImage(String fileName, String userRole, boolean restricted) {
        this.fileName = fileName;
        this.userRole = userRole;
        this.restricted = restricted;
        System.out.println("[ProxyImage] Created lightweight proxy for: " + fileName);
    }

    // Checks access permissions, lazily loads RealImage on first use, then delegates display
    @Override
    public void display() {
        // Block non-admin users from accessing restricted images
        if (restricted && !"ADMIN".equalsIgnoreCase(userRole)) {
            System.out.println("[ProxyImage] ACCESS DENIED for role '" + userRole + "' on " + fileName);
            return;
        }
        // Instantiate RealImage only when actually needed for the first time
        if (realImage == null) {
            realImage = new RealImage(fileName);
        } else {
            System.out.println("[ProxyImage] Using cached RealImage for: " + fileName);
        }
        // Delegate actual rendering to the RealImage
        realImage.display();
    }
}

// Main class demonstrating the Proxy Design Pattern
public class ProxyPattern {
    public static void main(String[] args) {
        // Create proxies; notice no disk loading occurs at creation time
        Image publicBanner = new ProxyImage("banner_4k.png", "GUEST", false);
        Image confidentialMap = new ProxyImage("blueprint_secret.png", "GUEST", true);
        Image adminMap = new ProxyImage("blueprint_secret.png", "ADMIN", true);

        // First call on publicBanner triggers lazy loading from disk
        System.out.println("\n--- First display of public banner ---");
        publicBanner.display();

        // Second call reuses the already loaded RealImage without reloading
        System.out.println("\n--- Second display of public banner ---");
        publicBanner.display();

        // Guest attempting to view restricted image is denied by the proxy
        System.out.println("\n--- Guest accessing restricted image ---");
        confidentialMap.display();

        // Admin attempting to view restricted image succeeds and loads lazily
        System.out.println("\n--- Admin accessing restricted image ---");
        adminMap.display();
    }
}

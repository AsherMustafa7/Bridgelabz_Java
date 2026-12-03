package OptionalClasses.CodingChallenges;

/*
Easy Q1: Customer Account Recovery System (Banking)
Design a customer account recovery system that looks up bank accounts by a registered
10-digit mobile number using Java 8 Optional to safely handle missing and inactive accounts
without NullPointerException. Active accounts display full account details, inactive accounts
report unavailability for transactions, and missing accounts trigger a temporary guest session
fallback response.

Hint =>
1. Create an Account model with accountId, customerName, mobileNumber, accountType, balance,
   and status (ACTIVE / INACTIVE), validating the 10-digit mobile number format.
2. Build an AccountRepository enforcing unique mobile numbers and exposing
   Optional<Account> findByMobileNumber(String mobileNumber) via Optional.ofNullable().
3. Use Optional.filter() to isolate ACTIVE accounts and Optional.ifPresent() to print
   active account details cleanly.
4. Distinguish INACTIVE accounts ("Account is not available for transactions.") from missing
   accounts, and use Optional.orElseGet() to lazily generate the fallback guest response
   ("Temporary guest session created").

* Author: Asher Mustafa
* Date: 19-10-2026
*/

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Q1_CustomerAccountRecovery {

    // Enum representing the operational status of a customer bank account
    enum AccountStatus {
        ACTIVE,
        INACTIVE
    }

    // Data model representing a bank customer account
    static class Account {
        private final String accountId;
        private final String customerName;
        private final String mobileNumber;
        private final String accountType;
        private final double balance;
        private final AccountStatus status;

        // Constructor validating account fields including 10-digit mobile number
        public Account(String accountId, String customerName, String mobileNumber,
                       String accountType, double balance, AccountStatus status) {
            if (accountId == null || accountId.trim().isEmpty()) {
                throw new IllegalArgumentException("Account ID must not be empty.");
            }
            if (customerName == null || customerName.trim().isEmpty()) {
                throw new IllegalArgumentException("Customer name must not be empty.");
            }
            if (!isValidMobileNumber(mobileNumber)) {
                throw new IllegalArgumentException("Mobile number must be exactly 10 digits: " + mobileNumber);
            }
            if (accountType == null || accountType.trim().isEmpty()) {
                throw new IllegalArgumentException("Account type must not be empty.");
            }
            if (balance < 0) {
                throw new IllegalArgumentException("Account balance cannot be negative.");
            }
            if (status == null) {
                throw new IllegalArgumentException("Account status must not be null.");
            }
            this.accountId = accountId.trim();
            this.customerName = customerName.trim();
            this.mobileNumber = mobileNumber;
            this.accountType = accountType.trim();
            this.balance = balance;
            this.status = status;
        }

        // Utility method to validate a 10-digit numeric mobile number
        public static boolean isValidMobileNumber(String mobileNumber) {
            return mobileNumber != null && mobileNumber.matches("\\d{10}");
        }

        public String getAccountId() {
            return accountId;
        }

        public String getCustomerName() {
            return customerName;
        }

        public String getMobileNumber() {
            return mobileNumber;
        }

        public String getAccountType() {
            return accountType;
        }

        public double getBalance() {
            return balance;
        }

        public AccountStatus getStatus() {
            return status;
        }

        // Helper method to check if this account is ACTIVE
        public boolean isActive() {
            return this.status == AccountStatus.ACTIVE;
        }
    }

    // Repository managing accounts indexed by unique 10-digit mobile numbers
    static class AccountRepository {
        private final Map<String, Account> accountsByMobile = new HashMap<>();

        // Registers a new account after validating uniqueness of its mobile number
        public void addAccount(Account account) {
            if (account == null) {
                throw new IllegalArgumentException("Account cannot be null.");
            }
            if (accountsByMobile.containsKey(account.getMobileNumber())) {
                throw new IllegalArgumentException(
                        "Duplicate mobile number detected: " + account.getMobileNumber());
            }
            accountsByMobile.put(account.getMobileNumber(), account);
        }

        // Looks up an account by mobile number using Optional.ofNullable (never returns null)
        public Optional<Account> findByMobileNumber(String mobileNumber) {
            if (!Account.isValidMobileNumber(mobileNumber)) {
                return Optional.empty();
            }
            return Optional.ofNullable(accountsByMobile.get(mobileNumber));
        }
    }

    // Searches for a customer account and displays active, inactive, or guest fallback output
    private static void searchAccount(AccountRepository repository, String mobileNumber) {
        System.out.println("========== ACCOUNT SEARCH ==========");
        System.out.println("Search Mobile: " + mobileNumber);

        // Retrieve account safely wrapped in Optional
        Optional<Account> foundAccount = repository.findByMobileNumber(mobileNumber);

        // Handle case where no account exists for the mobile number using orElseGet()
        if (!foundAccount.isPresent()) {
            String guestSessionMessage = foundAccount
                    .map(Account::getCustomerName)
                    .orElseGet(() -> "Temporary guest session created");
            System.out.println("Status       : ACCOUNT NOT FOUND");
            System.out.println("Response     : " + guestSessionMessage);
            System.out.println();
            return;
        }

        // Filter for ACTIVE accounts using Optional.filter()
        Optional<Account> activeAccount = foundAccount.filter(Account::isActive);

        // Display complete details when the account is ACTIVE using Optional.ifPresent()
        activeAccount.ifPresent(account -> {
            System.out.println("Status       : ACCOUNT ACTIVE");
            System.out.println("Account ID   : " + account.getAccountId());
            System.out.println("Customer Name: " + account.getCustomerName());
            System.out.println("Mobile Number: " + account.getMobileNumber());
            System.out.println("Account Type : " + account.getAccountType());
            System.out.printf("Balance      : %.2f%n", account.getBalance());
            System.out.println("Account State: " + account.getStatus());
        });

        // Distinguish INACTIVE accounts from missing accounts
        if (!activeAccount.isPresent()) {
            foundAccount.ifPresent(account -> {
                System.out.println("Status       : ACCOUNT INACTIVE");
                System.out.println("Account ID   : " + account.getAccountId());
                System.out.println("Customer Name: " + account.getCustomerName());
                System.out.println("Message      : Account is not available for transactions.");
            });
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Initialize account repository and load sample customer accounts
        AccountRepository repository = new AccountRepository();
        repository.addAccount(new Account("A101", "Rahul", "9876543210", "SAVINGS", 50000, AccountStatus.ACTIVE));
        repository.addAccount(new Account("A102", "Priya", "9876543211", "CURRENT", 75000, AccountStatus.INACTIVE));
        repository.addAccount(new Account("A103", "Arjun", "9876543212", "SAVINGS", 25000, AccountStatus.ACTIVE));

        // Run sample account recovery searches
        searchAccount(repository, "9876543210");
        searchAccount(repository, "9876543211");
        searchAccount(repository, "9876543215");
    }
}


import java.util.ArrayList;
import java.util.List;

public class EnrollmentRequirement {

    private List<String> requiredDocuments;
    private List<String> submittedDocuments;
    private boolean verified;

    public EnrollmentRequirement() {
        requiredDocuments = new ArrayList<>();
        submittedDocuments = new ArrayList<>();

        requiredDocuments.add("Previous Grades");
        requiredDocuments.add("Certificate of Registration");
        requiredDocuments.add("Other Required Documents");
        
        verified = false;
    }

    public List<String> getRequiredDocuments() {
        return requiredDocuments;
    }

    public void submitDocument(String document) {
        if (requiredDocuments.contains(document)
                && !submittedDocuments.contains(document)) {

            submittedDocuments.add(document);
            verified = false;

            System.out.println("Document submitted successfully.");
        } else {
            System.out.println("Invalid or already submitted document.");
        }
    }

    public boolean isComplete() {
        return submittedDocuments.containsAll(requiredDocuments);
    }

    public void verifyAll() {
        if (isComplete()) {
            verified = true;
            System.out.println("All requirements verified.");
        } else {
            System.out.println("Some documents are still missing.");
        }
    }

    public boolean isVerified() {
        return verified;
    }

    public void displayRequirements() {
        System.out.println("\n===== ENROLLMENT REQUIREMENTS =====");

        for (String document : requiredDocuments) {
            String status = submittedDocuments.contains(document)
                    ? "SUBMITTED" : "MISSING";

            System.out.println(document + " - " + status);
        }

        System.out.println("Verified: " + verified);
    }
}

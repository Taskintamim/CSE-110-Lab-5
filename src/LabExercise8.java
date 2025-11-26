public class LabExercise8 {
    public static void main(String[] args) {
        String ticket = "   Alice Roberts :   I want a REFUND because my order was delayed.   ";
        ticket = ticket.trim();
        int colonIndex = ticket.indexOf(":");
        String customerName = ticket.substring(0, colonIndex).trim();
        String issueText = ticket.substring(colonIndex + 1).trim();
        String issueLower = issueText.toLowerCase();
        String detectedIssue;
        if (issueLower.contains("refund")) {
            detectedIssue = "Refund Request";
        } else if (issueLower.contains("delay")) {
            detectedIssue = "Delivery Delay Complaint";
        } else if (issueLower.contains("cancel")) {
            detectedIssue = "Order Cancellation Request";
        } else {
            detectedIssue = "General Inquiry";
        }
        System.out.println("Customer Name: " + customerName);
        System.out.println("Issue Type: " + detectedIssue);
        System.out.println("Issue Details: " + issueText);
    }
}
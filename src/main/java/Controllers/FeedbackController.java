package Controllers;

import enumrations.FeedbackStatus;
import enumrations.FeedbackType;
import model.Feedback;
import model.Gym;
import java.util.List;
import java.util.stream.Collectors;

public class FeedbackController {


   private FeedbackController() {

   }

    // 1. Create new feedback
    public static Feedback createFeedback(String id, String submittedBy, String content, FeedbackType type) {
        Feedback feedback = new Feedback(id, submittedBy, content, type);
        Gym.addFeedback(feedback);  // Add the feedback to the Gym's static feedback list
        return feedback;
    }

    // 2. Update feedback status (admin can change the status)
    public static void updateStatus(String feedbackId, FeedbackStatus newStatus) {
        Feedback feedback = findFeedbackById(feedbackId);
        if (feedback != null) {
            feedback.setStatus(newStatus);  // Update the status
            System.out.println("Feedback status updated to: " + newStatus);
        } else {
            System.out.println("Feedback not found!");
        }
    }

    // 3. Admin responds to feedback
    public static void adminRespond(String feedbackId, String response) {
        Feedback feedback = findFeedbackById(feedbackId);
        if (feedback != null) {
            feedback.respond(response);  // Admin responds and marks feedback as resolved
            System.out.println("Admin response added: " + response);
        } else {
            System.out.println("Feedback not found!");
        }
    }

    // 4. List all feedback (e.g., for admin to view)
    public static List<Feedback> listAllFeedback() {
        return Gym.getFeedbackList();
    }

    // 5. List feedback by status (filtering feedback by status)
    public static List<Feedback> listFeedbackByStatus(FeedbackStatus status) {
        return Gym.getFeedbackList().stream()
                .filter(feedback -> feedback.getStatus() == status)
                .collect(Collectors.toList());
    }

    // 6. Find feedback by ID
    public static Feedback findFeedbackById(String feedbackId) {
        return Gym.getFeedbackList().stream()
                .filter(feedback -> feedback.getId().equals(feedbackId))
                .findFirst()
                .orElse(null);  // Return null if not found
    }
}

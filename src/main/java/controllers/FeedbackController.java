package controllers;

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




    public static List<Feedback> listAllFeedback() {
        return Gym.getFeedbackList();
    }

    public static List<Feedback> listFeedbackByStatus(FeedbackStatus status) {
        return Gym.getFeedbackList().stream()
                .filter(feedback -> feedback.getStatus() == status)
                .collect(Collectors.toList());
    }

    public static Feedback findFeedbackById(String feedbackId) {
        return Gym.getFeedbackList().stream()
                .filter(feedback -> feedback.getId().equals(feedbackId))
                .findFirst()
                .orElse(null);  // Return null if not found
    }

    public static void updateFeedback(Feedback feedbackToRespond) {
       Gym.removeFeedback(feedbackToRespond.getId());
       Gym.addFeedback(feedbackToRespond);
    }
}

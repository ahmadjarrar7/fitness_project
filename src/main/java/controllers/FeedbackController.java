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



    public static void addFeedback(Feedback feedback) {
       Gym.addFeedback(feedback);
    }
    public static List<Feedback> listFeedbackByStatus(FeedbackStatus status) {
        return Gym.getFeedbackList().stream()
                .filter(feedback -> feedback.getStatus() == status)
                .collect(Collectors.toList());
    }

    public static Feedback findFeedbackById(String feedbackId) {
        return Gym.getFeedbackList().stream()
                .filter(feedback -> feedback.getFeedbackId().equals(feedbackId))
                .findFirst()
                .orElse(null);  // Return null if not found
    }

    public static void updateFeedback(Feedback feedbackToRespond) {
       Gym.removeFeedback(feedbackToRespond.getFeedbackId());
       Gym.addFeedback(feedbackToRespond);
    }
}

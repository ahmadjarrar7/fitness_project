package controllers;

import model.Content;
import model.Gym;

import java.util.List;

public class ContentController {
  private ContentController(){

  }
  public static List<Content> getContentList(){
      return Gym.getContentManagementSystem().viewPendingContent();
  }
}

package week_11;

import java.util.ArrayList;
import java.util.List;

enum EventType {
  SLANG_DETECTED, APPROVED;
}


class Comment {
  private String text;
  private int userId;

  public Comment(String text, int userId) {
    this.text = text;
    this.userId = userId;
  }

  public String getText() {
    return text;
  }

  public int getUserId() {
    return userId;
  }
}


class CommentModerator {
  private List<CommentObserver> observers = new ArrayList<>();

  public void addObserver(CommentObserver observer) {
    observers.add(observer);
  }

  public void removeObserver(CommentObserver observer) {
    observers.remove(observer);
  }

  private void notifyObservers(Comment comment, EventType eventType) {
    for (CommentObserver observer : observers) {
      observer.onUpdate(comment, eventType);
    }
  }

  public void processComment(Comment comment) {
    if (containsSlang(comment.getText())) {
      notifyObservers(comment, EventType.SLANG_DETECTED);
    } else {
      notifyObservers(comment, EventType.APPROVED);
    }
  }

  private boolean containsSlang(String text) {
    return text.contains("stupid") || text.contains("dumb");
  }
}


interface CommentObserver {
  void onUpdate(Comment comment, EventType eventType);
}


class EmailService implements CommentObserver {
  public void onUpdate(Comment comment, EventType eventType) {
    if (eventType.equals(EventType.SLANG_DETECTED)) {
      System.out.println("Sending email to user and admin...");
    }
  }
}


class UserService implements CommentObserver {
  public void onUpdate(Comment comment, EventType eventType) {
    if (eventType.equals(EventType.SLANG_DETECTED)) {
      System.out.println("Banning user: " + comment.getUserId());
    }
  }
}


public class Main {
  public static void main(String[] args) {
    CommentModerator moderator = new CommentModerator();

    moderator.addObserver(new EmailService());
    moderator.addObserver(new UserService());

    Comment c1 = new Comment("You are stupid", 101);
    Comment c2 = new Comment("Nice post!", 102);

    moderator.processComment(c1);
    moderator.processComment(c2);
  }
}

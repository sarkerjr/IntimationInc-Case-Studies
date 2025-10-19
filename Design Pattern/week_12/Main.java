package week_12;

interface CommentState {
  void edit(Comment comment, String newText);

  void delete(Comment comment);
}


class PendingState implements CommentState {
  public void edit(Comment comment, String newText) {
    comment.setText(newText);
    System.out.println("Comment edited successfully.");
  }

  public void delete(Comment comment) {
    System.out.println("Comment deleted successfully");
    comment.setDeleted(true);
  }
}


class LiveState implements CommentState {
  public void edit(Comment comment, String newText) {
    System.out.println("Cannot edit a live comment!");
  }

  public void delete(Comment comment) {
    System.out.println("Live comment deleted successfully.");
    comment.setDeleted(true);
  }
}


class UsefulState implements CommentState {
  public void edit(Comment comment, String newText) {
    System.out.println("Cannot edit a useful comment!");
  }

  public void delete(Comment comment) {
    System.out.println("Cannot delete a useful comment!");
  }
}


class Comment {
  private CommentState state;
  private String text;
  private boolean deleted = false;

  public Comment(String text, CommentState initialState) {
    this.text = text;
    this.state = initialState;
  }

  public void setState(CommentState state) {
    this.state = state;
  }

  public void edit(String newText) {
    state.edit(this, newText);
  }

  public void delete() {
    state.delete(this);
  }

  public void setText(String text) {
    this.text = text;
  }

  public String getText() {
    return text;
  }

  public boolean isDeleted() {
    return deleted;
  }

  public void setDeleted(boolean deleted) {
    this.deleted = deleted;
  }
}

package week_2;

enum Role {
  ADMIN, USER;
}


class User {
  String name;
  Role role;
  int reputation;

  public User(String name, Role role) {
    this.name = name;
    this.role = role;
    this.reputation = 0;
  }
}


class Post {
  String title;
  User author;

  public Post(String title, User author) {
    this.title = title;
    this.author = author;
  }
}


interface SupportScorer {
  void addScore(User supporter, Post post);
}


class AdminSupportScorer implements SupportScorer {
  public void addScore(User supporter, Post post) {
    post.author.reputation += 5;
  }
}


class NormalUserSupportScorer implements SupportScorer {
  public void addScore(User supporter, Post post) {
    post.author.reputation += 1;
  }
}


class SupportScorerFactory {
  public static SupportScorer getScorer(User user) {
    switch (user.role) {
      case ADMIN:
        return new AdminSupportScorer();
      case USER:
        return new NormalUserSupportScorer();
      default:
        throw new IllegalArgumentException("Invalid role: " + user.role);
    }
  }
}

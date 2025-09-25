import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

class Article {
  int id;
  String title;
  String content;
}


class Role {
  String name;

  Role(String name) {
    this.name = name;
  }
}


interface Stage {
  void addRole(Role role);
}


class Drafted implements Stage {
  ArrayList<Role> roles = new ArrayList<>();

  public void addRole(Role role) {
    roles.add(role);
  }
}


class Reviewed implements Stage {
  ArrayList<Role> roles = new ArrayList<>();

  public void addRole(Role role) {
    roles.add(role);
  }
}


class Published implements Stage {
  ArrayList<Role> roles = new ArrayList<>();

  public void addRole(Role role) {
    roles.add(role);
  }
}


interface Action {
  void perform(Article article);
}


class DraftAction implements Action {
  public void perform(Article article) {
    System.out.println("Article drafted");
  }
}


class ReviewAction implements Action {
  public void perform(Article article) {
    System.out.println("Article reviewed");
  }
}


class PublishAction implements Action {
  public void perform(Article article) {
    System.out.println("Article published");
  }
}


class ActionExecutor {
  private Map<Stage, Action> actions = new HashMap<>();

  void register(Stage stage, Action action) {
    actions.put(stage, action);
  }

  void execute(Stage stage, Article article) {
    if (actions.containsKey(stage)) {
      actions.get(stage).perform(article);
    }
  }
}


class Transition {
  Stage from;
  Stage to;
  Set<String> allowedRoles;

  Transition(Stage from, Stage to, Set<String> allowedRoles) {
    this.from = from;
    this.to = to;
    this.allowedRoles = allowedRoles;
  }

  boolean isAllowed(Stage current, String role) {
    return current == from && allowedRoles.contains(role);
  }
}


class StateMachine {
  private Map<Stage, List<Transition>> transitions = new HashMap<>();

  void addTransition(Transition transition) {
    transitions.computeIfAbsent(transition.from, k -> new ArrayList<>()).add(transition);
  }

  Stage move(Stage current, String role) {
    List<Transition> possible = transitions.getOrDefault(current, List.of());
    for (Transition t : possible) {
      if (t.isAllowed(current, role)) {
        return t.to;
      }
    }
    throw new IllegalStateException("Transition not allowed for role: " + role);
  }
}


class Main {
  public static void main(String[] args) {
    Role editor = new Role("EDITOR");
    Role reviewer = new Role("REVIEWER");
    Role translator = new Role("TRANSLATOR");
    Role publisher = new Role("PUBLISHER");

    Drafted drafted = new Drafted();
    Reviewed reviewed = new Reviewed();
    Published published = new Published();

    drafted.addRole(editor);
    reviewed.addRole(reviewer);
    published.addRole(translator);
    published.addRole(publisher);

    ActionExecutor executor = new ActionExecutor();
    executor.register(drafted, new DraftAction());
    executor.register(reviewed, new ReviewAction());
    executor.register(published, new PublishAction());

    StateMachine machine = new StateMachine();

    machine.addTransition(new Transition(drafted, reviewed, Set.of("EDITOR")));
    machine.addTransition(new Transition(reviewed, published, Set.of("REVIEWER")));
    machine.addTransition(new Transition(published, published, Set.of("TRANSLATOR", "PUBLISHER")));

    Article article = new Article();

    executor.execute(drafted, article);
    Stage current = machine.move(drafted, "EDITOR");
    System.out.println("Current stage: " + current);

    executor.execute(reviewed, article);
    current = machine.move(reviewed, "REVIEWER");
    System.out.println("Current stage: " + current);

    executor.execute(published, article);
    current = machine.move(published, "PUBLISHER");
    System.out.println("Current stage: " + current);
  }
}

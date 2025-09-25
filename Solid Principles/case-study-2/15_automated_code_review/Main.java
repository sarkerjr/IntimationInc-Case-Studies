interface Language {
  void addRule(Rule rule);
}


interface Rule {
  void apply();
}


interface Scanner {
  void scan(Language language);
}


interface Report {
  void generateReport(Language language);
}


interface Feedback {
  void generateFeedback(Language language);
}


class CodeReviewer {
  private Language language;
  private Scanner scanner;
  private Report report;
  private Feedback feedback;

  public CodeReviewer(Language language, Scanner scanner, Report report, Feedback feedback) {
    this.language = language;
    this.scanner = scanner;
    this.report = report;
    this.feedback = feedback;
  }

  public void review() {
    scanner.scan(language);
    report.generateReport(language);
    feedback.generateFeedback(language);
  }
}

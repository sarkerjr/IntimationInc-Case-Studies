package week_9;


interface GrammarService {
  String checkGrammar(String text);
}


interface BrevityService {
  String analyzeBrevity(String text);
}


interface PlagiarismService {
  String checkPlagiarism(String text);
}


class GrammarlyService implements GrammarService {
  public String checkGrammar(String text) {
    return "Grammar OK";
  }
}


class GeminiService implements BrevityService {
  public String analyzeBrevity(String text) {
    return "Brevity Good";
  }
}


class CopyNotService implements PlagiarismService {
  public String checkPlagiarism(String text) {
    return "No plagiarism found";
  }
}


class GrammarCheckAPI {
  public String analyzeText(String content) {
    return "GrammarCheck: Grammar OK";
  }
}


class GrammarCheckAdapter implements GrammarService {
  private GrammarCheckAPI grammarCheckAPI = new GrammarCheckAPI();

  @Override
  public String checkGrammar(String text) {
    String result = grammarCheckAPI.analyzeText(text);
    return "Modified: " + result;
  }
}


class QualityCheckerFacade {
  private GrammarService grammarly;
  private BrevityService gemini;
  private PlagiarismService copyNot;

  public QualityCheckerFacade(GrammarService grammarly, BrevityService gemini,
      PlagiarismService copyNot) {
    this.grammarly = grammarly;
    this.gemini = gemini;
    this.copyNot = copyNot;
  }

  public String checkPost(String text) {
    String grammar = grammarly.checkGrammar(text);
    String brevity = gemini.analyzeBrevity(text);
    String plagiarism = copyNot.checkPlagiarism(text);

    return String.format("""
        Quality Report:
        - %s
        - %s
        - %s
        """, grammar, brevity, plagiarism);
  }
}

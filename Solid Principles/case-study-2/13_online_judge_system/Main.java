import java.lang.Exception;

interface TestCase {
  String getInput();

  String getExpectedOutput();
}


interface Language {
  ExecutionResult execute(TestCase testCase);
}


class ExecutionResult {
  private final boolean success;
  private final String output;
  private final Exception exception;

  public ExecutionResult(boolean success, String output, Exception exception) {
    this.success = success;
    this.output = output;
    this.exception = exception;
  }

  public boolean isSuccess() {
    return success;
  }

  public String getOutput() {
    return output;
  }

  public Exception getException() {
    return exception;
  }
}


interface ErrorFormatter {
  String format(Exception exception);
}


class Logger {
  private ErrorFormatter formatter;

  public Logger(ErrorFormatter formatter) {
    this.formatter = formatter;
  }

  public void log(Exception exception) {
    String formatted = formatter.format(exception);
    System.out.println(formatted);
  }
}


class CodeRunner {
  private final TestCase testCase;
  private final Language language;
  private final Logger logger;

  public CodeRunner(TestCase testCase, Language language, Logger logger) {
    this.testCase = testCase;
    this.language = language;
    this.logger = logger;
  }

  public void run() {
    ExecutionResult result = language.execute(testCase);
    if (result.isSuccess()) {
      System.out.println("Test passed! Output: " + result.getOutput());
    } else if (result.getException() != null) {
      logger.log(result.getException());
    } else {
      System.out.println("Test failed. Expected " + testCase.getExpectedOutput() + " but got "
          + result.getOutput());
    }
  }
}


class JavaLanguage implements Language {
  public ExecutionResult execute(TestCase testCase) {
    try {
      String result = "5";
      boolean success = result.equals(testCase.getExpectedOutput());
      return new ExecutionResult(success, result, null);
    } catch (Exception e) {
      return new ExecutionResult(false, null, e);
    }
  }
}


class JavaTestCase implements TestCase {
  public String getInput() {
    return "2 3";
  }

  public String getExpectedOutput() {
    return "5";
  }
}


class JavaErrorFormatter implements ErrorFormatter {
  public String format(Exception exception) {
    return "Java error: " + exception.getMessage();
  }
}


public class Main {
  public static void main(String[] args) {
    TestCase testCase = new JavaTestCase();
    Language java = new JavaLanguage();
    Logger logger = new Logger(new JavaErrorFormatter());

    CodeRunner runner = new CodeRunner(testCase, java, logger);
    runner.run();
  }
}

package week_7;

interface ReportFormatter {
  String format(String title, String data);
}


class JSONFormatter implements ReportFormatter {
  public String format(String title, String data) {
    return "JSON Formatter" + data;
  }
}


class HTMLFormatter implements ReportFormatter {
  public String format(String title, String data) {
    return "HTML Formatter" + data;
  }
}


abstract class Report {
  protected ReportFormatter formatter;

  protected Report(ReportFormatter formatter) {
    this.formatter = formatter;
  }

  public abstract String generate();
}


class UserReport extends Report {
  public UserReport(ReportFormatter formatter) {
    super(formatter);
  }

  public String generate() {
    return formatter.format("User Signup Report", "User Data");
  }
}


class PaymentReport extends Report {
  public PaymentReport(ReportFormatter formatter) {
    super(formatter);
  }

  public String generate() {
    return formatter.format("Payment Report", "Payment Data");
  }
}


public class Main {
  public static void main(String[] args) {
    ReportFormatter json = new JSONFormatter();
    ReportFormatter html = new HTMLFormatter();

    Report userReport = new UserReport(json);
    Report paymentReport = new PaymentReport(html);

    System.out.println(userReport.generate());
    System.out.println(paymentReport.generate());
  }
}

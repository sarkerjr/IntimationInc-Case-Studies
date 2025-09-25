
import java.util.ArrayList;

interface Service {

}


class ComputeService implements Service {

}


interface Pricing {
  double calculate();
}


interface Discount {
  double apply(double price);
}


interface Tax {
  double calculate(double price);

}


interface Billing {
  void calculate();
}


class BillingEngine implements Billing {
  private Pricing pricing;
  private Discount discount;
  private Tax tax;

  public BillingEngine(Pricing pricing, Discount discount, Tax tax) {
    this.pricing = pricing;
    this.discount = discount;
    this.tax = tax;
  }

  public void calculate() {
    double price = pricing.calculate();
    double discountAmount = discount.apply(price);
    double taxAmount = tax.calculate(price);
    double total = price - discountAmount + taxAmount;
    System.out.println("Total: " + total);
  }
}


interface InvoiceRule {
  void apply();
}


interface Invoice {
  void addRule(InvoiceRule rule);

  void print();
}


class ComputeServiceInvoice implements Invoice {
  ArrayList<InvoiceRule> rules = new ArrayList<>();

  public void addRule(InvoiceRule rule) {
    rules.add(rule);
  }

  public void print() {
    for (InvoiceRule rule : rules) {
      rule.apply();
    }
  }
}


interface Forecast {
  double projectUsage(Service service);
}


class ComputeServiceForecast implements Forecast {
  public double projectUsage(Service service) {
    return 0.0;
  }
}

interface TaxableItem {
  double getPrice();
}


interface TaxRule {
  double apply(TaxableItem item);
}


class TaxSlab implements TaxRule {
  double min;
  double max;
  double rate;

  public TaxSlab(double min, double max, double rate) {
    this.min = min;
    this.max = max;
    this.rate = rate;
  }

  public double apply(TaxableItem item) {
    double price = item.getPrice();
    if (price >= min && price <= max) {
      return price * rate;
    }
    return 0;
  }
}


class Exception implements TaxRule {
  public double apply(TaxableItem item) {
    return 0;
  }
}


class Discount implements TaxRule {
  public double apply(TaxableItem item) {
    return 0;
  }
}


interface Jurisdiction {
  void addRule(TaxRule rule);

  double calculateTax(TaxableItem item);
}


interface ProductCategory {
  void addRule(TaxRule rule);

  double calculateTax(TaxableItem item);
}


interface TaxDataProvider {
  void loadData();
}


class TaxEngine {
  TaxDataProvider dataProvider;

  public TaxEngine(TaxDataProvider dataProvider) {
    this.dataProvider = dataProvider;
  }

  public double calculateTax(TaxableItem item, Jurisdiction jurisdiction,
      ProductCategory productCategory) {
    return jurisdiction.calculateTax(item) + productCategory.calculateTax(item);
  }
}

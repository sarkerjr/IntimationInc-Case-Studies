import java.util.ArrayList;
import java.util.List;

interface Step {
  void execute();
}


interface Validator {
}


interface Logger {
}


class BasicValidator implements Step {
  public void execute() {};
}


class BaseLogger implements Step {
  public void execute() {};
}


interface PricingAlgorithm {
  void addSteps(Step step);

  void execute();
}


class DirectAlgorithm implements PricingAlgorithm {
  List<Step> steps = new ArrayList<>();

  public void addSteps(Step step) {}

  public void execute() {
    for (Step step : steps) {
      step.execute();
    }
  }
}


class PricingEngine {
  PricingAlgorithm pricingAlgorithm;

  PricingEngine(PricingAlgorithm pricingAlgorithm) {
    this.pricingAlgorithm = pricingAlgorithm;
  }

  void calculate() {
    pricingAlgorithm.execute();
  }
}


public class Main {
  public static void main(String[] args) {
    DirectAlgorithm algorithm = new DirectAlgorithm();
    algorithm.addSteps(new BasicValidator());
    algorithm.addSteps(new BaseLogger());
    algorithm.execute();

    PricingEngine engine = new PricingEngine(algorithm);
    engine.calculate();
  }
}

interface Plan {
  BillingStrategy getBillingStrategy();
}


interface BillingStrategy {
  double calculateBill(Usage usage, Plan plan);
}


class Usage {
  private int units;

  public int getUnits() {
    return units;
  }
}


interface SubscriptionState {
  void activate(Subscription subscription);

  void pause(Subscription subscription);

  void cancel(Subscription subscription);

  void resume(Subscription subscription);
}


class Subscription {
  private Plan plan;
  private SubscriptionState state;

  public Subscription(Plan plan, SubscriptionState state) {
    this.plan = plan;
    this.state = state;
  }

  public Plan getPlan() {
    return plan;
  }

  public void setState(SubscriptionState state) {
    this.state = state;
  }

  public void activate() {
    state.activate(this);
  }

  public void pause() {
    state.pause(this);
  }

  public void cancel() {
    state.cancel(this);
  }

  public void resume() {
    state.resume(this);
  }
}


interface PaymentGateway {
  void charge(double amount);

  void refund(double amount);
}


class BillingEngine {
  private PaymentGateway paymentGateway;

  public BillingEngine(PaymentGateway gateway) {
    this.paymentGateway = gateway;
  }

  public void processBilling(Subscription subscription, Usage usage) {
    double amount =
        subscription.getPlan().getBillingStrategy().calculateBill(usage, subscription.getPlan());
    paymentGateway.charge(amount);
  }
}

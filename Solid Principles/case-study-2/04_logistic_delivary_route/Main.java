import java.util.ArrayList;
import java.util.List;

interface Route {
  void addConstraint(Constraint constraint);

  List<Constraint> getConstraints();
}


interface Algorithm {
  void calculate(Route route);
}


interface Constraint {
  void apply();
}


class ExpressRoute implements Route {
  ArrayList<Constraint> constraints = new ArrayList<>();

  public void addConstraint(Constraint constraint) {
    constraints.add(constraint);
  }

  public ArrayList<Constraint> getConstraints() {
    return constraints;
  }
}


class StandardRoute implements Route {
  ArrayList<Constraint> constraints = new ArrayList<>();

  public void addConstraint(Constraint constraint) {
    constraints.add(constraint);
  }

  public ArrayList<Constraint> getConstraints() {
    return constraints;
  }
}


class AvoidTollRoads implements Constraint {
  public void apply() {}
}


class SkipConstactions implements Constraint {
  public void apply() {}
}


class DijkstraAlgorithm implements Algorithm {
  public void calculate(Route route) {}
}


class GeneticAlgorithm implements Algorithm {
  public void calculate(Route route) {}
}


class RouteCalculator {
  Algorithm algorithm;
  Route route;

  public RouteCalculator(Algorithm algorithm, Route route) {
    this.algorithm = algorithm;
    this.route = route;
  }

  public void calculate() {
    algorithm.calculate(route);
  }
}


class Main {
  public static void main(String[] args) {
    Constraint constraint = new AvoidTollRoads();
    Constraint constraint2 = new SkipConstactions();

    Route route = new ExpressRoute();
    route.addConstraint(constraint);
    route.addConstraint(constraint2);

    Algorithm algorithm = new GeneticAlgorithm();

    RouteCalculator calculator = new RouteCalculator(algorithm, route);
    calculator.calculate();
  }
}

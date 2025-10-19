package week_6;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

interface LibraryItem {
  String getTitle();

  void showDetails();
}


class Book implements LibraryItem {
  private String title;

  public Book(String title) {
    this.title = title;
  }

  public String getTitle() {
    return title;
  }

  public void showDetails() {
    System.out.println("Book: " + title);
  }
}


class BundleComposite implements LibraryItem {
  private String title;
  private List<LibraryItem> items = new ArrayList<>();

  public BundleComposite(String title) {
    this.title = title;
  }

  public void addItem(LibraryItem item) {
    items.add(item);
  }

  public String getTitle() {
    return title;
  }

  public void showDetails() {
    System.out.println("Bundle: " + title);
    for (LibraryItem item : items) {
      item.showDetails();
    }
  }
}


interface BundleRepository {
  BundleComposite getBundleById(int id);
}



class RealBundleRepository implements BundleRepository {
  public BundleComposite getBundleById(int id) {
    return new BundleComposite("Bundle " + id);
  }
}


class CachedBundleRepository implements BundleRepository {
  private RealBundleRepository repo;
  private Map<Integer, BundleComposite> cache = new HashMap<>();

  public CachedBundleRepository(RealBundleRepository repo) {
    this.repo = repo;
  }

  public BundleComposite getBundleById(int id) {
    if (!cache.containsKey(id)) {
      cache.put(id, repo.getBundleById(id));
    }
    return cache.get(id);
  }
}


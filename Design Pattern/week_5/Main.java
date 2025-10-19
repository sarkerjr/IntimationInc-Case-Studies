package week_5;

import java.util.ArrayList;
import java.util.List;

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

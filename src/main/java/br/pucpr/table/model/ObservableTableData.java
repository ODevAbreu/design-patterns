package br.pucpr.table.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Base para dados de tabela que avisam observadores quando mudam (o "Subject" do padrão Observer).
 *
 * <p>Subclasses (como {@link PaginatedTableData}) chamam {@link #notifyObservers()} sempre que seu
 * estado muda, e todos os observadores registrados são avisados.
 */
public abstract class ObservableTableData implements TableData {
  private final List<TableDataObserver> observers = new ArrayList<>();

  public void addObserver(TableDataObserver observer) {
    if (observer != null && !observers.contains(observer)) {
      observers.add(observer);
    }
  }

  public void removeObserver(TableDataObserver observer) {
    observers.remove(observer);
  }

  protected void notifyObservers() {
    for (final var observer : observers) {
      observer.changed(this);
    }
  }
}

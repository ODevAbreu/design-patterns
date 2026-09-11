package br.pucpr.table.model;

/**
 * Observador de dados de tabela (padrão Observer).
 *
 * <p>Quem quiser ser avisado sempre que os dados mudarem — por exemplo uma {@code Table} que precisa
 * se redesenhar — implementa esta interface e se registra em um {@link ObservableTableData}.
 */
public interface TableDataObserver {
  /**
   * Chamado sempre que os dados observados mudam.
   *
   * @param data os dados que acabaram de mudar
   */
  void changed(TableData data);
}

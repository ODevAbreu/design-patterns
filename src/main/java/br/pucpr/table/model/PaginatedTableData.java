package br.pucpr.table.model;

public class PaginatedTableData extends ObservableTableData {
    private final TableData source;
    private final int pageSize;
    private int page;

    public PaginatedTableData(TableData source, int pageSize) {
        if (source == null) {
            throw new IllegalArgumentException("Source data cannot be null");
        }

        if (pageSize <= 0) {
            throw new IllegalArgumentException("Page size must be greater than zero");
        }

        this.source = source;
        this.pageSize = pageSize;
        this.page = 0;
    }

    public int getPage() {
        return page;
    }

    public int getPageSize() {
        return pageSize;
    }

    public int getTotalPages() {
        return (int) Math.ceil((double) source.rowCount() / pageSize);
    }

    public boolean hasNext() {
        return page + 1 < getTotalPages();
    }

    public boolean hasPrevious() {
        return page > 0;
    }

    public void next() {
        if (hasNext()) {
            setPage(page + 1);
        }
    }

    public void previous() {
        if (hasPrevious()) {
            setPage(page - 1);
        }
    }

    public void first() {
        setPage(0);
    }

    public void last() {
        setPage(Math.max(0, getTotalPages() - 1));
    }

    public void goTo(int page) {
        if (page < 0 || page >= getTotalPages()) {
            throw new IllegalArgumentException(
                    "Page must be between 0 and " + (getTotalPages() - 1));
        }

        setPage(page);
    }

    /** Atualiza a página e, se ela realmente mudou, avisa os observadores. */
    private void setPage(int newPage) {
        if (newPage == page) {
            return;
        }
        this.page = newPage;
        notifyObservers();
    }

    public int totalRows() {
        return source.rowCount();
    }

    @Override
    public int rowCount() {
        int start = page * pageSize;
        return Math.min(pageSize, source.rowCount() - start);
    }

    @Override
    public int colCount() {
        return source.colCount();
    }

    @Override
    public String header(int col) {
        return source.header(col);
    }

    @Override
    public String get(int row, int col) {
        int sourceRow = page * pageSize + row;
        return source.get(sourceRow, col);
    }
}

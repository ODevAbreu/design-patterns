package br.pucpr.table.model;

public class PaginatedTableData implements TableData {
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
            page++;
        }
    }

    public void previous() {
        if (hasPrevious()) {
            page--;
        }
    }

    public void first() {
        page = 0;
    }

    public void last() {
        page = Math.max(0, getTotalPages() - 1);
    }

    public void goTo(int page) {
        if (page < 0 || page >= getTotalPages()) {
            throw new IllegalArgumentException(
                    "Page must be between 0 and " + (getTotalPages() - 1));
        }

        this.page = page;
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

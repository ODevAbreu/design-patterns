package br.pucpr.table;

import br.pucpr.table.model.PaginatedTableData;
import br.pucpr.table.model.TableData;

public class Pagination {
    private final PaginatedTableData data;

    public Pagination(TableData source, int pageSize) {
        this.data = new PaginatedTableData(source, pageSize);
    }

    public TableData data() {
        return data;
    }

    public int page() {
        return data.getPage();
    }

    public int pageSize() {
        return data.getPageSize();
    }

    public int totalPages() {
        return data.getTotalPages();
    }

    public boolean hasNext() {
        return data.hasNext();
    }

    public boolean hasPrevious() {
        return data.hasPrevious();
    }

    public void next() {
        data.next();
    }

    public void previous() {
        data.previous();
    }

    public void first() {
        data.first();
    }

    public void last() {
        data.last();
    }

    public void goTo(int page) {
        data.goTo(page);
    }
}

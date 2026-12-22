package cz.kso.fabric.common.api;

import java.util.List;

public interface ListDTO<T> {

    List<T> getItems();

    Long getTotal();

    Integer getPage();

    Integer getLimit();

    Long getTotalPages();
}

package org.apache.logging.log4j.core.filter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/filter/Filterable.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface Filterable implements org.apache.logging.log4j.core.LifeCycle {

    // ========== МЕТОДЫ ==========

    public abstract void addFilter(org.apache.logging.log4j.core.Filter arg0);

    public abstract void removeFilter(org.apache.logging.log4j.core.Filter arg0);

    public abstract org.apache.logging.log4j.core.Filter getFilter();

    public abstract boolean hasFilter();

    public abstract boolean isFiltered(org.apache.logging.log4j.core.LogEvent arg0);

}

package org.apache.logging.log4j.core.filter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/filter/AbstractFilterable.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractFilterable extends org.apache.logging.log4j.core.AbstractLifeCycle implements org.apache.logging.log4j.core.filter.Filterable {

    // ========== ПОЛЯ ==========
    private volatile org.apache.logging.log4j.core.Filter filter;

    // ========== МЕТОДЫ ==========

    protected AbstractFilterable(org.apache.logging.log4j.core.Filter arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.<init>
        // Доступ к полям: org.apache.logging.log4j.core.filter.AbstractFilterable.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractFilterable() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.AbstractLifeCycle.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.Filter getFilter() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.filter.AbstractFilterable.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized void addFilter(org.apache.logging.log4j.core.Filter arg0) {
        // Байткод инструкций: 43
        // Вызовы методов: org.apache.logging.log4j.core.filter.CompositeFilter.addFilter, org.apache.logging.log4j.core.filter.CompositeFilter.createFilters
        // Доступ к полям: org.apache.logging.log4j.core.filter.AbstractFilterable.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void removeFilter(org.apache.logging.log4j.core.Filter arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: java.lang.Object.equals, org.apache.logging.log4j.core.filter.CompositeFilter.removeFilter, org.apache.logging.log4j.core.filter.CompositeFilter.size, org.apache.logging.log4j.core.filter.CompositeFilter.iterator, java.util.Iterator.next и другие...
        // Доступ к полям: org.apache.logging.log4j.core.filter.AbstractFilterable.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasFilter() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.logging.log4j.core.filter.AbstractFilterable.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void start() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilterable.setStarting, org.apache.logging.log4j.core.Filter.start, org.apache.logging.log4j.core.filter.AbstractFilterable.setStarted
        // Доступ к полям: org.apache.logging.log4j.core.filter.AbstractFilterable.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilterable.stop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean stop(long arg0, java.util.concurrent.TimeUnit arg1, boolean arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.logging.log4j.core.filter.AbstractFilterable.setStopping, org.apache.logging.log4j.core.LifeCycle2.stop, org.apache.logging.log4j.core.Filter.stop, org.apache.logging.log4j.core.filter.AbstractFilterable.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.filter.AbstractFilterable.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isFiltered(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.Filter.filter
        // Доступ к полям: org.apache.logging.log4j.core.filter.AbstractFilterable.filter, org.apache.logging.log4j.core.Filter$Result.DENY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/ConditionalFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface ConditionalFileFilter {

    // ========== МЕТОДЫ ==========

    public abstract void addFileFilter(org.apache.commons.io.filefilter.IOFileFilter arg0);

    public abstract java.util.List getFileFilters();

    public abstract boolean removeFileFilter(org.apache.commons.io.filefilter.IOFileFilter arg0);

    public abstract void setFileFilters(java.util.List arg0);

}

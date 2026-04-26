package org.apache.commons.io.filefilter;

// Декомпилировано с демаппингом из: org/apache/commons/io/filefilter/IOFileFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface IOFileFilter implements java.io.FileFilter, java.io.FilenameFilter {

    // ========== МЕТОДЫ ==========

    public abstract boolean accept(java.io.File arg0);

    public abstract boolean accept(java.io.File arg0, java.lang.String arg1);

}

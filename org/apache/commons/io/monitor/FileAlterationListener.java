package org.apache.commons.io.monitor;

// Декомпилировано с демаппингом из: org/apache/commons/io/monitor/FileAlterationListener.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface FileAlterationListener {

    // ========== МЕТОДЫ ==========

    public abstract void onStart(org.apache.commons.io.monitor.FileAlterationObserver arg0);

    public abstract void onDirectoryCreate(java.io.File arg0);

    public abstract void onDirectoryChange(java.io.File arg0);

    public abstract void onDirectoryDelete(java.io.File arg0);

    public abstract void onFileCreate(java.io.File arg0);

    public abstract void onFileChange(java.io.File arg0);

    public abstract void onFileDelete(java.io.File arg0);

    public abstract void onStop(org.apache.commons.io.monitor.FileAlterationObserver arg0);

}

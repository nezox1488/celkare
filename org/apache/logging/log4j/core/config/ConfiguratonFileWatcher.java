package org.apache.logging.log4j.core.config;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/config/ConfiguratonFileWatcher.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ConfiguratonFileWatcher implements org.apache.logging.log4j.core.util.FileWatcher {

    // ========== ПОЛЯ ==========
    private final org.apache.logging.log4j.core.config.Reconfigurable reconfigurable;
    private final java.util.List configurationListeners;
    private final org.apache.logging.log4j.core.util.Log4jThreadFactory threadFactory;

    // ========== МЕТОДЫ ==========

    public ConfiguratonFileWatcher(org.apache.logging.log4j.core.config.Reconfigurable arg0, java.util.List arg1) {
        // Байткод инструкций: 13
        // Строковые константы: "ConfiguratonFileWatcher"
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.core.util.Log4jThreadFactory.createDaemonThreadFactory
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfiguratonFileWatcher.reconfigurable, org.apache.logging.log4j.core.config.ConfiguratonFileWatcher.configurationListeners, org.apache.logging.log4j.core.config.ConfiguratonFileWatcher.threadFactory
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List getListeners() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfiguratonFileWatcher.configurationListeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void fileModified(java.io.File arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, org.apache.logging.log4j.core.config.ConfiguratonFileWatcher$ReconfigurationRunnable.<init>, org.apache.logging.log4j.core.util.Log4jThreadFactory.newThread
        // Доступ к полям: org.apache.logging.log4j.core.config.ConfiguratonFileWatcher.configurationListeners, org.apache.logging.log4j.core.config.ConfiguratonFileWatcher.threadFactory, org.apache.logging.log4j.core.config.ConfiguratonFileWatcher.reconfigurable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

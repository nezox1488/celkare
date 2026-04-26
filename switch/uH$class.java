package switch;

// Декомпилировано с демаппингом из: switch/uH$class.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

class uH$class implements java.lang.AutoCloseable {

    // ========== ПОЛЯ ==========
    private final java.nio.file.Path class;
    private final java.nio.file.WatchService volatile;

    // ========== МЕТОДЫ ==========

    public static switch.uH$class class(java.io.File arg0) {
        // Байткод инструкций: 16
        // Строковые константы: "Failed to initialize pack dire..."
        // Вызовы методов: switch.uH$class.<init>, org.apache.logging.log4j.Logger.warn
        // Доступ к полям: switch.uH.import
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.nio.file.WatchService.close
        // Доступ к полям: switch.uH$class.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void class(java.nio.file.Path arg0) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: java.nio.file.Path.register
        // Доступ к полям: switch.uH$class.volatile, java.nio.file.StandardWatchEventKinds.ENTRY_CREATE, java.nio.file.StandardWatchEventKinds.ENTRY_DELETE, java.nio.file.StandardWatchEventKinds.ENTRY_MODIFY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public uH$class(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 81
        // Вызовы методов: java.lang.Object.<init>, java.io.File.toPath, java.nio.file.Path.getFileSystem, java.nio.file.FileSystem.newWatchService, switch.uH$class.class и другие...
        // Доступ к полям: switch.uH$class.class, switch.uH$class.volatile, java.nio.file.LinkOption.NOFOLLOW_LINKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean class() throws java.io.IOException {
        // Байткод инструкций: 61
        // Вызовы методов: java.nio.file.WatchService.poll, java.nio.file.WatchKey.pollEvents, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: switch.uH$class.volatile, switch.uH$class.class, java.nio.file.StandardWatchEventKinds.ENTRY_CREATE, java.nio.file.LinkOption.NOFOLLOW_LINKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

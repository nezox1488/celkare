package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/WindowsLineEndingInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class WindowsLineEndingInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private boolean slashRSeen;
    private boolean slashNSeen;
    private boolean injectSlashN;
    private boolean eofSeen;
    private final java.io.InputStream target;
    private final boolean ensureLineFeedAtEndOfFile;

    // ========== МЕТОДЫ ==========

    public WindowsLineEndingInputStream(java.io.InputStream arg0, boolean arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: java.io.InputStream.<init>
        // Доступ к полям: org.apache.commons.io.input.WindowsLineEndingInputStream.slashRSeen, org.apache.commons.io.input.WindowsLineEndingInputStream.slashNSeen, org.apache.commons.io.input.WindowsLineEndingInputStream.injectSlashN, org.apache.commons.io.input.WindowsLineEndingInputStream.eofSeen, org.apache.commons.io.input.WindowsLineEndingInputStream.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int readWithUpdate() throws java.io.IOException {
        // Байткод инструкций: 42
        // Вызовы методов: java.io.InputStream.read
        // Доступ к полям: org.apache.commons.io.input.WindowsLineEndingInputStream.target, org.apache.commons.io.input.WindowsLineEndingInputStream.eofSeen, org.apache.commons.io.input.WindowsLineEndingInputStream.slashRSeen, org.apache.commons.io.input.WindowsLineEndingInputStream.slashNSeen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 42
        // Вызовы методов: org.apache.commons.io.input.WindowsLineEndingInputStream.eofGame, org.apache.commons.io.input.WindowsLineEndingInputStream.readWithUpdate
        // Доступ к полям: org.apache.commons.io.input.WindowsLineEndingInputStream.eofSeen, org.apache.commons.io.input.WindowsLineEndingInputStream.injectSlashN, org.apache.commons.io.input.WindowsLineEndingInputStream.slashRSeen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int eofGame() {
        // Байткод инструкций: 32
        // Доступ к полям: org.apache.commons.io.input.WindowsLineEndingInputStream.ensureLineFeedAtEndOfFile, org.apache.commons.io.input.WindowsLineEndingInputStream.slashNSeen, org.apache.commons.io.input.WindowsLineEndingInputStream.slashRSeen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.InputStream.close
        // Доступ к полям: org.apache.commons.io.input.WindowsLineEndingInputStream.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void mark(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Mark not supported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

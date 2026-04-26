package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/UnixLineEndingInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class UnixLineEndingInputStream extends java.io.InputStream {

    // ========== ПОЛЯ ==========
    private boolean slashNSeen;
    private boolean slashRSeen;
    private boolean eofSeen;
    private final java.io.InputStream target;
    private final boolean ensureLineFeedAtEndOfFile;

    // ========== МЕТОДЫ ==========

    public UnixLineEndingInputStream(java.io.InputStream arg0, boolean arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.InputStream.<init>
        // Доступ к полям: org.apache.commons.io.input.UnixLineEndingInputStream.slashNSeen, org.apache.commons.io.input.UnixLineEndingInputStream.slashRSeen, org.apache.commons.io.input.UnixLineEndingInputStream.eofSeen, org.apache.commons.io.input.UnixLineEndingInputStream.target, org.apache.commons.io.input.UnixLineEndingInputStream.ensureLineFeedAtEndOfFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int readWithUpdate() throws java.io.IOException {
        // Байткод инструкций: 42
        // Вызовы методов: java.io.InputStream.read
        // Доступ к полям: org.apache.commons.io.input.UnixLineEndingInputStream.target, org.apache.commons.io.input.UnixLineEndingInputStream.eofSeen, org.apache.commons.io.input.UnixLineEndingInputStream.slashNSeen, org.apache.commons.io.input.UnixLineEndingInputStream.slashRSeen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: org.apache.commons.io.input.UnixLineEndingInputStream.eofGame, org.apache.commons.io.input.UnixLineEndingInputStream.readWithUpdate, org.apache.commons.io.input.UnixLineEndingInputStream.read
        // Доступ к полям: org.apache.commons.io.input.UnixLineEndingInputStream.slashRSeen, org.apache.commons.io.input.UnixLineEndingInputStream.eofSeen, org.apache.commons.io.input.UnixLineEndingInputStream.slashNSeen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int eofGame(boolean arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: org.apache.commons.io.input.UnixLineEndingInputStream.ensureLineFeedAtEndOfFile, org.apache.commons.io.input.UnixLineEndingInputStream.slashNSeen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.InputStream.close
        // Доступ к полям: org.apache.commons.io.input.UnixLineEndingInputStream.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void mark(int arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Mark notsupported"
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

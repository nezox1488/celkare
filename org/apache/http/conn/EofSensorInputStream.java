package org.apache.http.conn;

// Декомпилировано с демаппингом из: org/apache/http/conn/EofSensorInputStream.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class EofSensorInputStream extends java.io.InputStream implements org.apache.http.conn.ConnectionReleaseTrigger {

    // ========== ПОЛЯ ==========
    protected java.io.InputStream wrappedStream;
    private boolean selfClosed;
    private final org.apache.http.conn.EofSensorWatcher eofWatcher;

    // ========== МЕТОДЫ ==========

    public EofSensorInputStream(java.io.InputStream arg0, org.apache.http.conn.EofSensorWatcher arg1) {
        // Байткод инструкций: 16
        // Строковые константы: "Wrapped stream"
        // Вызовы методов: java.io.InputStream.<init>, org.apache.http.util.Args.notNull
        // Доступ к полям: org.apache.http.conn.EofSensorInputStream.wrappedStream, org.apache.http.conn.EofSensorInputStream.selfClosed, org.apache.http.conn.EofSensorInputStream.eofWatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isSelfClosed() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.EofSensorInputStream.selfClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    java.io.InputStream getWrappedStream() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.conn.EofSensorInputStream.wrappedStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean isReadAllowed() throws java.io.IOException {
        // Байткод инструкций: 18
        // Строковые константы: "Attempted read on closed strea..."
        // Вызовы методов: java.io.IOException.<init>
        // Доступ к полям: org.apache.http.conn.EofSensorInputStream.selfClosed, org.apache.http.conn.EofSensorInputStream.wrappedStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int read() throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.http.conn.EofSensorInputStream.isReadAllowed, java.io.InputStream.read, org.apache.http.conn.EofSensorInputStream.checkEOF, org.apache.http.conn.EofSensorInputStream.checkAbort
        // Доступ к полям: org.apache.http.conn.EofSensorInputStream.wrappedStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.http.conn.EofSensorInputStream.isReadAllowed, java.io.InputStream.read, org.apache.http.conn.EofSensorInputStream.checkEOF, org.apache.http.conn.EofSensorInputStream.checkAbort
        // Доступ к полям: org.apache.http.conn.EofSensorInputStream.wrappedStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int read(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.http.conn.EofSensorInputStream.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int available() throws java.io.IOException {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.http.conn.EofSensorInputStream.isReadAllowed, java.io.InputStream.available, org.apache.http.conn.EofSensorInputStream.checkAbort
        // Доступ к полям: org.apache.http.conn.EofSensorInputStream.wrappedStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.conn.EofSensorInputStream.checkClose
        // Доступ к полям: org.apache.http.conn.EofSensorInputStream.selfClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void checkEOF(int arg0) throws java.io.IOException {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.http.conn.EofSensorWatcher.eofDetected, java.io.InputStream.close
        // Доступ к полям: org.apache.http.conn.EofSensorInputStream.wrappedStream, org.apache.http.conn.EofSensorInputStream.eofWatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void checkClose() throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.http.conn.EofSensorWatcher.streamClosed, java.io.InputStream.close
        // Доступ к полям: org.apache.http.conn.EofSensorInputStream.wrappedStream, org.apache.http.conn.EofSensorInputStream.eofWatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void checkAbort() throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.http.conn.EofSensorWatcher.streamAbort, java.io.InputStream.close
        // Доступ к полям: org.apache.http.conn.EofSensorInputStream.wrappedStream, org.apache.http.conn.EofSensorInputStream.eofWatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void releaseConnection() throws java.io.IOException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.conn.EofSensorInputStream.close
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void abortConnection() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.http.conn.EofSensorInputStream.checkAbort
        // Доступ к полям: org.apache.http.conn.EofSensorInputStream.selfClosed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

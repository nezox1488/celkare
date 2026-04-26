package org.apache.logging.log4j.core.net.server;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/server/ObjectInputStreamLogEventBridge.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ObjectInputStreamLogEventBridge extends org.apache.logging.log4j.core.net.server.AbstractLogEventBridge {

    // ========== МЕТОДЫ ==========

    public ObjectInputStreamLogEventBridge() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.net.server.AbstractLogEventBridge.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void logEvents(java.io.ObjectInputStream arg0, org.apache.logging.log4j.core.LogEventListener arg1) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: java.io.ObjectInputStream.readObject, org.apache.logging.log4j.core.LogEventListener.log, java.io.IOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.ObjectInputStream wrapStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: java.io.ObjectInputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.InputStream wrapStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.net.server.ObjectInputStreamLogEventBridge.wrapStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void logEvents(java.io.InputStream arg0, org.apache.logging.log4j.core.LogEventListener arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.net.server.ObjectInputStreamLogEventBridge.logEvents
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

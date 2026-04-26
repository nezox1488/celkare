package org.apache.logging.log4j.core.net.server;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/net/server/XmlInputStreamLogEventBridge.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class XmlInputStreamLogEventBridge extends org.apache.logging.log4j.core.net.server.InputStreamLogEventBridge {

    // ========== ПОЛЯ ==========
    private static final java.lang.String EVENT_END = "</Event>";
    private static final java.lang.String EVENT_START_NS_N = "<Event>";
    private static final java.lang.String EVENT_START_NS_Y = "<Event ";

    // ========== МЕТОДЫ ==========

    public XmlInputStreamLogEventBridge() {
        // Байткод инструкций: 5
        // Вызовы методов: java.nio.charset.Charset.defaultCharset, org.apache.logging.log4j.core.net.server.XmlInputStreamLogEventBridge.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public XmlInputStreamLogEventBridge(int arg0, java.nio.charset.Charset arg1) {
        // Байткод инструкций: 9
        // Строковые константы: "</Event>"
        // Вызовы методов: org.apache.logging.log4j.core.jackson.Log4jXmlObjectMapper.<init>, org.apache.logging.log4j.core.net.server.InputStreamLogEventBridge.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int[] getEventIndices(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 43
        // Строковые константы: "<Event ", "<Event ", "<Event>" и еще 2
        // Вызовы методов: java.lang.String.indexOf, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

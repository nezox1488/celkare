package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/DefaultFlowMessageFactory.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class DefaultFlowMessageFactory implements org.apache.logging.log4j.message.FlowMessageFactory, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final java.lang.String EXIT_DEFAULT_PREFIX = "Exit";
    private static final java.lang.String ENTRY_DEFAULT_PREFIX = "Enter";
    private static final long serialVersionUID = 8578655591131397576;
    private final java.lang.String entryText;
    private final java.lang.String exitText;

    // ========== МЕТОДЫ ==========

    public DefaultFlowMessageFactory() {
        // Байткод инструкций: 5
        // Строковые константы: "Enter", "Exit"
        // Вызовы методов: org.apache.logging.log4j.message.DefaultFlowMessageFactory.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultFlowMessageFactory(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.message.DefaultFlowMessageFactory.entryText, org.apache.logging.log4j.message.DefaultFlowMessageFactory.exitText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getEntryText() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.DefaultFlowMessageFactory.entryText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getExitText() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.DefaultFlowMessageFactory.exitText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.EntryMessage newEntryMessage(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.message.DefaultFlowMessageFactory.makeImmutable, org.apache.logging.log4j.message.DefaultFlowMessageFactory$SimpleEntryMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.message.DefaultFlowMessageFactory.entryText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.message.Message makeImmutable(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.message.Message.getFormattedMessage, org.apache.logging.log4j.message.SimpleMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.ExitMessage newExitMessage(org.apache.logging.log4j.message.EntryMessage arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.message.DefaultFlowMessageFactory$SimpleExitMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.message.DefaultFlowMessageFactory.exitText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.ExitMessage newExitMessage(java.lang.Object arg0, org.apache.logging.log4j.message.EntryMessage arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.message.DefaultFlowMessageFactory$SimpleExitMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.message.DefaultFlowMessageFactory.exitText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.ExitMessage newExitMessage(java.lang.Object arg0, org.apache.logging.log4j.message.Message arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.message.DefaultFlowMessageFactory$SimpleExitMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.message.DefaultFlowMessageFactory.exitText
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

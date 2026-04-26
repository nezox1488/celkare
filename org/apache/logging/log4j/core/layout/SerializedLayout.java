package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/SerializedLayout.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class SerializedLayout extends org.apache.logging.log4j.core.layout.AbstractLayout {

    // ========== ПОЛЯ ==========
    private static byte[] serializedHeader;

    // ========== МЕТОДЫ ==========

    private SerializedLayout() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte[] toByteArray(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 81
        // Строковые константы: "Serialization of LogEvent fail..."
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, org.apache.logging.log4j.core.layout.SerializedLayout$PrivateObjectOutputStream.<init>, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.reset, java.io.ObjectOutputStream.close и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.SerializedLayout.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.LogEvent toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.SerializedLayout createLayout() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.layout.SerializedLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getHeader() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.layout.SerializedLayout.serializedHeader
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getContentType() {
        // Байткод инструкций: 2
        // Строковые константы: "application/octet-stream"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.Serializable toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.layout.SerializedLayout.toSerializable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

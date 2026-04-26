package org.apache.http;

// Декомпилировано с демаппингом из: org/apache/http/ProtocolVersion.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ProtocolVersion implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 8950662842175091068;
    protected final java.lang.String protocol;
    protected final int major;
    protected final int minor;

    // ========== МЕТОДЫ ==========

    public ProtocolVersion(java.lang.String arg0, int arg1, int arg2) {
        // Байткод инструкций: 19
        // Строковые константы: "Protocol name", "Protocol minor version", "Protocol minor version"
        // Вызовы методов: java.lang.Object.<init>, org.apache.http.util.Args.notNull, org.apache.http.util.Args.notNegative
        // Доступ к полям: org.apache.http.ProtocolVersion.protocol, org.apache.http.ProtocolVersion.major, org.apache.http.ProtocolVersion.minor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.String getProtocol() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.ProtocolVersion.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int getMajor() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.ProtocolVersion.major
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final int getMinor() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.ProtocolVersion.minor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.http.ProtocolVersion forVersion(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.http.ProtocolVersion.<init>
        // Доступ к полям: org.apache.http.ProtocolVersion.major, org.apache.http.ProtocolVersion.minor, org.apache.http.ProtocolVersion.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final int hashCode() {
        // Байткод инструкций: 12
        // Числовые константы: 100000
        // Вызовы методов: java.lang.String.hashCode
        // Доступ к полям: org.apache.http.ProtocolVersion.protocol, org.apache.http.ProtocolVersion.major, org.apache.http.ProtocolVersion.minor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: org.apache.http.ProtocolVersion.protocol, org.apache.http.ProtocolVersion.major, org.apache.http.ProtocolVersion.minor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isComparable(org.apache.http.ProtocolVersion arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.String.equals
        // Доступ к полям: org.apache.http.ProtocolVersion.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int compareToVersion(org.apache.http.ProtocolVersion arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "Protocol version", "Versions for different protoco..."
        // Вызовы методов: org.apache.http.util.Args.notNull, java.lang.String.equals, org.apache.http.util.Args.check, org.apache.http.ProtocolVersion.getMajor, org.apache.http.ProtocolVersion.getMinor
        // Доступ к полям: org.apache.http.ProtocolVersion.protocol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final boolean greaterEquals(org.apache.http.ProtocolVersion arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.ProtocolVersion.isComparable, org.apache.http.ProtocolVersion.compareToVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final boolean lessEquals(org.apache.http.ProtocolVersion arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.http.ProtocolVersion.isComparable, org.apache.http.ProtocolVersion.compareToVersion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.ProtocolVersion.protocol, org.apache.http.ProtocolVersion.major, org.apache.http.ProtocolVersion.minor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

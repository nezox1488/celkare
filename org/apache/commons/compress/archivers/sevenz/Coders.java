package org.apache.commons.compress.archivers.sevenz;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/sevenz/Coders.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class Coders {

    // ========== ПОЛЯ ==========
    private static final java.util.Map CODER_MAP;

    // ========== МЕТОДЫ ==========

    Coders() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static org.apache.commons.compress.archivers.sevenz.CoderBase findByMethod(org.apache.commons.compress.archivers.sevenz.SevenZMethod arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Coders.CODER_MAP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.io.InputStream addDecoder(java.io.InputStream arg0, org.apache.commons.compress.archivers.sevenz.Coder arg1, byte[] arg2) throws java.io.IOException {
        // Байткод инструкций: 28
        // Строковые константы: "Unsupported compression method..."
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.SevenZMethod.byId, org.apache.commons.compress.archivers.sevenz.Coders.findByMethod, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.toString
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Coder.decompressionMethodId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.io.OutputStream addEncoder(java.io.OutputStream arg0, org.apache.commons.compress.archivers.sevenz.SevenZMethod arg1, java.lang.Object arg2) throws java.io.IOException {
        // Байткод инструкций: 23
        // Строковые константы: "Unsupported compression method..."
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.Coders.findByMethod, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.IOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

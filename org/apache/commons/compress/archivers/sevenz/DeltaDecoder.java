package org.apache.commons.compress.archivers.sevenz;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/sevenz/DeltaDecoder.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class DeltaDecoder extends org.apache.commons.compress.archivers.sevenz.CoderBase {

    // ========== МЕТОДЫ ==========

    DeltaDecoder() {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.CoderBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.io.InputStream decode(java.io.InputStream arg0, org.apache.commons.compress.archivers.sevenz.Coder arg1, byte[] arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.DeltaDecoder.getOptionsFromCoder, org.tukaani.xz.DeltaOptions.<init>, org.tukaani.xz.DeltaOptions.getInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.io.OutputStream encode(java.io.OutputStream arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.DeltaDecoder.numberOptionOrDefault, org.tukaani.xz.DeltaOptions.<init>, org.tukaani.xz.FinishableWrapperOutputStream.<init>, org.tukaani.xz.DeltaOptions.getOutputStream, org.tukaani.xz.UnsupportedOptionsException.getMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    byte[] getOptionsAsProperties(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.DeltaDecoder.numberOptionOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getOptionsFromCoder(org.apache.commons.compress.archivers.sevenz.Coder arg0, java.io.InputStream arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.DeltaDecoder.getOptionsFromCoder, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getOptionsFromCoder(org.apache.commons.compress.archivers.sevenz.Coder arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Coder.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

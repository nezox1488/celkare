package org.apache.commons.compress.archivers.sevenz;

// Декомпилировано с демаппингом из: org/apache/commons/compress/archivers/sevenz/LZMA2Decoder.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

class LZMA2Decoder extends org.apache.commons.compress.archivers.sevenz.CoderBase {

    // ========== МЕТОДЫ ==========

    LZMA2Decoder() {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.CoderBase.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    java.io.InputStream decode(java.io.InputStream arg0, org.apache.commons.compress.archivers.sevenz.Coder arg1, byte[] arg2) throws java.io.IOException {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.LZMA2Decoder.getDictionarySize, org.tukaani.xz.LZMA2InputStream.<init>, java.lang.IllegalArgumentException.getMessage, java.io.IOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.io.OutputStream encode(java.io.OutputStream arg0, java.lang.Object arg1) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.LZMA2Decoder.getOptions, org.tukaani.xz.FinishableWrapperOutputStream.<init>, org.tukaani.xz.LZMA2Options.getOutputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    byte[] getOptionsAsProperties(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.LZMA2Decoder.getDictSize, java.lang.Integer.numberOfLeadingZeros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.lang.Object getOptionsFromCoder(org.apache.commons.compress.archivers.sevenz.Coder arg0, java.io.InputStream arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.LZMA2Decoder.getDictionarySize, java.lang.Integer.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int getDictSize(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.tukaani.xz.LZMA2Options.getDictSize, org.apache.commons.compress.archivers.sevenz.LZMA2Decoder.numberOptionOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int getDictionarySize(org.apache.commons.compress.archivers.sevenz.Coder arg0) throws java.lang.IllegalArgumentException {
        // Байткод инструкций: 44
        // Строковые константы: "Unsupported LZMA2 property bit...", "Dictionary larger than 4GiB ma..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.commons.compress.archivers.sevenz.Coder.properties
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private org.tukaani.xz.LZMA2Options getOptions(java.lang.Object arg0) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: org.tukaani.xz.LZMA2Options.<init>, org.apache.commons.compress.archivers.sevenz.LZMA2Decoder.numberOptionOrDefault, org.tukaani.xz.LZMA2Options.setDictSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int numberOptionOrDefault(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Числовые константы: 8388608
        // Вызовы методов: org.apache.commons.compress.archivers.sevenz.LZMA2Decoder.numberOptionOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

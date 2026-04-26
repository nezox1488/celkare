package com.ibm.icu.util;

// Декомпилировано с демаппингом из: com/ibm/icu/util/BytesTrieBuilder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class BytesTrieBuilder extends com.ibm.icu.util.StringTrieBuilder {

    // ========== ПОЛЯ ==========
    private final byte[] intBytes;
    private byte[] bytes;
    private int bytesLength;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public BytesTrieBuilder() {
        // Байткод инструкций: 7
        // Вызовы методов: com.ibm.icu.util.StringTrieBuilder.<init>
        // Доступ к полям: com.ibm.icu.util.BytesTrieBuilder.intBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.BytesTrieBuilder add(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.BytesTrieBuilder$BytesAsCharSequence.<init>, com.ibm.icu.util.BytesTrieBuilder.addImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.util.BytesTrie build(com.ibm.icu.util.StringTrieBuilder$Option arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.util.BytesTrieBuilder.buildBytes, com.ibm.icu.util.BytesTrie.<init>
        // Доступ к полям: com.ibm.icu.util.BytesTrieBuilder.bytes, com.ibm.icu.util.BytesTrieBuilder.bytesLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.ByteBuffer buildByteBuffer(com.ibm.icu.util.StringTrieBuilder$Option arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.ibm.icu.util.BytesTrieBuilder.buildBytes, java.nio.ByteBuffer.wrap
        // Доступ к полям: com.ibm.icu.util.BytesTrieBuilder.bytes, com.ibm.icu.util.BytesTrieBuilder.bytesLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void buildBytes(com.ibm.icu.util.StringTrieBuilder$Option arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.ibm.icu.util.BytesTrieBuilder.buildImpl
        // Доступ к полям: com.ibm.icu.util.BytesTrieBuilder.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.util.BytesTrieBuilder clear() {
        // Байткод инструкций: 10
        // Вызовы методов: com.ibm.icu.util.BytesTrieBuilder.clearImpl
        // Доступ к полям: com.ibm.icu.util.BytesTrieBuilder.bytes, com.ibm.icu.util.BytesTrieBuilder.bytesLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean matchNodesCanHaveValues() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int getMaxBranchLinearSubNodeLength() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getMinLinearMatch() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int getMaxLinearMatchLength() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void ensureCapacity(int arg0) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.util.BytesTrieBuilder.bytes, com.ibm.icu.util.BytesTrieBuilder.bytesLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int write(int arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.util.BytesTrieBuilder.ensureCapacity
        // Доступ к полям: com.ibm.icu.util.BytesTrieBuilder.bytesLength, com.ibm.icu.util.BytesTrieBuilder.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int write(int arg0, int arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: com.ibm.icu.util.BytesTrieBuilder.ensureCapacity, java.lang.StringBuilder.charAt
        // Доступ к полям: com.ibm.icu.util.BytesTrieBuilder.bytesLength, com.ibm.icu.util.BytesTrieBuilder.bytes, com.ibm.icu.util.BytesTrieBuilder.strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int write(byte[] arg0, int arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.util.BytesTrieBuilder.ensureCapacity, java.lang.System.arraycopy
        // Доступ к полям: com.ibm.icu.util.BytesTrieBuilder.bytesLength, com.ibm.icu.util.BytesTrieBuilder.bytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int writeValueAndFinal(int arg0, boolean arg1) {
        // Байткод инструкций: 159
        // Числовые константы: 16777215, 1179647
        // Вызовы методов: com.ibm.icu.util.BytesTrieBuilder.write и другие...
        // Доступ к полям: com.ibm.icu.util.BytesTrieBuilder.intBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int writeValueAndType(boolean arg0, int arg1, int arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: com.ibm.icu.util.BytesTrieBuilder.write, com.ibm.icu.util.BytesTrieBuilder.writeValueAndFinal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int writeDeltaTo(int arg0) {
        // Байткод инструкций: 115
        // Числовые константы: 917503, 16777215
        // Вызовы методов: java.lang.AssertionError.<init>, com.ibm.icu.util.BytesTrieBuilder.write и другие...
        // Доступ к полям: com.ibm.icu.util.BytesTrieBuilder.bytesLength, com.ibm.icu.util.BytesTrieBuilder.$assertionsDisabled, com.ibm.icu.util.BytesTrieBuilder.intBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

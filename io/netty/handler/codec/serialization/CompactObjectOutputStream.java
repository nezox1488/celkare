package io.netty.handler.codec.serialization;

// Декомпилировано с демаппингом из: io/netty/handler/codec/serialization/CompactObjectOutputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class CompactObjectOutputStream extends java.io.ObjectOutputStream {

    // ========== ПОЛЯ ==========
    static final int TYPE_FAT_DESCRIPTOR = 0;
    static final int TYPE_THIN_DESCRIPTOR = 1;

    // ========== МЕТОДЫ ==========

    CompactObjectOutputStream(java.io.OutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.ObjectOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeStreamHeader() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.serialization.CompactObjectOutputStream.writeByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void writeClassDescriptor(java.io.ObjectStreamClass arg0) throws java.io.IOException {
        // Байткод инструкций: 35
        // Вызовы методов: java.io.ObjectStreamClass.forClass, java.lang.Class.isPrimitive, java.lang.Class.isArray, java.lang.Class.isInterface, java.io.ObjectStreamClass.getSerialVersionUID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

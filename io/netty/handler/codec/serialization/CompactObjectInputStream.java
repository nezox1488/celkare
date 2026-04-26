package io.netty.handler.codec.serialization;

// Декомпилировано с демаппингом из: io/netty/handler/codec/serialization/CompactObjectInputStream.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class CompactObjectInputStream extends java.io.ObjectInputStream {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.serialization.ClassResolver classResolver;

    // ========== МЕТОДЫ ==========

    CompactObjectInputStream(java.io.InputStream arg0, io.netty.handler.codec.serialization.ClassResolver arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.ObjectInputStream.<init>
        // Доступ к полям: io.netty.handler.codec.serialization.CompactObjectInputStream.classResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void readStreamHeader() throws java.io.IOException {
        // Байткод инструкций: 22
        // Строковые константы: "Unsupported version: "
        // Вызовы методов: io.netty.handler.codec.serialization.CompactObjectInputStream.readByte, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.io.StreamCorruptedException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.io.ObjectStreamClass readClassDescriptor() throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 41
        // Строковые константы: "Unexpected class descriptor ty..."
        // Вызовы методов: io.netty.handler.codec.serialization.CompactObjectInputStream.read, java.io.EOFException.<init>, java.io.ObjectInputStream.readClassDescriptor, io.netty.handler.codec.serialization.CompactObjectInputStream.readUTF, io.netty.handler.codec.serialization.ClassResolver.resolve
        // Доступ к полям: io.netty.handler.codec.serialization.CompactObjectInputStream.classResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Class resolveClass(java.io.ObjectStreamClass arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.ObjectStreamClass.getName, io.netty.handler.codec.serialization.ClassResolver.resolve, java.io.ObjectInputStream.resolveClass
        // Доступ к полям: io.netty.handler.codec.serialization.CompactObjectInputStream.classResolver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

package com.viaversion.viaversion.libs.kyori.adventure.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/nbt/BinaryTagIO.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class BinaryTagIO {

    // ========== МЕТОДЫ ==========

    private BinaryTagIO() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Reader unlimitedReader() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagReaderImpl.UNLIMITED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Reader reader() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagReaderImpl.DEFAULT_LIMIT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Reader reader(long arg0) {
        // Байткод инструкций: 15
        // Строковые константы: "The size limit must be greater..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagReaderImpl.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Writer writer() {
        // Байткод инструкций: 2
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagWriterImpl.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag readPath(java.nio.file.Path arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO.reader, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Reader.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag readInputStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO.reader, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Reader.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag readCompressedPath(java.nio.file.Path arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO.reader, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Reader.read
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression.GZIP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag readCompressedInputStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO.reader, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Reader.read
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression.GZIP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag readDataInput(java.io.DataInput arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO.reader, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Reader.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void writePath(com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg0, java.nio.file.Path arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO.writer, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Writer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeOutputStream(com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO.writer, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Writer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeCompressedPath(com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg0, java.nio.file.Path arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO.writer, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Writer.write
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression.GZIP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeCompressedOutputStream(com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO.writer, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Writer.write
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression.GZIP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeDataOutput(com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO.writer, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Writer.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

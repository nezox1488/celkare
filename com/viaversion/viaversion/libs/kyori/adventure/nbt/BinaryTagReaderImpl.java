package com.viaversion.viaversion.libs.kyori.adventure.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/nbt/BinaryTagReaderImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BinaryTagReaderImpl implements com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Reader {

    // ========== ПОЛЯ ==========
    private final long maxBytes;
    static final com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Reader UNLIMITED;
    static final com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Reader DEFAULT_LIMIT;

    // ========== МЕТОДЫ ==========

    BinaryTagReaderImpl(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagReaderImpl.maxBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag read(java.nio.file.Path arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression arg1) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: java.nio.file.Files.newInputStream, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagReaderImpl.read, java.io.InputStream.close, java.lang.Throwable.addSuppressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag read(java.io.InputStream arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression arg1) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.IOStreamUtil.closeShield, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression.decompress, java.io.BufferedInputStream.<init>, java.io.DataInputStream.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagReaderImpl.read
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag read(java.io.DataInput arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.TrackingDataInput.<init>, java.io.DataInput.readByte, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.of, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagReaderImpl.requireCompound, java.io.DataInput.readUnsignedShort
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagReaderImpl.maxBytes, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.COMPOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry readNamed(java.nio.file.Path arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression arg1) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: java.nio.file.Files.newInputStream, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagReaderImpl.readNamed, java.io.InputStream.close, java.lang.Throwable.addSuppressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry readNamed(java.io.InputStream arg0, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression arg1) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.IOStreamUtil.closeShield, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression.decompress, java.io.BufferedInputStream.<init>, java.io.DataInputStream.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagReaderImpl.readNamed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map$Entry readNamed(java.io.DataInput arg0) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.DataInput.readByte, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.of, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagReaderImpl.requireCompound, java.io.DataInput.readUTF, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.read
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.COMPOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void requireCompound(com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType arg0) throws java.io.IOException {
        // Байткод инструкций: 21
        // Строковые константы: "Expected root tag to be a %s, ..."
        // Вызовы методов: java.lang.String.format, java.io.IOException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.COMPOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

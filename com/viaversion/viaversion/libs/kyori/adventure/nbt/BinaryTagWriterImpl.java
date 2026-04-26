package com.viaversion.viaversion.libs.kyori.adventure.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/nbt/BinaryTagWriterImpl.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

final class BinaryTagWriterImpl implements com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Writer {

    // ========== ПОЛЯ ==========
    static final com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Writer INSTANCE;

    // ========== МЕТОДЫ ==========

    BinaryTagWriterImpl() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg0, java.nio.file.Path arg1, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression arg2) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: java.nio.file.Files.newOutputStream, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagWriterImpl.write, java.io.OutputStream.close, java.lang.Throwable.addSuppressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg0, java.io.OutputStream arg1, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression arg2) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.IOStreamUtil.closeShield, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression.compress, java.io.BufferedOutputStream.<init>, java.io.DataOutputStream.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagWriterImpl.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void write(com.viaversion.viaversion.libs.kyori.adventure.nbt.CompoundBinaryTag arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 12
        // Строковые константы: ""
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.id, java.io.DataOutput.writeByte, java.io.DataOutput.writeUTF, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.write
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.COMPOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeNamed(java.util.Map$Entry arg0, java.nio.file.Path arg1, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression arg2) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: java.nio.file.Files.newOutputStream, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagWriterImpl.writeNamed, java.io.OutputStream.close, java.lang.Throwable.addSuppressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeNamed(java.util.Map$Entry arg0, java.io.OutputStream arg1, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression arg2) throws java.io.IOException {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.IOStreamUtil.closeShield, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression.compress, java.io.BufferedOutputStream.<init>, java.io.DataOutputStream.<init>, com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagWriterImpl.writeNamed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void writeNamed(java.util.Map$Entry arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagType.id, java.io.DataOutput.writeByte, java.util.Map$Entry.getKey, java.io.DataOutput.writeUTF, java.util.Map$Entry.getValue
        // Доступ к полям: com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagTypes.COMPOUND
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

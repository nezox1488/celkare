package com.viaversion.viaversion.api.minecraft.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/minecraft/nbt/BinaryTagIO.class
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

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag readPath(java.nio.file.Path arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.file.Files.newInputStream, com.viaversion.viaversion.api.minecraft.nbt.BinaryTagIO.readInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag readInputStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 63
        // Вызовы методов: java.io.DataInputStream.<init>, com.viaversion.viaversion.api.minecraft.nbt.BinaryTagIO.readDataInput, java.io.DataInputStream.close, java.lang.Throwable.addSuppressed и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag readCompressedPath(java.nio.file.Path arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.nio.file.Files.newInputStream, com.viaversion.viaversion.api.minecraft.nbt.BinaryTagIO.readCompressedInputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag readCompressedInputStream(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 69
        // Вызовы методов: java.util.zip.GZIPInputStream.<init>, java.io.BufferedInputStream.<init>, java.io.DataInputStream.<init>, com.viaversion.viaversion.api.minecraft.nbt.BinaryTagIO.readDataInput, java.io.DataInputStream.close и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag readDataInput(java.io.DataInput arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Строковые константы: "Expected root tag to be a Comp..."
        // Вызовы методов: java.io.DataInput.readByte, java.lang.Byte.valueOf, java.lang.String.format, java.io.IOException.<init>, java.io.DataInput.readUnsignedShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void writePath(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.nio.file.Path arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.file.Files.newOutputStream, com.viaversion.viaversion.api.minecraft.nbt.BinaryTagIO.writeOutputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeOutputStream(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 63
        // Вызовы методов: java.io.DataOutputStream.<init>, com.viaversion.viaversion.api.minecraft.nbt.BinaryTagIO.writeDataOutput, java.io.DataOutputStream.close, java.lang.Throwable.addSuppressed и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeCompressedPath(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.nio.file.Path arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.nio.file.Files.newOutputStream, com.viaversion.viaversion.api.minecraft.nbt.BinaryTagIO.writeCompressedOutputStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeCompressedOutputStream(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.io.OutputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 66
        // Вызовы методов: java.util.zip.GZIPOutputStream.<init>, java.io.DataOutputStream.<init>, com.viaversion.viaversion.api.minecraft.nbt.BinaryTagIO.writeDataOutput, java.io.DataOutputStream.close, java.lang.Throwable.addSuppressed и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeDataOutput(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.io.DataOutput arg1) throws java.io.IOException {
        // Байткод инструкций: 10
        // Строковые константы: ""
        // Вызовы методов: java.io.DataOutput.writeByte, java.io.DataOutput.writeUTF, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag readString(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Строковые константы: "Document had trailing content ..."
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.<init>, com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.<init>, com.viaversion.viaversion.api.minecraft.nbt.TagStringReader.compound, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.skipWhitespace, com.viaversion.viaversion.api.minecraft.nbt.CharBuffer.hasMore
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String writeString(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0) throws java.io.IOException {
        // Байткод инструкций: 70
        // Вызовы методов: java.lang.StringBuilder.<init>, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.<init>, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.writeTag, com.viaversion.viaversion.api.minecraft.nbt.TagStringWriter.close, java.lang.Throwable.addSuppressed и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

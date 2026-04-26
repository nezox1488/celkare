package com.viaversion.viaversion.libs.opennbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/opennbt/NBTIO.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NBTIO {

    // ========== МЕТОДЫ ==========

    public NBTIO() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag readFile(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: java.io.File.<init>, com.viaversion.viaversion.libs.opennbt.NBTIO.readFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag readFile(java.io.File arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.NBTIO.readFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag readFile(java.lang.String arg0, boolean arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.File.<init>, com.viaversion.viaversion.libs.opennbt.NBTIO.readFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag readFile(java.io.File arg0, boolean arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 28
        // Строковые константы: "Root tag is not a CompoundTag!"
        // Вызовы методов: java.io.FileInputStream.<init>, java.util.zip.GZIPInputStream.<init>, com.viaversion.viaversion.libs.opennbt.NBTIO.readTag, java.io.IOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void writeFile(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.lang.String arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.File.<init>, com.viaversion.viaversion.libs.opennbt.NBTIO.writeFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeFile(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.io.File arg1) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.NBTIO.writeFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeFile(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.lang.String arg1, boolean arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: java.io.File.<init>, com.viaversion.viaversion.libs.opennbt.NBTIO.writeFile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeFile(com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg0, java.io.File arg1, boolean arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: java.io.File.exists, java.io.File.getParentFile, java.io.File.mkdirs, java.io.File.createNewFile, java.io.FileOutputStream.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag readTag(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.noop, com.viaversion.viaversion.libs.opennbt.NBTIO.readTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag readTag(java.io.InputStream arg0, com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: java.io.DataInputStream.<init>, com.viaversion.viaversion.libs.opennbt.NBTIO.readTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag readTag(java.io.InputStream arg0, boolean arg1) throws java.io.IOException {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.NBTIO$LittleEndianDataInputStream.<init>, java.io.DataInputStream.<init>, com.viaversion.viaversion.libs.opennbt.NBTIO.readTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag readTag(java.io.DataInput arg0) throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter.noop, com.viaversion.viaversion.libs.opennbt.NBTIO.readTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag readTag(java.io.DataInput arg0, com.viaversion.viaversion.libs.opennbt.tag.limiter.TagLimiter arg1) throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "Expected root tag to be a Comp..."
        // Вызовы методов: java.io.DataInput.readByte, java.lang.Integer.valueOf, java.lang.String.format, java.io.IOException.<init>, java.io.DataInput.readUnsignedShort
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void writeTag(java.io.OutputStream arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1) throws java.io.IOException {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.NBTIO.writeTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeTag(java.io.OutputStream arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1, boolean arg2) throws java.io.IOException {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.libs.opennbt.NBTIO$LittleEndianDataOutputStream.<init>, java.io.DataOutputStream.<init>, com.viaversion.viaversion.libs.opennbt.NBTIO.writeTag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeTag(java.io.DataOutput arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1) throws java.io.IOException {
        // Байткод инструкций: 10
        // Строковые константы: ""
        // Вызовы методов: java.io.DataOutput.writeByte, java.io.DataOutput.writeUTF, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.write
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

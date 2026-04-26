package com.viaversion.viaversion.libs.kyori.adventure.nbt;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/kyori/adventure/nbt/BinaryTagIO$Compression.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class BinaryTagIO$Compression {

    // ========== ПОЛЯ ==========
    public static final com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression NONE;
    public static final com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression GZIP;
    public static final com.viaversion.viaversion.libs.kyori.adventure.nbt.BinaryTagIO$Compression ZLIB;

    // ========== МЕТОДЫ ==========

    public BinaryTagIO$Compression() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    abstract java.io.InputStream decompress(java.io.InputStream arg0) throws java.io.IOException;

    abstract java.io.OutputStream compress(java.io.OutputStream arg0) throws java.io.IOException;

}

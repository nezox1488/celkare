package com.mojang.serialization;

// Декомпилировано с демаппингом из: com/mojang/serialization/KeyCompressor.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class KeyCompressor {

    // ========== ПОЛЯ ==========
    private final it.unimi.dsi.fastutil.ints.Int2ObjectMap decompress;
    private final it.unimi.dsi.fastutil.objects.Object2IntMap compress;
    private final it.unimi.dsi.fastutil.objects.Object2IntMap compressString;
    private final int size;
    private final com.mojang.serialization.DynamicOps ops;

    // ========== МЕТОДЫ ==========

    public KeyCompressor(com.mojang.serialization.DynamicOps arg0, java.util.stream.Stream arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap.<init>, it.unimi.dsi.fastutil.objects.Object2IntArrayMap.<init>, it.unimi.dsi.fastutil.objects.Object2IntMap.defaultReturnValue, java.util.stream.Stream.forEach
        // Доступ к полям: com.mojang.serialization.KeyCompressor.decompress, com.mojang.serialization.KeyCompressor.compress, com.mojang.serialization.KeyCompressor.compressString, com.mojang.serialization.KeyCompressor.ops, com.mojang.serialization.KeyCompressor.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object decompress(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2ObjectMap.get
        // Доступ к полям: com.mojang.serialization.KeyCompressor.decompress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compress(java.lang.String arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntMap.getInt, com.mojang.serialization.DynamicOps.createString, com.mojang.serialization.KeyCompressor.compress
        // Доступ к полям: com.mojang.serialization.KeyCompressor.compressString, com.mojang.serialization.KeyCompressor.ops
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int compress(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntMap.get, java.lang.Integer.intValue
        // Доступ к полям: com.mojang.serialization.KeyCompressor.compress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.mojang.serialization.KeyCompressor.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void lambda$new$1(com.mojang.serialization.DynamicOps arg0, java.lang.Object arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntMap.containsKey, it.unimi.dsi.fastutil.objects.Object2IntMap.size, it.unimi.dsi.fastutil.objects.Object2IntMap.put, com.mojang.serialization.DynamicOps.getStringValue, com.mojang.serialization.DataResult.result
        // Доступ к полям: com.mojang.serialization.KeyCompressor.compress, com.mojang.serialization.KeyCompressor.decompress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$null$0(int arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: it.unimi.dsi.fastutil.objects.Object2IntMap.put
        // Доступ к полям: com.mojang.serialization.KeyCompressor.compressString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

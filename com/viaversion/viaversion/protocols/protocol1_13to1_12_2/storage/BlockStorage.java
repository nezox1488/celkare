package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/storage/BlockStorage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BlockStorage implements com.viaversion.viaversion.api.connection.StorableObject {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.libs.fastutil.ints.IntSet WHITELIST;
    private final java.util.Map blocks;

    // ========== МЕТОДЫ ==========

    public BlockStorage() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.flare.SyncMap.hashmap
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockStorage.blocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void store(com.viaversion.viaversion.api.minecraft.Position arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockStorage.store
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void store(com.viaversion.viaversion.api.minecraft.Position arg0, int arg1, int arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSet.contains, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockStorage$ReplacementData.<init>, java.util.Map.put
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockStorage.WHITELIST, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockStorage.blocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isWelcome(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSet.contains
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockStorage.WHITELIST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(com.viaversion.viaversion.api.minecraft.Position arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.containsKey
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockStorage.blocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockStorage$ReplacementData get(com.viaversion.viaversion.api.minecraft.Position arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockStorage.blocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockStorage$ReplacementData remove(com.viaversion.viaversion.api.minecraft.Position arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.remove
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockStorage.blocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

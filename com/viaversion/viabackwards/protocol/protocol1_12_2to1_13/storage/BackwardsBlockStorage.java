package com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.storage;

// Декомпилировано с демаппингом из: com/viaversion/viabackwards/protocol/protocol1_12_2to1_13/storage/BackwardsBlockStorage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BackwardsBlockStorage implements com.viaversion.viaversion.api.connection.StorableObject {

    // ========== ПОЛЯ ==========
    private static final com.viaversion.viaversion.libs.fastutil.ints.IntSet WHITELIST;
    private final java.util.Map blocks;

    // ========== МЕТОДЫ ==========

    public BackwardsBlockStorage() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.storage.BackwardsBlockStorage.blocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void checkAndStore(com.viaversion.viaversion.api.minecraft.Position arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSet.contains, java.util.Map.remove, java.lang.Integer.valueOf, java.util.Map.put
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.storage.BackwardsBlockStorage.WHITELIST, com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.storage.BackwardsBlockStorage.blocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isWelcome(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSet.contains
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.storage.BackwardsBlockStorage.WHITELIST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Integer get(com.viaversion.viaversion.api.minecraft.Position arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.storage.BackwardsBlockStorage.blocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int remove(com.viaversion.viaversion.api.minecraft.Position arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.remove, java.lang.Integer.intValue
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.storage.BackwardsBlockStorage.blocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.storage.BackwardsBlockStorage.blocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getBlocks() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viabackwards.protocol.protocol1_12_2to1_13.storage.BackwardsBlockStorage.blocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

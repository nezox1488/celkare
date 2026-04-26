package com.viaversion.viaversion.protocols.protocol1_11to1_10.storage;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_11to1_10/storage/EntityTracker1_11.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityTracker1_11 extends com.viaversion.viaversion.data.entity.EntityTrackerBase {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.fastutil.ints.IntSet holograms;

    // ========== МЕТОДЫ ==========

    public EntityTracker1_11(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap.hashset
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_11Types$EntityType.PLAYER, com.viaversion.viaversion.protocols.protocol1_11to1_10.storage.EntityTracker1_11.holograms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeEntity(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.data.entity.EntityTrackerBase.removeEntity, com.viaversion.viaversion.protocols.protocol1_11to1_10.storage.EntityTracker1_11.removeHologram
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean addHologram(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSet.add
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_11to1_10.storage.EntityTracker1_11.holograms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isHologram(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSet.contains
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_11to1_10.storage.EntityTracker1_11.holograms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void removeHologram(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.IntSet.remove
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_11to1_10.storage.EntityTracker1_11.holograms
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

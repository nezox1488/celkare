package com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_14to1_13_2/storage/EntityTracker1_14.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class EntityTracker1_14 extends com.viaversion.viaversion.data.entity.EntityTrackerBase {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap insentientData;
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap sleepingAndRiptideData;
    private final com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap playerEntityFlags;
    private int latestTradeWindowId;
    private boolean forceSendCenterChunk;
    private int chunkCenterX;
    private int chunkCenterZ;

    // ========== МЕТОДЫ ==========

    public EntityTracker1_14(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.data.entity.EntityTrackerBase.<init>, com.viaversion.viaversion.libs.flare.fastutil.Int2ObjectSyncMap.hashmap
        // Доступ к полям: com.viaversion.viaversion.api.minecraft.entities.Entity1_14Types.PLAYER, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.insentientData, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.sleepingAndRiptideData, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.playerEntityFlags, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.forceSendCenterChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeEntity(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.data.entity.EntityTrackerBase.removeEntity, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.remove
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.insentientData, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.sleepingAndRiptideData, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.playerEntityFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte getInsentientData(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, java.lang.Byte.byteValue
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.insentientData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setInsentientData(int arg0, byte arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Byte.valueOf, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.insentientData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static byte zeroIfNull(java.lang.Byte arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Byte.byteValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isSleeping(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.zeroIfNull
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.sleepingAndRiptideData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setSleeping(int arg0, boolean arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.zeroIfNull, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.remove, java.lang.Byte.valueOf, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.sleepingAndRiptideData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isRiptide(int arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.zeroIfNull
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.sleepingAndRiptideData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setRiptide(int arg0, boolean arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.zeroIfNull, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.remove, java.lang.Byte.valueOf, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.sleepingAndRiptideData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public byte getEntityFlags(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.get, com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.zeroIfNull
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.playerEntityFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setEntityFlags(int arg0, byte arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Byte.valueOf, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.put
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.playerEntityFlags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getLatestTradeWindowId() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.latestTradeWindowId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setLatestTradeWindowId(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.latestTradeWindowId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isForceSendCenterChunk() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.forceSendCenterChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setForceSendCenterChunk(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.forceSendCenterChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getChunkCenterX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.chunkCenterX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setChunkCenterX(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.chunkCenterX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getChunkCenterZ() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.chunkCenterZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setChunkCenterZ(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_14to1_13_2.storage.EntityTracker1_14.chunkCenterZ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

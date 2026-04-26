package com.viaversion.viaversion.protocols.protocol1_9to1_8.storage;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_9to1_8/storage/CommandBlockStorage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class CommandBlockStorage implements com.viaversion.viaversion.api.connection.StorableObject {

    // ========== ПОЛЯ ==========
    private final java.util.Map storedCommandBlocks;
    private boolean permissions;

    // ========== МЕТОДЫ ==========

    public CommandBlockStorage() {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage.storedCommandBlocks, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage.permissions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unloadChunk(int arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Integer.valueOf, com.viaversion.viaversion.util.Pair.<init>, java.util.Map.remove
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage.storedCommandBlocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addOrUpdateBlock(com.viaversion.viaversion.api.minecraft.Position arg0, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag arg1) {
        // Байткод инструкций: 43
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage.getChunkCoords, java.util.Map.containsKey, java.util.concurrent.ConcurrentHashMap.<init>, java.util.Map.put, java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage.storedCommandBlocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.viaversion.viaversion.util.Pair getChunkCoords(com.viaversion.viaversion.api.minecraft.Position arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: com.viaversion.viaversion.api.minecraft.Position.x, java.lang.Math.floorDiv, com.viaversion.viaversion.api.minecraft.Position.z, java.lang.Integer.valueOf, com.viaversion.viaversion.util.Pair.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional getCommandBlock(com.viaversion.viaversion.api.minecraft.Position arg0) {
        // Байткод инструкций: 55
        // Строковые константы: "powered", "auto", "conditionMet"
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage.getChunkCoords, java.util.Map.get, java.util.Optional.empty, com.viaversion.viaversion.libs.opennbt.tag.builtin.CompoundTag.clone, com.viaversion.viaversion.libs.opennbt.tag.builtin.ByteTag.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage.storedCommandBlocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void unloadChunks() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage.storedCommandBlocks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isPermissions() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage.permissions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setPermissions(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.CommandBlockStorage.permissions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

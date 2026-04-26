package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.providers;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/blockconnections/providers/PacketBlockConnectionProvider.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class PacketBlockConnectionProvider extends com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.providers.BlockConnectionProvider {

    // ========== МЕТОДЫ ==========

    public PacketBlockConnectionProvider() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.blockconnections.providers.BlockConnectionProvider.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void storeBlock(com.viaversion.viaversion.api.connection.UserConnection arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.get, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.store
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeBlock(com.viaversion.viaversion.api.connection.UserConnection arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.get, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getBlockData(com.viaversion.viaversion.api.connection.UserConnection arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.get, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clearStorage(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.get, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unloadChunk(com.viaversion.viaversion.api.connection.UserConnection arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.get, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.unloadChunk
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void unloadChunkSection(com.viaversion.viaversion.api.connection.UserConnection arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.get, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.BlockConnectionStorage.unloadSection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean storesBlocks() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

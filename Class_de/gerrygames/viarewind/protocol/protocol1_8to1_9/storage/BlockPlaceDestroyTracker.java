package de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_8to1_9/storage/BlockPlaceDestroyTracker.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BlockPlaceDestroyTracker extends com.viaversion.viaversion.api.connection.StoredObject {

    // ========== ПОЛЯ ==========
    private long blockPlaced;
    private long lastMining;
    private boolean mining;

    // ========== МЕТОДЫ ==========

    public BlockPlaceDestroyTracker(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.api.connection.StoredObject.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getBlockPlaced() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BlockPlaceDestroyTracker.blockPlaced
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void place() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.System.currentTimeMillis
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BlockPlaceDestroyTracker.blockPlaced
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isMining() {
        // Байткод инструкций: 24
        // Числовые константы: 75, 75
        // Вызовы методов: java.lang.System.currentTimeMillis
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BlockPlaceDestroyTracker.lastMining, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BlockPlaceDestroyTracker.mining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setMining(boolean arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BlockPlaceDestroyTracker.getUser, com.viaversion.viaversion.api.connection.UserConnection.get, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.getPlayerGamemode, java.lang.System.currentTimeMillis
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BlockPlaceDestroyTracker.mining, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BlockPlaceDestroyTracker.lastMining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getLastMining() {
        // Байткод инструкций: 3
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BlockPlaceDestroyTracker.lastMining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void updateMining() {
        // Байткод инструкций: 8
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BlockPlaceDestroyTracker.isMining, java.lang.System.currentTimeMillis
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BlockPlaceDestroyTracker.lastMining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLastMining(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.BlockPlaceDestroyTracker.lastMining
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

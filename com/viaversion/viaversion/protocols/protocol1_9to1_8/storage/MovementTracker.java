package com.viaversion.viaversion.protocols.protocol1_9to1_8.storage;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_9to1_8/storage/MovementTracker.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class MovementTracker implements com.viaversion.viaversion.api.connection.StorableObject {

    // ========== ПОЛЯ ==========
    private static final long IDLE_PACKET_DELAY = 50;
    private static final long IDLE_PACKET_LIMIT = 20;
    private long nextIdlePacket;
    private boolean ground;

    // ========== МЕТОДЫ ==========

    public MovementTracker() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.MovementTracker.nextIdlePacket, com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.MovementTracker.ground
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void incrementIdlePacket() {
        // Байткод инструкций: 11
        // Числовые константы: 50, 1000
        // Вызовы методов: java.lang.System.currentTimeMillis, java.lang.Math.max
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.MovementTracker.nextIdlePacket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getNextIdlePacket() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.MovementTracker.nextIdlePacket
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public boolean isGround() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.MovementTracker.ground
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setGround(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_9to1_8.storage.MovementTracker.ground
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

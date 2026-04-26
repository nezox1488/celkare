package de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_8to1_9/storage/Levitation.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Levitation extends com.viaversion.viaversion.api.connection.StoredObject implements de.gerrygames.viarewind.utils.Tickable {

    // ========== ПОЛЯ ==========
    private int amplifier;
    private volatile boolean active;

    // ========== МЕТОДЫ ==========

    public Levitation(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.viaversion.viaversion.api.connection.StoredObject.<init>
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Levitation.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void tick() {
        // Байткод инструкций: 49
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Levitation.getUser, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, com.viaversion.viaversion.api.connection.UserConnection.get, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.EntityTracker.getPlayerId, java.lang.Integer.valueOf
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Levitation.active, de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Levitation.amplifier, com.viaversion.viaversion.api.type.Type.VAR_INT, com.viaversion.viaversion.api.type.Type.SHORT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setActive(boolean arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Levitation.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setAmplifier(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_8to1_9.storage.Levitation.amplifier
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

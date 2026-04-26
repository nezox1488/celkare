package com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.storage;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_19_3to1_19_1/storage/ReceivedMessagesStorage.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class ReceivedMessagesStorage implements com.viaversion.viaversion.api.connection.StorableObject {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.minecraft.PlayerMessageSignature[] signatures;
    private com.viaversion.viaversion.api.minecraft.PlayerMessageSignature lastSignature;
    private int size;
    private int unacknowledged;

    // ========== МЕТОДЫ ==========

    public ReceivedMessagesStorage() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.storage.ReceivedMessagesStorage.signatures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(com.viaversion.viaversion.api.minecraft.PlayerMessageSignature arg0) {
        // Байткод инструкций: 64
        // Вызовы методов: java.lang.Object.equals, com.viaversion.viaversion.api.minecraft.PlayerMessageSignature.uuid, java.util.UUID.equals и другие...
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.storage.ReceivedMessagesStorage.lastSignature, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.storage.ReceivedMessagesStorage.size, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.storage.ReceivedMessagesStorage.signatures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.minecraft.PlayerMessageSignature[] lastSignatures() {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Arrays.copyOf
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.storage.ReceivedMessagesStorage.signatures, com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.storage.ReceivedMessagesStorage.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int tickUnacknowledged() {
        // Байткод инструкций: 8
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.storage.ReceivedMessagesStorage.unacknowledged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void resetUnacknowledgedCount() {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_19_3to1_19_1.storage.ReceivedMessagesStorage.unacknowledged
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

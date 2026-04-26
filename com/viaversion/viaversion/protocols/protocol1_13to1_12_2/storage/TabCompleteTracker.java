package com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/protocols/protocol1_13to1_12_2/storage/TabCompleteTracker.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class TabCompleteTracker implements com.viaversion.viaversion.api.connection.StorableObject {

    // ========== ПОЛЯ ==========
    private int transactionId;
    private java.lang.String input;
    private java.lang.String lastTabComplete;
    private long timeToSend;

    // ========== МЕТОДЫ ==========

    public TabCompleteTracker() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void sendPacketToServer(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 45
        // Вызовы методов: java.lang.System.currentTimeMillis, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.create, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.write, java.lang.Boolean.valueOf, com.viaversion.viaversion.api.protocol.packet.PacketWrapper.scheduleSendToServer
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.TabCompleteTracker.lastTabComplete, com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.TabCompleteTracker.timeToSend, com.viaversion.viaversion.protocols.protocol1_12_1to1_12.ServerboundPackets1_12_1.TAB_COMPLETE, com.viaversion.viaversion.api.type.Type.STRING, com.viaversion.viaversion.api.type.Type.BOOLEAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getTransactionId() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.TabCompleteTracker.transactionId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setTransactionId(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.TabCompleteTracker.transactionId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getInput() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.TabCompleteTracker.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setInput(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.TabCompleteTracker.input
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getLastTabComplete() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.TabCompleteTracker.lastTabComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setLastTabComplete(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.TabCompleteTracker.lastTabComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getTimeToSend() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.TabCompleteTracker.timeToSend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setTimeToSend(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.protocols.protocol1_13to1_12_2.storage.TabCompleteTracker.timeToSend
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

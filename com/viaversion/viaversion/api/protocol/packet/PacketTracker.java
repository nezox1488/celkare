package com.viaversion.viaversion.api.protocol.packet;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/protocol/packet/PacketTracker.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class PacketTracker {

    // ========== ПОЛЯ ==========
    private final com.viaversion.viaversion.api.connection.UserConnection connection;
    private long sentPackets;
    private long receivedPackets;
    private long startTime;
    private long intervalPackets;
    private long packetsPerSecond;
    private int secondsObserved;
    private int warnings;

    // ========== МЕТОДЫ ==========

    public PacketTracker(com.viaversion.viaversion.api.connection.UserConnection arg0) {
        // Байткод инструкций: 9
        // Числовые константы: -1
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.packetsPerSecond, com.viaversion.viaversion.api.protocol.packet.PacketTracker.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void incrementSent() {
        // Байткод инструкций: 7
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.sentPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean incrementReceived() {
        // Байткод инструкций: 36
        // Числовые константы: 1000
        // Вызовы методов: java.lang.System.currentTimeMillis
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.startTime, com.viaversion.viaversion.api.protocol.packet.PacketTracker.intervalPackets, com.viaversion.viaversion.api.protocol.packet.PacketTracker.packetsPerSecond, com.viaversion.viaversion.api.protocol.packet.PacketTracker.receivedPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean exceedsMaxPPS() {
        // Байткод инструкций: 91
        // Строковые константы: "%pps", "%pps"
        // Вызовы методов: com.viaversion.viaversion.api.connection.UserConnection.isClientSide, com.viaversion.viaversion.api.Via.getConfig, com.viaversion.viaversion.api.configuration.ViaVersionConfig.getMaxPPS, com.viaversion.viaversion.api.configuration.ViaVersionConfig.getMaxPPSKickMessage, java.lang.Long.toString и другие...
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.connection, com.viaversion.viaversion.api.protocol.packet.PacketTracker.packetsPerSecond, com.viaversion.viaversion.api.protocol.packet.PacketTracker.secondsObserved, com.viaversion.viaversion.api.protocol.packet.PacketTracker.warnings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getSentPackets() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.sentPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setSentPackets(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.sentPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getReceivedPackets() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.receivedPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setReceivedPackets(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.receivedPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getStartTime() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.startTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setStartTime(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.startTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getIntervalPackets() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.intervalPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setIntervalPackets(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.intervalPackets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public long getPacketsPerSecond() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.packetsPerSecond
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void setPacketsPerSecond(long arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.packetsPerSecond
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getSecondsObserved() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.secondsObserved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setSecondsObserved(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.secondsObserved
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getWarnings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.warnings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setWarnings(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.api.protocol.packet.PacketTracker.warnings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

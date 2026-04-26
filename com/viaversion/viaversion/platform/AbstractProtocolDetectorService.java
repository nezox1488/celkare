package com.viaversion.viaversion.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/platform/AbstractProtocolDetectorService.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractProtocolDetectorService implements com.viaversion.viaversion.api.platform.ProtocolDetectorService {

    // ========== ПОЛЯ ==========
    protected final com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap detectedProtocolIds;
    protected final java.util.concurrent.locks.ReadWriteLock lock;

    // ========== МЕТОДЫ ==========

    protected AbstractProtocolDetectorService() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.<init>, java.util.concurrent.locks.ReentrantReadWriteLock.<init>, com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.defaultReturnValue
        // Доступ к полям: com.viaversion.viaversion.platform.AbstractProtocolDetectorService.detectedProtocolIds, com.viaversion.viaversion.platform.AbstractProtocolDetectorService.lock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int serverProtocolVersion(java.lang.String arg0) {
        // Байткод инструкций: 59
        // Строковые константы: "default"
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.readLock, java.util.concurrent.locks.Lock.lock, com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.getInt, java.util.concurrent.locks.Lock.unlock, com.viaversion.viaversion.platform.AbstractProtocolDetectorService.configuredServers и другие...
        // Доступ к полям: com.viaversion.viaversion.platform.AbstractProtocolDetectorService.lock, com.viaversion.viaversion.platform.AbstractProtocolDetectorService.detectedProtocolIds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setProtocolVersion(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.writeLock, java.util.concurrent.locks.Lock.lock, com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.put, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: com.viaversion.viaversion.platform.AbstractProtocolDetectorService.lock, com.viaversion.viaversion.platform.AbstractProtocolDetectorService.detectedProtocolIds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int uncacheProtocolVersion(java.lang.String arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.writeLock, java.util.concurrent.locks.Lock.lock, com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.removeInt, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: com.viaversion.viaversion.platform.AbstractProtocolDetectorService.lock, com.viaversion.viaversion.platform.AbstractProtocolDetectorService.detectedProtocolIds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap detectedProtocolVersions() {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.concurrent.locks.ReadWriteLock.readLock, java.util.concurrent.locks.Lock.lock, com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap.<init>, java.util.concurrent.locks.Lock.unlock
        // Доступ к полям: com.viaversion.viaversion.platform.AbstractProtocolDetectorService.lock, com.viaversion.viaversion.platform.AbstractProtocolDetectorService.detectedProtocolIds
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected abstract java.util.Map configuredServers();

    protected abstract int lowestSupportedProtocolVersion();

}

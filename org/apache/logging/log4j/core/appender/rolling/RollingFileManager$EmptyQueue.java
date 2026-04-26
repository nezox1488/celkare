package org.apache.logging.log4j.core.appender.rolling;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/rolling/RollingFileManager$EmptyQueue.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

class RollingFileManager$EmptyQueue extends java.util.concurrent.ArrayBlockingQueue {

    // ========== МЕТОДЫ ==========

    RollingFileManager$EmptyQueue() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ArrayBlockingQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int remainingCapacity() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean add(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Queue is full"
        // Вызовы методов: java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void put(java.lang.Runnable arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 5
        // Строковые константы: "Unable to insert into queue"
        // Вызовы методов: java.lang.InterruptedException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean offer(java.lang.Runnable arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.concurrent.TimeUnit.toMillis, java.lang.Thread.sleep
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 11
        // Строковые константы: "Too many items in collection"
        // Вызовы методов: java.util.Collection.size, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean offer(java.lang.Object arg0, long arg1, java.util.concurrent.TimeUnit arg2) throws java.lang.InterruptedException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingFileManager$EmptyQueue.offer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void put(java.lang.Object arg0) throws java.lang.InterruptedException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingFileManager$EmptyQueue.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.rolling.RollingFileManager$EmptyQueue.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

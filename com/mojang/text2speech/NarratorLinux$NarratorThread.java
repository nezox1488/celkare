package com.mojang.text2speech;

// Декомпилировано с демаппингом из: com/mojang/text2speech/NarratorLinux$NarratorThread.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class NarratorLinux$NarratorThread implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    protected final java.util.Queue msgs;

    // ========== МЕТОДЫ ==========

    private NarratorLinux$NarratorThread() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.google.common.collect.Queues.newConcurrentLinkedQueue
        // Доступ к полям: com.mojang.text2speech.NarratorLinux$NarratorThread.msgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 21
        // Числовые константы: 100
        // Вызовы методов: java.util.Queue.peek, java.util.Queue.poll, com.mojang.text2speech.NarratorLinux$NarratorThread.say, java.lang.Thread.sleep, java.lang.InterruptedException.printStackTrace
        // Доступ к полям: com.mojang.text2speech.NarratorLinux$NarratorThread.msgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void add(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.Queue.add
        // Доступ к полям: com.mojang.text2speech.NarratorLinux$NarratorThread.msgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Queue.clear
        // Доступ к полям: com.mojang.text2speech.NarratorLinux$NarratorThread.msgs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void say(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "[<>]", ""
        // Вызовы методов: com.mojang.text2speech.NarratorLinux.access$100, java.lang.String.replaceAll, com.mojang.text2speech.NarratorLinux$FliteLibrary.say
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    NarratorLinux$NarratorThread(com.mojang.text2speech.NarratorLinux$1 arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.mojang.text2speech.NarratorLinux$NarratorThread.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

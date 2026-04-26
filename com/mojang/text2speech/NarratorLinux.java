package com.mojang.text2speech;

// Декомпилировано с демаппингом из: com/mojang/text2speech/NarratorLinux.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NarratorLinux implements com.mojang.text2speech.Narrator {

    // ========== ПОЛЯ ==========
    private static boolean libraryFound;
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final com.mojang.text2speech.NarratorLinux$NarratorThread narratorThread;
    private boolean crashed;

    // ========== МЕТОДЫ ==========

    public NarratorLinux() {
        // Байткод инструкций: 26
        // Строковые константы: "Narrator"
        // Вызовы методов: java.lang.Object.<init>, com.mojang.text2speech.NarratorLinux$NarratorThread.<init>, java.lang.Thread.<init>, java.lang.Thread.setDaemon, java.lang.Thread.setName
        // Доступ к полям: com.mojang.text2speech.NarratorLinux.narratorThread, com.mojang.text2speech.NarratorLinux.crashed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void say(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "Narrator crashed : %s"
        // Вызовы методов: com.mojang.text2speech.NarratorLinux$NarratorThread.add, java.lang.String.format, org.apache.logging.log4j.Logger.error
        // Доступ к полям: com.mojang.text2speech.NarratorLinux.crashed, com.mojang.text2speech.NarratorLinux.narratorThread, com.mojang.text2speech.NarratorLinux.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.mojang.text2speech.NarratorLinux$NarratorThread.clear
        // Доступ к полям: com.mojang.text2speech.NarratorLinux.narratorThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean active() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.text2speech.NarratorLinux.libraryFound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void destroy() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.text2speech.NarratorLinux.libraryFound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

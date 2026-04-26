package com.mojang.text2speech;

// Декомпилировано с демаппингом из: com/mojang/text2speech/NarratorWindows.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NarratorWindows implements com.mojang.text2speech.Narrator {

    // ========== ПОЛЯ ==========
    private static boolean libraryFound;
    private static final org.apache.logging.log4j.Logger LOGGER;
    private static long voice;
    private static boolean stopping;
    private final com.mojang.text2speech.NarratorWindows$NarratorThread narratorThread;
    private boolean crashed;

    // ========== МЕТОДЫ ==========

    public NarratorWindows() {
        // Байткод инструкций: 23
        // Строковые константы: "Narrator"
        // Вызовы методов: java.lang.Object.<init>, com.mojang.text2speech.NarratorWindows$NarratorThread.<init>, java.lang.Thread.<init>, java.lang.Thread.setName, java.lang.Thread.start
        // Доступ к полям: com.mojang.text2speech.NarratorWindows.narratorThread, com.mojang.text2speech.NarratorWindows.crashed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void say(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 34
        // Строковые константы: "Narrator crashed : %s"
        // Вызовы методов: com.mojang.text2speech.NarratorWindows$Message.<init>, com.mojang.text2speech.NarratorWindows$NarratorThread.add, java.lang.String.format, org.apache.logging.log4j.Logger.error
        // Доступ к полям: com.mojang.text2speech.NarratorWindows.crashed, com.mojang.text2speech.NarratorWindows.narratorThread, com.mojang.text2speech.NarratorWindows.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 14
        // Строковые константы: ""
        // Вызовы методов: com.mojang.text2speech.NarratorWindows$NarratorThread.clear, com.mojang.text2speech.NarratorWindows$Message.<init>, com.mojang.text2speech.NarratorWindows$NarratorThread.add
        // Доступ к полям: com.mojang.text2speech.NarratorWindows.narratorThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean active() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.text2speech.NarratorWindows.libraryFound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void destroy() {
        // Байткод инструкций: 14
        // Вызовы методов: com.mojang.text2speech.NarratorWindows$NarratorThread.join, com.mojang.text2speech.NarratorWindows$SAPIWrapperSolutionDLL.uninit
        // Доступ к полям: com.mojang.text2speech.NarratorWindows.stopping, com.mojang.text2speech.NarratorWindows.narratorThread, com.mojang.text2speech.NarratorWindows.voice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.text2speech.NarratorWindows.stopping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static long access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: com.mojang.text2speech.NarratorWindows.voice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}

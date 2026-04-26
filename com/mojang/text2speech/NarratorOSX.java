package com.mojang.text2speech;

// Декомпилировано с демаппингом из: com/mojang/text2speech/NarratorOSX.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class NarratorOSX extends ca.weblite.objc.NSObject implements com.mojang.text2speech.Narrator {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.Logger LOGGER;
    private final ca.weblite.objc.Proxy synth;
    private boolean speaking;
    private boolean crashed;
    private final java.util.Queue queue;

    // ========== МЕТОДЫ ==========

    public NarratorOSX() {
        // Байткод инструкций: 33
        // Строковые константы: "NSObject", "NSSpeechSynthesizer", "alloc" и еще 2
        // Вызовы методов: ca.weblite.objc.NSObject.<init>, ca.weblite.objc.Client.getInstance, ca.weblite.objc.Client.sendProxy, com.google.common.collect.Queues.newConcurrentLinkedQueue, ca.weblite.objc.Proxy.send
        // Доступ к полям: com.mojang.text2speech.NarratorOSX.synth, com.mojang.text2speech.NarratorOSX.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void startSpeaking(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "startSpeakingString:"
        // Вызовы методов: ca.weblite.objc.Proxy.send
        // Доступ к полям: com.mojang.text2speech.NarratorOSX.synth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void didFinishSpeaking(boolean arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: java.util.Queue.isEmpty, java.util.Queue.poll, com.mojang.text2speech.NarratorOSX.startSpeaking
        // Доступ к полям: com.mojang.text2speech.NarratorOSX.queue, com.mojang.text2speech.NarratorOSX.speaking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void say(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "stopSpeaking", "Narrator crashed : %s"
        // Вызовы методов: ca.weblite.objc.Proxy.send, java.util.Queue.offer, com.mojang.text2speech.NarratorOSX.startSpeaking, java.lang.String.format, org.apache.logging.log4j.Logger.error
        // Доступ к полям: com.mojang.text2speech.NarratorOSX.crashed, com.mojang.text2speech.NarratorOSX.synth, com.mojang.text2speech.NarratorOSX.speaking, com.mojang.text2speech.NarratorOSX.queue, com.mojang.text2speech.NarratorOSX.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 11
        // Строковые константы: "stopSpeaking"
        // Вызовы методов: java.util.Queue.clear, ca.weblite.objc.Proxy.send
        // Доступ к полям: com.mojang.text2speech.NarratorOSX.queue, com.mojang.text2speech.NarratorOSX.synth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean active() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void destroy() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}

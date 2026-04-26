package de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider;

// Декомпилировано с демаппингом из: de/gerrygames/viarewind/protocol/protocol1_7_6_10to1_8/provider/TitleRenderProvider.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class TitleRenderProvider implements com.viaversion.viaversion.api.platform.providers.Provider {

    // ========== ПОЛЯ ==========
    protected java.util.Map fadeIn;
    protected java.util.Map stay;
    protected java.util.Map fadeOut;
    protected java.util.Map titles;
    protected java.util.Map subTitles;
    protected java.util.Map times;

    // ========== МЕТОДЫ ==========

    public TitleRenderProvider() {
        // Байткод инструкций: 33
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.fadeIn, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.stay, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.fadeOut, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.titles, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.subTitles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTimings(java.util.UUID arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 34
        // Вызовы методов: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.setFadeIn, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.setStay, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.setFadeOut, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.getTime, java.util.concurrent.atomic.AtomicInteger.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void reset(java.util.UUID arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.Map.remove, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.getTime, java.util.concurrent.atomic.AtomicInteger.set
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.titles, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.subTitles, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.fadeIn, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.stay, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.fadeOut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTitle(java.util.UUID arg0, java.lang.String arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.Map.put, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.getTime, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.getFadeIn, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.getStay, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.getFadeOut
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.titles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSubTitle(java.util.UUID arg0, java.lang.String arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.put
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.subTitles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear(java.util.UUID arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.Map.remove, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.getTime, java.util.concurrent.atomic.AtomicInteger.set
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.titles, de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.subTitles
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.concurrent.atomic.AtomicInteger getTime(java.util.UUID arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.util.Map.computeIfAbsent
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.times
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getFadeIn(java.util.UUID arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.getOrDefault, java.lang.Integer.intValue
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.fadeIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getStay(java.util.UUID arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.getOrDefault, java.lang.Integer.intValue
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.stay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getFadeOut(java.util.UUID arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.getOrDefault, java.lang.Integer.intValue
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.fadeOut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setFadeIn(java.util.UUID arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.put, java.util.Map.remove
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.fadeIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setStay(java.util.UUID arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.put, java.util.Map.remove
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.stay
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setFadeOut(java.util.UUID arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Integer.valueOf, java.util.Map.put, java.util.Map.remove
        // Доступ к полям: de.gerrygames.viarewind.protocol.protocol1_7_6_10to1_8.provider.TitleRenderProvider.fadeOut
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.util.concurrent.atomic.AtomicInteger lambda$getTime$0(java.util.UUID arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

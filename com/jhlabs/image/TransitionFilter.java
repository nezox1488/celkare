package com.jhlabs.image;

// Декомпилировано с демаппингом из: com/jhlabs/image/TransitionFilter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class TransitionFilter extends com.jhlabs.image.AbstractBufferedImageOp {

    // ========== ПОЛЯ ==========
    private float transition;
    private java.awt.image.BufferedImage destination;
    private java.lang.String property;
    private java.lang.reflect.Method method;
    protected java.awt.image.BufferedImageOp filter;
    protected float minValue;
    protected float maxValue;

    // ========== МЕТОДЫ ==========

    private TransitionFilter() {
        // Байткод инструкций: 6
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>
        // Доступ к полям: com.jhlabs.image.TransitionFilter.transition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public TransitionFilter(java.awt.image.BufferedImageOp arg0, java.lang.String arg1, float arg2, float arg3) {
        // Байткод инструкций: 75
        // Строковые константы: "No such property in object: "
        // Вызовы методов: com.jhlabs.image.AbstractBufferedImageOp.<init>, java.lang.Object.getClass, java.beans.Introspector.getBeanInfo, java.beans.BeanInfo.getPropertyDescriptors, java.beans.PropertyDescriptor.getName и другие...
        // Доступ к полям: com.jhlabs.image.TransitionFilter.transition, com.jhlabs.image.TransitionFilter.filter, com.jhlabs.image.TransitionFilter.property, com.jhlabs.image.TransitionFilter.minValue, com.jhlabs.image.TransitionFilter.maxValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setTransition(float arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TransitionFilter.transition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public float getTransition() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TransitionFilter.transition
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public void setDestination(java.awt.image.BufferedImage arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.jhlabs.image.TransitionFilter.destination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage getDestination() {
        // Байткод инструкций: 3
        // Доступ к полям: com.jhlabs.image.TransitionFilter.destination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void prepareFilter(float arg0) {
        // Байткод инструкций: 34
        // Строковые константы: "Error setting value for proper..."
        // Вызовы методов: java.lang.Float.<init>, java.lang.reflect.Method.invoke, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.jhlabs.image.TransitionFilter.method, com.jhlabs.image.TransitionFilter.filter, com.jhlabs.image.TransitionFilter.property
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.awt.image.BufferedImage filter(java.awt.image.BufferedImage arg0, java.awt.image.BufferedImage arg1) {
        // Байткод инструкций: 88
        // Вызовы методов: com.jhlabs.image.TransitionFilter.createCompatibleDestImage, java.awt.image.BufferedImage.createGraphics, com.jhlabs.image.TransitionFilter.prepareFilter, java.awt.Graphics2D.drawImage, java.awt.AlphaComposite.getInstance и другие...
        // Доступ к полям: com.jhlabs.image.TransitionFilter.destination, com.jhlabs.image.TransitionFilter.transition, com.jhlabs.image.TransitionFilter.minValue, com.jhlabs.image.TransitionFilter.maxValue, com.jhlabs.image.TransitionFilter.filter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 2
        // Строковые константы: "Transitions/Transition..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

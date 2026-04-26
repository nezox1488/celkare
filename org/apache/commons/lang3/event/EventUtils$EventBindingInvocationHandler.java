package org.apache.commons.lang3.event;

// Декомпилировано с демаппингом из: org/apache/commons/lang3/event/EventUtils$EventBindingInvocationHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class EventUtils$EventBindingInvocationHandler implements java.lang.reflect.InvocationHandler {

    // ========== ПОЛЯ ==========
    private final java.lang.Object target;
    private final java.lang.String methodName;
    private final java.util.Set eventTypes;

    // ========== МЕТОДЫ ==========

    EventUtils$EventBindingInvocationHandler(java.lang.Object arg0, java.lang.String arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.util.Arrays.asList, java.util.HashSet.<init>
        // Доступ к полям: org.apache.commons.lang3.event.EventUtils$EventBindingInvocationHandler.target, org.apache.commons.lang3.event.EventUtils$EventBindingInvocationHandler.methodName, org.apache.commons.lang3.event.EventUtils$EventBindingInvocationHandler.eventTypes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object invoke(java.lang.Object arg0, java.lang.reflect.Method arg1, java.lang.Object[] arg2) throws java.lang.Throwable {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.Set.isEmpty, java.lang.reflect.Method.getName, java.util.Set.contains, org.apache.commons.lang3.event.EventUtils$EventBindingInvocationHandler.hasMatchingParametersMethod, org.apache.commons.lang3.reflect.MethodUtils.invokeMethod
        // Доступ к полям: org.apache.commons.lang3.event.EventUtils$EventBindingInvocationHandler.eventTypes, org.apache.commons.lang3.event.EventUtils$EventBindingInvocationHandler.target, org.apache.commons.lang3.event.EventUtils$EventBindingInvocationHandler.methodName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean hasMatchingParametersMethod(java.lang.reflect.Method arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.getClass, java.lang.reflect.Method.getParameterTypes, org.apache.commons.lang3.reflect.MethodUtils.getAccessibleMethod
        // Доступ к полям: org.apache.commons.lang3.event.EventUtils$EventBindingInvocationHandler.target, org.apache.commons.lang3.event.EventUtils$EventBindingInvocationHandler.methodName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}

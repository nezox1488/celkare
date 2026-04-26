package javafx.concurrent;

// Декомпилировано с демаппингом из: javafx/concurrent/EventHelper.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class EventHelper {

    // ========== ПОЛЯ ==========
    private final javafx.event.EventTarget target;
    private final javafx.beans.property.ObjectProperty onReady;
    private final javafx.beans.property.ObjectProperty onScheduled;
    private final javafx.beans.property.ObjectProperty onRunning;
    private final javafx.beans.property.ObjectProperty onSucceeded;
    private final javafx.beans.property.ObjectProperty onCancelled;
    private final javafx.beans.property.ObjectProperty onFailed;
    private com.sun.javafx.event.EventHandlerManager internalEventDispatcher;

    // ========== МЕТОДЫ ==========

    final javafx.beans.property.ObjectProperty onReadyProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.concurrent.EventHelper.onReady
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final javafx.event.EventHandler getOnReady() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.EventHelper.onReady
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setOnReady(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.concurrent.EventHelper.onReady
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final javafx.beans.property.ObjectProperty onScheduledProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.concurrent.EventHelper.onScheduled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final javafx.event.EventHandler getOnScheduled() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.EventHelper.onScheduled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setOnScheduled(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.concurrent.EventHelper.onScheduled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final javafx.beans.property.ObjectProperty onRunningProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.concurrent.EventHelper.onRunning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final javafx.event.EventHandler getOnRunning() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.EventHelper.onRunning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setOnRunning(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.concurrent.EventHelper.onRunning
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final javafx.beans.property.ObjectProperty onSucceededProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.concurrent.EventHelper.onSucceeded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final javafx.event.EventHandler getOnSucceeded() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.EventHelper.onSucceeded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setOnSucceeded(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.concurrent.EventHelper.onSucceeded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final javafx.beans.property.ObjectProperty onCancelledProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.concurrent.EventHelper.onCancelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final javafx.event.EventHandler getOnCancelled() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.EventHelper.onCancelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setOnCancelled(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.concurrent.EventHelper.onCancelled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final javafx.beans.property.ObjectProperty onFailedProperty() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.concurrent.EventHelper.onFailed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final javafx.event.EventHandler getOnFailed() {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.get
        // Доступ к полям: javafx.concurrent.EventHelper.onFailed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void setOnFailed(javafx.event.EventHandler arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.beans.property.ObjectProperty.set
        // Доступ к полям: javafx.concurrent.EventHelper.onFailed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    EventHelper(javafx.event.EventTarget arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "onReady", "onScheduled", "onRunning" и еще 3
        // Вызовы методов: java.lang.Object.<init>, javafx.concurrent.EventHelper$1.<init>, javafx.concurrent.EventHelper$2.<init>, javafx.concurrent.EventHelper$3.<init>, javafx.concurrent.EventHelper$4.<init> и другие...
        // Доступ к полям: javafx.concurrent.EventHelper.target, javafx.concurrent.EventHelper.onReady, javafx.concurrent.EventHelper.onScheduled, javafx.concurrent.EventHelper.onRunning, javafx.concurrent.EventHelper.onSucceeded
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void addEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.EventHelper.getInternalEventDispatcher, com.sun.javafx.event.EventHandlerManager.addEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void removeEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.EventHelper.getInternalEventDispatcher, com.sun.javafx.event.EventHandlerManager.removeEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void addEventFilter(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.EventHelper.getInternalEventDispatcher, com.sun.javafx.event.EventHandlerManager.addEventFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void removeEventFilter(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.EventHelper.getInternalEventDispatcher, com.sun.javafx.event.EventHandlerManager.removeEventFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    final void setEventHandler(javafx.event.EventType arg0, javafx.event.EventHandler arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.concurrent.EventHelper.getInternalEventDispatcher, com.sun.javafx.event.EventHandlerManager.setEventHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.event.EventHandlerManager getInternalEventDispatcher() {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.event.EventHandlerManager.<init>
        // Доступ к полям: javafx.concurrent.EventHelper.internalEventDispatcher, javafx.concurrent.EventHelper.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final void fireEvent(javafx.event.Event arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.event.Event.fireEvent
        // Доступ к полям: javafx.concurrent.EventHelper.target
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    javafx.event.EventDispatchChain buildEventDispatchChain(javafx.event.EventDispatchChain arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.concurrent.EventHelper.getInternalEventDispatcher, javafx.event.EventDispatchChain.append
        // Доступ к полям: javafx.concurrent.EventHelper.internalEventDispatcher
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

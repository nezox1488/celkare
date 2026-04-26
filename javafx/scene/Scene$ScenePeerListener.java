package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Scene$ScenePeerListener.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Scene$ScenePeerListener implements com.sun.javafx.tk.TKSceneListener {

    // ========== ПОЛЯ ==========
    final javafx.scene.Scene this$0;

    // ========== МЕТОДЫ ==========

    Scene$ScenePeerListener(javafx.scene.Scene arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: javafx.scene.Scene$ScenePeerListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changedLocation(float arg0, float arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.scene.Scene.getX, javafx.scene.Scene.setX, javafx.scene.Scene.getY, javafx.scene.Scene.setY
        // Доступ к полям: javafx.scene.Scene$ScenePeerListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changedSize(float arg0, float arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: javafx.scene.Scene.getWidth, javafx.scene.Scene.setWidth, javafx.scene.Scene.getHeight, javafx.scene.Scene.setHeight
        // Доступ к полям: javafx.scene.Scene$ScenePeerListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void mouseEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, javafx.scene.input.MouseButton arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12, boolean arg13, boolean arg14, boolean arg15, boolean arg16) {
        // Байткод инструкций: 29
        // Вызовы методов: javafx.scene.input.MouseEvent.<init>, javafx.scene.Scene.processMouseEvent
        // Доступ к полям: javafx.scene.Scene$ScenePeerListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void keyEvent(javafx.scene.input.KeyEvent arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: javafx.scene.Scene.processKeyEvent
        // Доступ к полям: javafx.scene.Scene$ScenePeerListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void inputMethodEvent(javafx.event.EventType arg0, javafx.collections.ObservableList arg1, java.lang.String arg2, int arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.scene.input.InputMethodEvent.<init>, javafx.scene.Scene.processInputMethodEvent
        // Доступ к полям: javafx.scene.Scene$ScenePeerListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void menuEvent(double arg0, double arg1, double arg2, double arg3, boolean arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.scene.Scene.processMenuEvent
        // Доступ к полям: javafx.scene.Scene$ScenePeerListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void scrollEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, int arg7, int arg8, int arg9, int arg10, int arg11, double arg12, double arg13, double arg14, double arg15, boolean arg16, boolean arg17, boolean arg18, boolean arg19, boolean arg20, boolean arg21) {
        // Байткод инструкций: 202
        // Вызовы методов: java.lang.Math.round, javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, java.lang.Double.isNaN, javafx.scene.Scene.pick и другие...
        // Доступ к полям: javafx.scene.input.ScrollEvent$HorizontalTextScrollUnits.CHARACTERS, javafx.scene.input.ScrollEvent$HorizontalTextScrollUnits.NONE, javafx.scene.input.ScrollEvent$VerticalTextScrollUnits.LINES, javafx.scene.input.ScrollEvent$VerticalTextScrollUnits.PAGES, javafx.scene.input.ScrollEvent$VerticalTextScrollUnits.NONE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void zoomEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12) {
        // Байткод инструкций: 106
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, java.lang.Double.isNaN, javafx.scene.Scene.pick, javafx.scene.input.ZoomEvent.<init> и другие...
        // Доступ к полям: javafx.scene.input.ZoomEvent.ZOOM_FINISHED, javafx.scene.Scene$ScenePeerListener.this$0, javafx.scene.Scene.zoomGesture, javafx.scene.Scene$TouchGesture.sceneCoords, javafx.scene.Scene$TouchGesture.screenCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void rotateEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12) {
        // Байткод инструкций: 106
        // Вызовы методов: javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, java.lang.Double.isNaN, javafx.scene.Scene.pick, javafx.scene.input.RotateEvent.<init> и другие...
        // Доступ к полям: javafx.scene.input.RotateEvent.ROTATION_FINISHED, javafx.scene.Scene$ScenePeerListener.this$0, javafx.scene.Scene.rotateGesture, javafx.scene.Scene$TouchGesture.sceneCoords, javafx.scene.Scene$TouchGesture.screenCoords
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void swipeEvent(javafx.event.EventType arg0, int arg1, double arg2, double arg3, double arg4, double arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10) {
        // Байткод инструкций: 75
        // Вызовы методов: java.lang.Double.isNaN, javafx.geometry.Point2D.getX, javafx.geometry.Point2D.getY, javafx.scene.Scene.pick, javafx.scene.input.SwipeEvent.<init> и другие...
        // Доступ к полям: javafx.scene.Scene$ScenePeerListener.this$0, javafx.scene.Scene.cursorScenePos, javafx.scene.Scene.cursorScreenPos, javafx.scene.Scene.inMousePick, javafx.scene.Scene.swipeGesture
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void touchEventBegin(long arg0, int arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6) {
        // Байткод инструкций: 44
        // Вызовы методов: javafx.scene.input.TouchEvent.<init>
        // Доступ к полям: javafx.scene.Scene$ScenePeerListener.this$0, javafx.scene.Scene.nextTouchEvent, javafx.scene.input.TouchEvent.ANY, javafx.scene.Scene.touchPoints, javafx.scene.Scene.touchPointIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void touchEventNext(javafx.scene.input.TouchPoint$State arg0, long arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 148
        // Строковые константы: "Too many touch points reported"
        // Вызовы методов: javafx.scene.Scene$TouchMap.add, javafx.scene.Scene$TouchMap.get, javafx.scene.Scene$TouchMap.remove, javafx.scene.Scene$TouchMap.getOrder, java.lang.RuntimeException.<init> и другие...
        // Доступ к полям: javafx.scene.Scene.inMousePick, javafx.scene.Scene$ScenePeerListener.this$0, javafx.scene.Scene.nextTouchEvent, javafx.scene.Scene.touchPointIndex, javafx.scene.input.TouchPoint$State.PRESSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void touchEventEnd() {
        // Байткод инструкций: 40
        // Строковые константы: "Wrong number of touch points r..."
        // Вызовы методов: java.lang.RuntimeException.<init>, javafx.scene.Scene.processTouchEvent, javafx.scene.Scene$TouchMap.cleanup
        // Доступ к полям: javafx.scene.Scene$ScenePeerListener.this$0, javafx.scene.Scene.nextTouchEvent, javafx.scene.Scene.touchPointIndex, javafx.scene.Scene.touchPoints, javafx.scene.Scene.touchMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.glass.ui.Accessible getSceneAccessible() {
        // Байткод инструкций: 4
        // Вызовы методов: javafx.scene.Scene.getAccessible
        // Доступ к полям: javafx.scene.Scene$ScenePeerListener.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}

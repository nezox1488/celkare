package org.lwjgl.glfw;

// Декомпилировано с демаппингом из: org/lwjgl/glfw/GLFWVulkan.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class GLFWVulkan {

    // ========== МЕТОДЫ ==========

    protected GLFWVulkan() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean glfwVulkanSupported() {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.JNI.invokeI
        // Доступ к полям: org.lwjgl.glfw.GLFWVulkan$Functions.VulkanSupported
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static long nglfwGetRequiredInstanceExtensions(long arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.lwjgl.system.JNI.invokePP
        // Доступ к полям: org.lwjgl.glfw.GLFWVulkan$Functions.GetRequiredInstanceExtensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static org.lwjgl.PointerBuffer glfwGetRequiredInstanceExtensions() {
        // Байткод инструкций: 34
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.callocInt, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.glfw.GLFWVulkan.nglfwGetRequiredInstanceExtensions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static long nglfwGetInstanceProcAddress(long arg0, long arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: org.lwjgl.system.JNI.invokePPP
        // Доступ к полям: org.lwjgl.glfw.GLFWVulkan$Functions.GetInstanceProcAddress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long glfwGetInstanceProcAddress(org.lwjgl.vulkan.VkInstance arg0, java.nio.ByteBuffer arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.lwjgl.system.Checks.checkNT1, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.glfw.GLFWVulkan.nglfwGetInstanceProcAddress
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long glfwGetInstanceProcAddress(org.lwjgl.vulkan.VkInstance arg0, java.lang.CharSequence arg1) {
        // Байткод инструкций: 33
        // Вызовы методов: org.lwjgl.system.MemoryStack.stackGet, org.lwjgl.system.MemoryStack.getPointer, org.lwjgl.system.MemoryStack.nASCII, org.lwjgl.system.MemoryStack.getPointerAddress, org.lwjgl.system.MemoryUtil.memAddressSafe
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static boolean glfwGetPhysicalDevicePresentationSupport(org.lwjgl.vulkan.VkInstance arg0, org.lwjgl.vulkan.VkPhysicalDevice arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: org.lwjgl.vulkan.VkInstance.address, org.lwjgl.vulkan.VkPhysicalDevice.address, org.lwjgl.system.JNI.invokePPI
        // Доступ к полям: org.lwjgl.glfw.GLFWVulkan$Functions.GetPhysicalDevicePresentationSupport
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static int nglfwCreateWindowSurface(long arg0, long arg1, long arg2, long arg3) {
        // Байткод инструкций: 21
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.vulkan.VkAllocationCallbacks.validate, org.lwjgl.system.JNI.invokePPPPI
        // Доступ к полям: org.lwjgl.glfw.GLFWVulkan$Functions.CreateWindowSurface, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glfwCreateWindowSurface(org.lwjgl.vulkan.VkInstance arg0, long arg1, org.lwjgl.vulkan.VkAllocationCallbacks arg2, java.nio.LongBuffer arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.vulkan.VkInstance.address, org.lwjgl.system.MemoryUtil.memAddressSafe, org.lwjgl.system.MemoryUtil.memAddress, org.lwjgl.glfw.GLFWVulkan.nglfwCreateWindowSurface
        // Доступ к полям: org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int glfwCreateWindowSurface(org.lwjgl.vulkan.VkInstance arg0, long arg1, org.lwjgl.vulkan.VkAllocationCallbacks arg2, long[] arg3) {
        // Байткод инструкций: 25
        // Вызовы методов: org.lwjgl.system.Checks.check, org.lwjgl.vulkan.VkAllocationCallbacks.address, org.lwjgl.vulkan.VkAllocationCallbacks.validate, org.lwjgl.vulkan.VkInstance.address, org.lwjgl.system.MemoryUtil.memAddressSafe
        // Доступ к полям: org.lwjgl.glfw.GLFWVulkan$Functions.CreateWindowSurface, org.lwjgl.system.Checks.CHECKS
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}

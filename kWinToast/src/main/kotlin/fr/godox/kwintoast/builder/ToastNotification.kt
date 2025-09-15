package fr.godox.kwintoast.builder

import fr.godox.kwintoast.NotificationManager

class ToastNotification {

    private object ToastElementGenerator : IdGenerator()
    internal val toastId = NotificationManager.ToastIdGenerator.newId

    internal val visualElements = mutableMapOf<Int, ToastVisualElement>()
    internal val actionsElements = mutableMapOf<Int, ToastActionElement>()

    fun addElement(toastElement: ToastElement) {
        when (toastElement) {
            is ToastVisualElement -> visualElements[toastElement.elementId] = toastElement
            is ToastActionElement -> actionsElements[toastElement.elementId] = toastElement
        }
    }

}
package fr.godox.kwintoast.builder

import fr.godox.kwintoast.NotificationManager
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

internal open class IdGenerator {
    var newId = 0
        private set
        get() = field++
}

open class ToastActionElement(toastId: Int) : ToastElement(toastId) {

}

open class ToastVisualElement(toast: Int) : ToastElement(toast) {

    internal val pointers = mutableMapOf<Int, PointerBinding<out Any>>()

    private object PointerBindingGenerator : IdGenerator()

    fun <T : Any> binding() : ReadWriteProperty<ToastVisualElement, T> {
        return PointerBinding<T>().also {
            pointers[it.bindingId] = it
//            NotificationManager.initBinding(toastId, it.bindingId)
        }
    }

    internal inner class PointerBinding<T : Any> : ReadWriteProperty<ToastVisualElement, T> {

        internal val bindingId: Int = PointerBindingGenerator.newId

        private lateinit var value: T

        override fun getValue(thisRef: ToastVisualElement, property: KProperty<*>): T {
            return value
        }

        override fun setValue(thisRef: ToastVisualElement, property: KProperty<*>, value: T) {
            NotificationManager.updateValue(thisRef, property.name, bindingId, value)
            initValue(value)
        }

        @Suppress("UNCHECKED_CAST")
        internal fun initValue(value: Any) {
            this.value = value as T
        }

    }

}
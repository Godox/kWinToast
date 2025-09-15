package fr.godox.kwintoast.builder

sealed class ToastElement(val toastId: Int) {

    internal val elementId = ToastElementIdGenerator.newId

    private object ToastElementIdGenerator : IdGenerator()

}
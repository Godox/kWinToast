package fr.godox.kwintoast

import fr.godox.kwintoast.binding.HString
import fr.godox.kwintoast.binding.HStringMap
import fr.godox.kwintoast.binding.WinToast
import fr.godox.kwintoast.builder.IdGenerator
import fr.godox.kwintoast.builder.ToastNotification
import fr.godox.kwintoast.builder.ToastVisualElement
import org.bytedeco.javacpp.CharPointer
import org.bytedeco.javacpp.IntPointer


object NotificationManager {

    internal object ToastIdGenerator : IdGenerator()

    private val toastMap = mutableMapOf<Int, ToastNotification>()

    fun createToast() = ToastNotification().also {
        toastMap[it.toastId] = it
    }

    internal fun updateValue(toastElement: ToastVisualElement, propName: String, bindingId: Int, value: Any) {
        val erro = IntPointer(0)
        winToast.update(
            HStringMap().apply {
                put(HString(CharPointer(bindingId.toString())), HString(CharPointer(value.toString())))
            },
            erro
        )
        if (erro.get() != 0) {
            println("Update Error: $propName cannot be set to $value")
        }
    }

    var appName: String = "kWinToast"
        set(value) {
            winToast.setAppName(CharPointer(value))
            field = value
        }

    val winToast = WinToast.instance()!!.apply {
        setAppName(CharPointer(appName))
        val aumi = configureAUMI(
            CharPointer("KWinToast"),
            CharPointer("ProductName"),
            CharPointer("SubProduct"),
            CharPointer("VersionInformation")
        )
        setAppUserModelId(aumi)
        if (!initialize()) {
            throw UnsupportedOperationException()
        }
    }
//
//
//    fun loadFromFile(controller: WinToastController, path: String): String {
//        val fileContent = File(this::class.java.getResource("/notif/$path")?.toURI() ?: throw FileNotFoundException())
//        return ToastXmlParser(fileContent.readText(), controller).parseAndProcessXml()
//    }

}
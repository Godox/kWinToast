package fr.godox.kwintoast.builder

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement

@JacksonXmlRootElement(localName = "progress")
class WinNotifProgressBar(toastId: Int) : ToastVisualElement(toastId) {

    @get:JacksonXmlProperty(localName = "title", isAttribute = true)
    var title: String by binding()

    @get:JacksonXmlProperty(localName = "status", isAttribute = true)
    var status: String by binding()

    @get:JacksonXmlProperty(localName = "value", isAttribute = true)
    var value: String by binding()

    @get:JacksonXmlProperty(localName = "valueStringOverride", isAttribute = true)
    var valueStringOverride: String by binding()

}
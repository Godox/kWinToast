package fr.godox.kwintoast.global.tags

import fr.godox.kwintoast.global.PointerBinding

class WinToastInput(override val id: String) : IWinToastElement {

    override val tag: String = "input"

    @ToastAttribute("type")
    val type: Type by PointerBinding()

    @ToastAttribute("placeHolderContent")
    var placeHolderContent: String by PointerBinding()

    @ToastAttribute("title")
    var title: String by PointerBinding()

    enum class Type {
        TEXT, SELECTION;

        override fun toString(): String {
            return name.lowercase()
        }
    }

}

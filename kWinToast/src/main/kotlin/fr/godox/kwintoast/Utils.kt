package fr.godox.kwintoast

inline fun <reified T> Iterable<Any>.firstOfTypeOrNull() = firstOrNull { it is T } as T?

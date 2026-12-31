package com.vaniai.core

object SafeTrashManager {
    private val trashQueue = mutableListOf<String>()

    fun moveToTrash(path: String, hasStoragePermission: Boolean): String {
        if (!hasStoragePermission) return "BLOCKED: STORAGE_PERMISSION_MISSING"
        trashQueue.add(path)
        return "TRASHED: $path"
    }

    fun undoLast(): String {
        if (trashQueue.isEmpty()) return "EMPTY"
        val restored = trashQueue.removeAt(trashQueue.lastIndex)
        return "RESTORED: $restored"
    }
}

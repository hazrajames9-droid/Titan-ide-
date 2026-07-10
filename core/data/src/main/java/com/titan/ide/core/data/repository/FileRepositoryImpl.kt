package com.titan.ide.core.data.repository

import com.titan.ide.core.domain.repository.FileRepository
import java.io.File
import javax.inject.Inject

class FileRepositoryImpl @Inject constructor() : FileRepository {
    override fun getFiles(path: String): List<File> {
        val root = File(path)
        return root.listFiles()?.toList() ?: emptyList()
    }

    override fun readFile(path: String): String {
        return File(path).readText()
    }

    override fun writeFile(path: String, content: String) {
        File(path).writeText(content)
    }

    override fun createDirectory(path: String) {
        File(path).mkdirs()
    }

    override fun deleteFile(path: String) {
        File(path).deleteRecursively()
    }

    override fun renameFile(oldPath: String, newPath: String) {
        File(oldPath).renameTo(File(newPath))
    }
}

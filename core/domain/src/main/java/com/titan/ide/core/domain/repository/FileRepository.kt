package com.titan.ide.core.domain.repository

import java.io.File

interface FileRepository {
    fun getFiles(path: String): List<File>
    fun readFile(path: String): String
    fun writeFile(path: String, content: String)
    fun createDirectory(path: String)
    fun deleteFile(path: String)
    fun renameFile(oldPath: String, newPath: String)
}

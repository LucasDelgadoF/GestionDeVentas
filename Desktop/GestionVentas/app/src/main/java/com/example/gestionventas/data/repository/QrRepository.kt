package com.example.gestionventas.data.repository

import com.example.gestionventas.model.QrResult

class QrRepository {
    fun processQrContent(content: String): QrResult {

        return QrResult(content)
    }
}

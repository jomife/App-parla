package com.example.aplicacio_parla

import android.content.Context
import com.example.aplicacio_parla.model.Arrel
import com.example.aplicacio_parla.model.Categoria
import com.google.gson.Gson

fun carregarCategories(context: Context): Arrel {
    val json = context.assets.open("categories.json")
        .bufferedReader()
        .use { it.readText() }

    return Gson().fromJson(json, Arrel::class.java)
}

// Busca una categoría dins la llista de categories a partir d'un ID o nom
fun buscarCategoria(categories: List<Categoria>, clau: String): Categoria? {
    for (categoria in categories) {
        if (categoria.id == clau || categoria.nom == clau) {
            return categoria
        }
        val trobadaEnSub = buscarCategoria(categoria.subcategories, clau)
        if (trobadaEnSub != null) {
            return trobadaEnSub
        }
    }
    return null
}
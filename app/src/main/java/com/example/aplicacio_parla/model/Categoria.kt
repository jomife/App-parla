package com.example.aplicacio_parla.model

data class Categoria(
    val nom: String,
    val seleccionable: Boolean,
    val text_frase: String?,
    val icona: String?,
    val paraules: List<Paraula>,
    val subcategories: List<Categoria>,
    val id: String
)
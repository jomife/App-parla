package com.example.aplicacio_parla

import com.example.aplicacio_parla.model.Categoria

data class EstatFrase(
    val paraules: List<String> = emptyList(),
    val auxiliar: String? = null
) {
    // Quan entrem a una categoria o subcategoria
    fun enEntrarCategoria(categoria: Categoria): EstatFrase {
        if (categoria.seleccionable == false) return this

        var textFinal: String = categoria.nom

        if (categoria.text_frase != null) {
            if (categoria.text_frase.isNotBlank()) {
                textFinal = categoria.text_frase
            }
        }

        return copy(auxiliar = textFinal)
    }

    // Quan es fa clic a una paraula de l'últim nivell
    fun enSeleccionarParaulaFinal(textParaula: String): EstatFrase {
        return copy(
            paraules = paraules + textParaula,
            auxiliar = null
        )
    }

    // Quan es tira enrere: si s'arriba a la pantalla principal i hi ha auxiliar, es consolida
    fun enTornarEnrere(tornantAHome: Boolean): EstatFrase {
        if (tornantAHome && auxiliar != null) {
            return copy(
                paraules = paraules + auxiliar,
                auxiliar = null
            )
        }
        return this
    }

    fun esborrarParaula(index: Int): EstatFrase {
        if (index < 0 || index >= paraules.size) {
            return this
        }

        val novaLlista = mutableListOf<String>()

        for (i in paraules.indices) {
            if (i != index) {
                novaLlista.add(paraules[i])
            }
        }

        return copy(paraules = novaLlista)
    }

    fun esborrarUltimaParaula(): EstatFrase {
        if (paraules.isEmpty()) return this
        return copy(paraules = paraules.dropLast(1))
    }

    fun esborrarTot(): EstatFrase {
        return EstatFrase()
    }
}
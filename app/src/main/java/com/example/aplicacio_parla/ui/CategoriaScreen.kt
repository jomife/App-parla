package com.example.aplicacio_parla.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.aplicacio_parla.model.Categoria
import com.example.aplicacio_parla.model.Paraula

@Composable
fun CategoriaScreen(
    categoria: Categoria,
    paraulesFrase: List<String>,
    onSubcategoriaClick: (Categoria) -> Unit,
    onParaulaClick: (Paraula) -> Unit,
    onBackClick: () -> Unit,
    onEsborrarParaula: (Int) -> Unit,
    onEsborrarUltimaParaula: () -> Unit,
    onDirEnVeuAlta: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(span = { GridItemSpan(2) }) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Tornar enrere"
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = "Enrere")
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = categoria.nom,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            item(span = { GridItemSpan(2) }) {
                BlocFraseIParlar(
                    paraulesFrase = paraulesFrase,
                    onEsborrarParaula = onEsborrarParaula,
                    onEsborrarUltimaParaula = onEsborrarUltimaParaula,
                    onDirEnVeuAlta = onDirEnVeuAlta
                )
            }

            if (categoria.subcategories.isNotEmpty()) {
                item(span = { GridItemSpan(2) }) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Subcategories",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                items(categoria.subcategories, key = { it.id ?: it.nom }) { sub ->
                    CardElement(
                        titol = sub.nom,
                        onClick = { onSubcategoriaClick(sub) }
                    )
                }
            }

            if (categoria.paraules.isNotEmpty()) {
                item(span = { GridItemSpan(2) }) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Paraules",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                items(categoria.paraules, key = { it.id ?: it.nom }) { paraula ->
                    CardElement(
                        titol = paraula.nom,
                        onClick = { onParaulaClick(paraula) }
                    )
                }
            }
        }
    }
}
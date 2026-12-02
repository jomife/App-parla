package com.example.aplicacio_parla.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.aplicacio_parla.EstatFrase
import com.example.aplicacio_parla.buscarCategoria
import com.example.aplicacio_parla.model.Arrel
import com.example.aplicacio_parla.ui.CategoriaScreen
import com.example.aplicacio_parla.ui.HomeScreen

@Composable
fun AppNavigation(
    navController: NavHostController,
    arrel: Arrel,
    modifier: Modifier = Modifier
) {
    var estatFrase by remember { mutableStateOf(EstatFrase()) }

    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable("home") {
            HomeScreen(
                paraulesFrase = estatFrase.paraules,
                categories = arrel.categories,
                onCategoriaClick = { categoria ->
                    estatFrase = estatFrase.enEntrarCategoria(categoria)
                    val clau = categoria.id ?: categoria.nom
                    navController.navigate("categoria/$clau")
                },
                onEsborrarParaula = { index ->
                    estatFrase = estatFrase.esborrarParaula(index)
                },
                onEsborrarUltimaParaula = {
                    estatFrase = estatFrase.esborrarUltimaParaula()
                },
                onEsborrarTot = {
                    estatFrase = estatFrase.esborrarTot()
                }
            )
        }

        composable(
            route = "categoria/{clau}",
            arguments = listOf(
                navArgument("clau") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val clau = backStackEntry.arguments?.getString("clau").orEmpty()
            val categoriaActual = buscarCategoria(arrel.categories, clau)

            if (categoriaActual != null) {
                CategoriaScreen(
                    categoria = categoriaActual,
                    paraulesFrase = estatFrase.paraules,
                    onSubcategoriaClick = { subcategoria ->
                        estatFrase = estatFrase.enEntrarCategoria(subcategoria)
                        val novaClau = subcategoria.id ?: subcategoria.nom
                        navController.navigate("categoria/$novaClau")
                    },
                    onParaulaClick = { paraula ->
                        estatFrase = estatFrase.enSeleccionarParaulaFinal(paraula.nom)
                        navController.popBackStack("home", inclusive = false)
                    },
                    onBackClick = {
                        val destiAnteriorEsHome = navController.previousBackStackEntry?.destination?.route == "home"
                        estatFrase = estatFrase.enTornarEnrere(tornantAHome = destiAnteriorEsHome)
                        navController.popBackStack()
                    },
                    onEsborrarParaula = { index ->
                        estatFrase = estatFrase.esborrarParaula(index)
                    },
                    onEsborrarUltimaParaula = {
                        estatFrase = estatFrase.esborrarUltimaParaula()
                    }
                )
            }
        }
    }
}
package com.example.runner.ui.components


import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.runner.data.Obstacle


/**
 * ObstacleComponent dibuja un obstáculo individual.
 *
 * CONCEPTO: Component reusability
 * Este componente se reutiliza para TODOS los obstáculos.
 * Solo cambia su posición y emoji según el tipo.
 *
 * ANALOGÍA: Es como una plantilla para estampas.
 * La plantilla es la misma, pero cada estampa puede tener diferente color/diseño.
 *
 * @param obstacle El obstáculo a dibujar (contiene posición y tipo)
 * @param modifier Modificador de Compose
 */
@Composable
fun ObstacleComponent(
    obstacle: Obstacle,
    modifier: Modifier = Modifier
) {
    /**
     * Column apila elementos verticalmente.
     * Aquí apilamos el emoji y el texto descriptivo.
     *
     * ESTRUCTURA:
     * ┌─────────┐
     * │  emoji  │  ← 🍔 o 🍺 o 💊 o 🚬
     * │  texto  │  ← "Comida Chatarra"
     * └─────────┘
     */
    Column(
        modifier = modifier
            // offset mueve el obstáculo horizontalmente
            // El eje X crece hacia la derecha
            .offset(x = obstacle.x.dp, y = 0.dp)
            .size(
                width = Obstacle.WIDTH.dp,
                height = Obstacle.HEIGHT.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally,  // Centrar contenido
        verticalArrangement = Arrangement.Center
    ) {
        /**
         * Emoji del obstáculo.
         * Cada tipo de obstáculo tiene su emoji único.
         */
        Text(
            text = obstacle.type.emoji,
            fontSize = 50.sp
        )

        /**
         * Nombre del obstáculo en texto pequeño.
         * Ayuda a identificar qué tipo de mal hábito es.
         */
        Text(
            text = obstacle.type.name,
            fontSize = 10.sp
        )
    }
}

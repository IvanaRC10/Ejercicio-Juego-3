package com.example.runner.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * PlayerCharacter dibuja el alumno UTNG (nuestro personaje).
 *
 * DISEÑO:
 * - Emoji: 🧑‍🎓 (estudiante)
 * - Tamaño: 100x100 dp
 * - Posición base: 100dp desde la izquierda, en el suelo
 * - Movimiento: Solo en Y (arriba/abajo al saltar)
 *
 * CONCEPTO: Stateless Composable
 * Este componente NO tiene estado propio.
 * Solo recibe datos (yOffset) y los muestra.
 *
 * VENTAJA: Fácil de testear y reutilizar.
 *
 * @param modifier Modificador de Compose para customización
 * @param yOffset Desplazamiento vertical (negativo = arriba)
 */
@Composable
fun PlayerCharacter(
    modifier: Modifier = Modifier,
    yOffset: Float
) {
    /**
     * Box posiciona el emoji del jugador.
     *
     * EXPLICACIÓN DE OFFSET:
     * - offset(x, y) mueve el componente desde su posición original
     * - 100.dp en X = posición fija desde la izquierda
     * - yOffset.dp en Y = se mueve según el salto
     *
     * EJEMPLO:
     * - yOffset = 0: En el suelo
     * - yOffset = -100: 100dp arriba (saltando)
     * - yOffset = -200: En el punto máximo del salto
     */
    Box(
        modifier = modifier
            .offset(x = 100.dp, y = yOffset.dp)  // Posicionamiento dinámico
            .size(100.dp),  // Tamaño del jugador
        contentAlignment = Alignment.Center  // Centrar el emoji dentro del Box
    ) {
        /**
         * El emoji representa al estudiante de UTNG.
         *
         * PERSONALIZACIÓN: Puedes cambiar el emoji por:
         * - 👨‍🎓 (estudiante hombre)
         * - 👩‍🎓 (estudiante mujer)
         * - 🧑‍💼 (profesional)
         * - O incluso usar una imagen personalizada
         */
        Text(
            text = "🧑‍🎓",
            fontSize = 60.sp  // Tamaño grande para que se vea bien
        )
    }
}

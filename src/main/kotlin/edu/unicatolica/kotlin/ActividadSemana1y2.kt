// ActivityOne.kt
package edu.unicatolica.kotlin

fun main() {
    /*
 Actividad Semana 2: Calculadora de estadísticas de calificaciones

 Enunciado:
 El programa debe solicitar al usuario la cantidad de estudiantes (N) y, a continuación,
 leer la nota de cada uno (valor entre 0.0 y 5.0). Con esta información se debe calcular y mostrar:

 1. El promedio general del grupo.
 2. La cantidad de estudiantes aprobados (nota >= 3.0) y reprobados (nota < 3.0).
 3. La nota más alta y la nota más baja obtenida.
 4. Una clasificación del promedio general según la siguiente escala:
    - Promedio >= 4.5  → "Excelente"
    - Promedio >= 4.0  → "Muy bien"
    - Promedio >= 3.0  → "Aprobado"
    - Promedio < 3.0   → "Reprobado"

 Requisitos:
 - Validar que cada nota ingresada esté en el rango permitido (0.0 a 5.0).
 - Si el usuario ingresa un valor inválido, volver a solicitar la nota.
 - Usar condicionales para la clasificación y bucles para recorrer las notas.
 */
        println("=== Calculadora de Estadísticas de Calificaciones ===")

        // pedir la cantidad de estudiantes
        print("Ingrese la cantidad de estudiantes: ")
        val cantidad = readLine()!!.toInt()

        var suma = 0.0
        var aprobados = 0
        var reprobados = 0
        var notaMax = 0.0
        var notaMin = 5.0

        // leer las notas una por una
        for (i in 1..cantidad) {
            var nota: Double
            while (true) {
                print("Ingrese la nota del estudiante #$i (0.0 - 5.0): ")
                nota = readLine()!!.toDouble()

                if (nota >= 0.0 && nota <= 5.0) {
                    break  // si la nota es válida, salir del bucle
                } else {
                    println("⚠️ Nota inválida. Intente nuevamente.")
                }
            }

            // acumular para el promedio
            suma += nota

            // contar aprobados y reprobados
            if (nota >= 3.0) {
                aprobados++
            } else {
                reprobados++
            }

            // revisar nota máxima y mínima
            if (nota > notaMax) {
                notaMax = nota
            }
            if (nota < notaMin) {
                notaMin = nota
            }
        }

        // calcular promedio
        val promedio = suma / cantidad

        // clasificación
        val clasificacion = if (promedio >= 4.5) {
            "Excelente"
        } else if (promedio >= 4.0) {
            "Muy bien"
        } else if (promedio >= 3.0) {
            "Aprobado"
        } else {
            "Reprobado"
        }

        // ostrar resultados
        println("\n=== Resultados ===")
        println("Promedio general: $promedio")
        println("Estudiantes aprobados: $aprobados")
        println("Estudiantes reprobados: $reprobados")
        println("Nota más alta: $notaMax")
        println("Nota más baja: $notaMin")
        println("Clasificación del promedio: $clasificacion")
    }


}

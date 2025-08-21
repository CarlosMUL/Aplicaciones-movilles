package org.example

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    var nombre: String = "Carlitos"

    println(nombre)
    var apellido: String? = "Munoz"

    apellido = null
    println(apellido)


    //acceso seguro
    var nuevaVariable = apellido?.length
    println(nuevaVariable)

    //acceso Forzado
    //val accesoForzado = apellido!!.length
    //println(accesoForzado)


    //if
    println("IF en numeros")
    var num1: Int = 100
    var num2: Int = 200

    if (num1 > num2) {
        println("el num1 es mayor que el num2")
    } else if (num1 == num2) {
        println("el num1 es iguaL que el num2")
    } else {
        println("el num1 es menor que el num2")
    }


    //WHEN

    var ejemploWhen: Int = 3
    when (ejemploWhen) {
        1 -> println("La Variable ejemploWhen tiene un valor de $ejemploWhen")
        2 -> println("La Variable ejemploWhen tiene un valor de $ejemploWhen")
        3 -> println("La Variable ejemploWhen tiene un valor de $ejemploWhen")
        else -> println("el valor es $ejemploWhen")
    }

    //FOR
    print("%%%%%%%%%%%%%%%%%")
    for (i in 1..5) {
        println("$i")
    }

    println("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$")
    //USANDO SALTOS
    for (i in 1..20 step 2) {
        println("$i")
    }
    println("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$")
    //EXCLUYENDO EL ULTIMO VALOR
    for (i in 1 until 10) {
        println("$i")


    }

    //ORDEN DESCENDENTE
    println("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$")
    for (i in 10 downTo 1 step 3) {
        println("$i")
    }
    println("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$")
    //RECORRER ARRAY LISTA
    val frutas = listOf("manzana","naranja","platano")

    for (fruta in frutas) {
        println(fruta)
    }

    println("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$")

    val numeros = arrayOf(10,20,30,40,50)

    for(i in numeros.indices) {
        println("indice $i:${numeros[i]}")
    }
    println(numeros[4])

    println("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$")
    //WHILE

    var ejemploWhile = 1

    while (ejemploWhile <= 10) {
        println("$ejemploWhile")
        ejemploWhile++

    }

    // DO WHILE

    var ejemploDoWhile = 10
    do {
        println("$ejemploDoWhile")
        ejemploDoWhile++
    }while (ejemploWhile <= 5)


    ("%%%%%%%%SUMA%%%%%%%%%%%%")
    println(suma (1,2))
    ("%%%%%%%%SUMA%%%%%%%%%%%%")
    println(sum2(2,3))
    ("%%%%%%%%SUMA%%%%%%%%%%%%")
    println(sum3(4,5))
    ("%%%%%%%%SUMA%%%%%%%%%%%%")
    println(calcular(7,8,::sum2))
}
//SINTAXIS TRADICIONAL
fun suma(a: Int, b :Int):Int{
    return  a + b
}

//KOTIL ELUGE EL TIPO DE DATO DE RETORNO
fun sum2(a: Int, b: Int) = a + b

//lambda anonima
val sum3 = {a: Int, b: Int -> a + b}

// orden SUPERIOR

fun calcular(a: Int, b: Int, operator:(Int, Int) -> Int):Int {
    return operator(a,b)
}





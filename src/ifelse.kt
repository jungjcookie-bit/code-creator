import kotlin.math.sin

fun main() {
//ifelse

////6
//    val num1 = readln().toInt()
//    val num2 = readln().toInt()
//    if (num1 > num2) print(num1)
//    else if (num1 == num2) print("ekewi ten")
//    else print(num2)

////7
//    val a = readln().toInt()
//    val b = readln().toInt()
//    if (a > b) print(b)
//    else if (a == b) print("ekewi ten")
//    else print(a)

////8
//    val a = readln().toInt()
//    val b = readln().toInt()
//    var min = 1
//    if (a > b) min = 2
//    print("$min indeksli san kishi")

//9
//    val a = readln().toInt()
//    val b = readln().toInt()
//    var min = a
//    var max = b
//    if (a>b) {
//        println("Min: $b")
//        println("Max: $a")
//    } else {
//        println("Min: $a")
//        println("Max: $b")
//    }

//10
//    var a = readln().toInt()
//    var b = readln().toInt()
//    if (a!= b){
//        var max = a
//        if(max < b) max = b
//
//        a = max
//        b = max
//    } else if (a==b){
//        a = 0
//        b = 0
//    }
//    println("a: $a and b : $b")]

//11
//    val a = readln().toInt()
//    val b = readln().toInt()
//    val c = readln().toInt()
//    if (a<b && a<c) println("Наименьшее: $a")
//    else if (a>b && b<c) println("Наименьшее: $b")
//    else if (a>c && b>c) println("Наименьшее: $c")
//    else println("Error")

//12
//    val a = readln().toInt()
//    val b = readln().toInt()
//    val c = readln().toInt()
//    if ((a<b && a>c) or (a<c && a>b)) println("Среднее из них: $a")
//    else if ((b<a && b>c) or (b<c && b>a)) println("Среднее из них: $b")
//    else if ((c<a && c>b) or (c<b && c>a)) println("Среднее из них: $c")
//    else println("Error")

//14
//    val a = readln().toInt()
//    val b = readln().toInt()
//    val c = readln().toInt()
//    var max = a
//    if (a<b) max = b
//    if (a<c) max = c
//
//    var min = b
//    if (b>a) min = a
//    if (b>c) min =c
//    println("Max: $max and Min: $min")

//15
//    val a = readln().toInt()
//    val b = readln().toInt()
//    val c = readln().toInt()
//    var max1 = a
//    var max2 = b
//    //a and c max
//    if (a<c && a>c) max1 = a
//    if (a<c && b<c) max2 = c
//    // b and a max
//    if (a<b && b>c) max1 = b
//    if (a<c && a>c) max2 = a
//    //b and c max
//    if (a<b && b>c) max1 = b
//    if (a<c && b<c) max2 = c
//    //c and a max
//    if (a<c && b<c) max1 = c
//    if (a<c && a>c) max2 = a
//    // c and b max
//    if (a<c && b<c) max1 = c
//    if (a<b && b>c) max2 = b
//
//    println(max1 + max2)
//
//21
//    val a = readln().toInt()
//    val b = readln().toInt()
//    if (a==0 && b==0) println(0)
//    else if (b==0) println(1)
//    else if (a==0) println(2)
//    else println(3)
//
//22
//    val x = readln().toInt()
//    val y = readln().toInt()
//    if (x > 0 && y > 0) println("I - sherek")
//    else if (y > 0 && x < 0) println("II - sherek")
//    else if (x < 0 && y < 0) println("III - sherek")
//    else if (x > 0 && y < 0) println("IV - sherek")
//    else println("Error")

//24
//    val x = readln().toInt()
//    val F = if (x > 0) 2* sin(x.toDouble())
//    else x - 6
//    println(F)

//25
//    val x = readln().toInt()
//    if (x < -2 || x > 2) println(2 * x)
//    else println(-3 * x)

//26
//    val x = readln().toInt()
//    if (x <= 0) println(x * -1)
////    else if (0 < x < 2) println(x**)
//    else if (x >= 2) println(4)

//27
//    val x = readln().toInt()
//    if (x < 0) println("x = 0")
//    else if (x % 2 == 0) println("x = 1")
//    else println("x = -1")

//28
//    var x = readln().toInt()
//    if ((x % 100 != 0 && x % 4 == 0) || (x % 400 == 0)) println("Bul kabisa jili")
//    else println("Kabisa jili emes")

//29
//    var x = readln().toInt()
//    if ((x % 2 == 1) && (x > 0)) println("on taq san")
//    else if (((-1 * x) % 2 == 0) && (x < 0)) println("teris jup san")
//    if ((x % 2 == 0) && (x > 0)) println("on jup san")
//    else if (((-1 * x) % 2 == 1) && (x < 0)) println("teris taq san")
//    else x=0

//30
//    val n = readln().toInt()
//
//    if(n % 2 == 0){
//        if(n > 0 && n < 10){
//
//        } else if(n in 10 .. 99){
//
//        } else if(n in 100 .. 999){
//
//        } else {
//            println("error")
//        }
//
//    } else {
//        if(n > 0 && n < 10){
//
//        } else if(n in 10 .. 99){
//
//        } else if(n in 100 .. 999){
//
//        } else {
//            println("error")
//        }
//
//    }

}
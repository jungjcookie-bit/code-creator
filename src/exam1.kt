fun main() {

//1
/*    var a = readln().toInt()
    var b = readln().toInt()
    var S = Math.abs(a - b)
    print("Расстояние: $S")*/


//2
/*    var n = readln().toInt()
    var s = 1
    if (n < 1) println("Answer: 1")
    else {
        for (i in 1 .. n) {
            s *= i
            println("Answer: $s")
        }
    }*/

//3
/*    print("Введите стартовую сумму: ")
    var s = readln().toInt()
    print("Введите ежемесячное пополнение: ")
    var e = readln().toInt()
    var i = 0
    while (s < 10000000) {
        e += s
        i++
    }
    println("$i months")*/


//4
/*    var num1 = readln().toInt()
    var num2 = readln().toInt()
    var k = Math.abs(num1 - num2)
    if (k < 5) println("Близко")
    else println("Далеко")*/


//5
/*    var a = readln().toInt()
    var b = readln().toInt()
    var k = 1
    if (b == 0 ) println("Result: 1")
    else {
        for (i in 1 .. b) {
            k *= a
        }
    }
    println("Result: $k")*/

//6
/*    var a = readln().toInt()
    var b = readln().toInt()
    while (b > 0) {
        var k = b
        b = a % b
        a = k
    }
    println("${a * b / a}")*/

//7
/*    var n = readln().toInt()
    var N = n
    var a = 0
    var s = ""
    while (n > 0) {
        a = n % 10
        n /= 10
        s += a.toString()
    }
    var S = s.toInt() + N
    if (S % 2 == 0) println("Четное")
    else println("Нечетное")

    println("Answers: $S, $N, $s")*/


//8
/*    var n =readln().toInt()
    var s = 0
    for (i in 1 .. 10) {
        s += n
        println("$n * $i = $s ")
    }*/


//9
/*    var a = readln().toInt()
    var b = readln().toInt()
    var c = readln().toInt()
    var min = a
    var max = a
    if (b < min) min = b
    if (c < min) min = c
    if (b > max) max = b
    if (c > max) max = c
    println("${a + b + c - max - min}")*/

//10
/*    var a = readln().toInt()
    var b = readln().toInt()
    var c = readln().toInt()
    var i = when (c) {
        1 -> a + b
        2 -> a - b
        3 -> a * b
        else -> a / b
    }
    println("Answer: $i")*/

}
import java.util.Scanner
import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sqrt

fun main() {
//WHILE

//1
    /*    val qwerty = Scanner(System.`in`)
        var a = qwerty.nextInt()
        val b = readln().toInt()
        val A = a
        while(a >= b){
            a -= b

        }
        println("$A % $b = $a")*/

//2
    /*    val value = Scanner(System.`in`)
        var a = value.nextInt()
        val b = readln().toInt()
        var c = 0
        var A = a
        while (a > b) {
            a -= b
            c++
        }
        print("Целое: $c , остаток: $a")*/

//3
    /*    val value = Scanner(System.`in`)
    var n = value.nextInt()
    val k = readln().toInt()
    var s = 0
    var A = n
    while (n > k) {
        n -= k
        s++
    }
    print("Целое: $s , остаток: $n")*/

//4
    /*
    var n = readln().toInt()
//    while (n > 3) {
//        n /= 3
//    }
//    if (n == 3) print("True")
//    else print("False")
    var s = 1
    while (n > s) {
        s *= 3
    }
    if (n == s) print("True")
    else print("False")
*/

//5
    /*    var n = readln().toInt()
    var k = 0
    while (n > 2) {
        n /= 2
        k++
    }
    if (n == 2 )print("2nin ${k + 1} darejesi")
    else print("2nin darejesi emes")*/

//6
    /*    var n = readln().toInt()
    var k = 1
    while (n > 4) {
        k *= n
        n -= 2
    }
    print(k)*/

//7
    /*    var n = readln().toInt()
    var k = 1
    while (k * k <= n) {
        k++
    }
    print(k)*/

//8
    /*    var n = readln().toInt()
    var k = 1
    while (k * k <= n) {
        k++
    }
    print(k - 1)*/

//9
    /*    var n = readln().toInt()
    var k = 0
    var i = 1
    while (i <= n) {
        i *= 3
        k++
    }
    print(k)*/

//10
    /*
    var n = readln().toInt()
    var k = 0
    var i = 1
    while (true) {
        i *= 3
        if(i < n) {
            k++
        } else {
           break
        }
    }
    print(k)
*/

//11
    /*    val n = readln().toInt()
    var sum = 0
    var k = 1

    while (sum < n){
        k++
        sum += k
    }
    print(k) */

//12
    /*    val n = readln().toInt()
    var sum = 0
    var k = 1

    while (sum < n){
        sum += k
        k++
    }
    print(k)*/

//13
    /*    val n = readln().toInt()
    var sum = 0.0
    var k = 1.0
    while (sum < n){
        k++
        sum += 1 / k
    }
    print(k)*/

//14
    /*    val n = readln().toInt()
    var sum = 0.0
    var k = 1.0
    while (sum < n){
        sum += 1 / k
        k++
    }
    print(k)*/

//15
    /*    var p = readln().toDouble()
    var S = 1000.0
    var m = 0
    while (S < 1100){
        S += p * 10 // s * p / 100
        m++
    }
    print("month: $m")*/

    /*    var p = readln().toDouble()
    var s = readln().toDouble()
    var S = s
    var m = 0
    while (S < 1000){
        S += s * p / 100
        m++
    }
    print("month: $m")*/


//16
    /*    var p = readln().toDouble()
    var j = readln().toDouble()
    var day = 0
    var s = 0.0
    while (j < 10) {
        s += j * p / 100
        day++
    }
    print(day)*/

//17
    /*var s = readln()  //1234
    var l = s.length - 1
    var n = s.toInt()
    var ans = 0
    while (n > 0){
        val last = n % 10
        ans += last * 10.0.pow(l).toInt()
        println("$ans, $l")

        n /= 10
        l--
    }*/
    //storage array string = ""
    /*var result = ""
    while (n > 0) {
        val last = n % 10
        result += last
        n /= 10
    }*/

//18
    /*    var n = readln().toInt()
    var sum = 0
    while (n > 0) {
        var last = n % 10
        sum += last
        n /= 10
    }
    print(sum)*/

//19
    /*    var n = readln()
    var l = n.length - 1
    var N = n.toInt()
    var result = 0
    while (N > 0) {
        var last = N % 10
        result += last * 10.0.pow(l).toInt()
        N /= 10
        l--
    }
    print(result)*/

//20
    /*    var n = readln().toInt()
    var s = 0
    var sum = 0
    while (n > 0) {
        s = n % 10
        n /= 10
        if (s == 2) sum++
    }
    print("В тексте есть $sum двоек")*/

//21
    /*    var n = readln().toInt()
    var s = 0
    var sum = 0
    while (n > 0) {
        s = n % 10
        n /= 10
        if (s % 2 == 1) sum++
    }
    print("В тексте есть $sum нечетных чисел")*/

//22
    /*    val n = readln().toInt() //13
    val m = sqrt(n.toDouble()).toInt() + 1 //5
    var i = 2
    while (i < m) { //i = m
        println(i)
        if (n % i == 0) {
            break
        }
        i++
    }

    if(i == m) println("True")
    else print("false")*/

//23
//    var a = readln().toInt()
//    var b = readln().toInt()

    //Evklid algoritmi
    /*    while (a > 0){
        val t = a //8
        a = b % a //24 % 8 = 0
        b = t

        println("$a, $b")
    }
    println(b)*/

    /*    while (b > 0){
        val t = b //8
        b = a % b //24 % 8 = 0
        a = t

        println("$a, $b")
    }
    println(a)*/


    /*var max = a
    var min = b
    if(max < b) {
        max = b
        min = a
    }
    if(max % min == 0){ //(36;6) = 6 (144; 12) = 12
        println(min)
    } else {
        var i = 2
        var ans = 0
        var cikl = 0
        while (i <= min){
            if(max % i == 0 && min % i == 0){
                ans = i
            }
            cikl++
            i++
        }
        println(ans)
        println("$cikl aylandi")
    }*/


//24
    /*    var n = readln().toInt()
    var f1 = 1
    var f2 = 1
    var f = f1 + f2
    while (f < n) {
        f1 = f2
        f2 = f
        f = f1 +f2
    }
    if (f == n) println("F san")
    else println("F san emes")*/

//25
    /*    var n = readln().toInt()
    var f1 = 1
    var f2 = 1
    var f = f1 + f2
    while (f <= n) {
        f1 = f2
        f2 = f
        f = f1 +f2
    }
    print(f)*/

//26
    /*  var n = readln().toInt()
    var f1 = 1
    var f2 = 1
    var f = f1 + f2
    while (f <= n) {
        f1 = f2
        f2 = f
        f = f1 +f2


    }

    println("$f1 $f")*/

//27
    /*    val n = readln().toInt()
    var f1 = 1
    var f2 = 1
    var f = f1 + f2
    var m = 3
    while (n > f) {
        f1 = f2
        f2 = f
        f = f1 + f2
        m++
    }
    if (f==n) println("$m index")
    else println("False")*/


//28
    /*    var aPrev = 2.0

    val e = readln().toDouble()
    var k = 1
    while (true){
        val a = 2 + 1 / aPrev
        k++
        if(abs(a - aPrev) < e){
           println("$a, $aPrev, $k")
           break
        }
        aPrev = a
    }*/



//29
/*    println("e = ")
    val e = readln().toInt()
    var a1 = 1
    var a2 = 2
    var k = 1
    var a3 = 0

    while (true) {
        val a = a2 + 2 * a1
        if ((a - a1) < e) {
            a3 = a
            break
        }
        a1 = a2
        a2 = a
        k++
    }
    println("k = $k, $a1, $a3")*/

//30
/*    println("a = ")
    var a = readln().toInt()
    println("b = ")
    var b = readln().toInt()
    println("c = ")
    val c = readln().toInt()

    var counter1 = 0
    var counter2 = 0

    while (a >= c) {
        a -= c
        counter1++
    }
    while (b >= c) {
        b -= c
        counter2++
    }
    var ans = 0

    for (i in 1 .. counter1) {
        ans += counter2
    }
    println(ans)*/


}
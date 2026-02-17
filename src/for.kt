import kotlin.concurrent.fixedRateTimer
import kotlin.math.pow

fun main() {
//for

//    val k = readln().toInt()
//    val n = readln().toInt()
//    for (i in 1 ..< n){
//        println(k)
//
//        println("i = $i")
//    }
//
//    for(i in 10 downTo 1){
//        println(i)
//    }
////////////////////////////////////////////////////////////////////////

//1
//    val k = readln().toInt()
//    val n = readln().toInt()
//    for (i in 1 .. n) {
//        println(k)
//    }

//2
//    val a = readln().toInt()
//    val b = readln().toInt()
//    for (i in a  .. b){
//        println(i)
//    }

//3
//    val a = readln().toInt()
//    val b = readln().toInt()
//    for (i in b  downTo  a){
//        println(i)
//    }

//4
//    val a = readln().toInt()
//    val b = readln().toInt()
//    for (i in 1 .. b){
//        print/
//    }

//5
//    val a = readln().toInt()
//    for (i in 1 .. 10){
//        println(i * a / 10.0 )
//    }

//6
//    val a = readln().toInt()
//    for (i in 12 .. 20 step 2){
//        println(i * a / 10.0 )
//    }

//7
//    val a = readln().toInt()
//    val b = readln().toInt()
//    var s = 0
//    for (i in a .. b) {
//        s += i
//
//    }
//    print(s)

//8
//    val a = readln().toInt()
//    val b = readln().toInt()
//    var s = 0
//    for (i in a .. b) {
//        s *= i
//
//    }
//    print(s)

//9
//    val a = readln().toInt()
//    val b = readln().toInt()
//    var s = 0
//    for (i in a .. b) {
//        s += i * i
//
//    }
//    print(s)

//10
//    val n = readln().toInt()
//    var sum = 0.0
//    for (i in 1 .. n) {
//        sum += 1.0 / i
//    }
//    println(sum)

//11\
//    val n = readln().toInt()
//    var sum = 0.0
//    for (i in 0  .. n) {
//        sum += Math.pow(n + i, 2)
//    }
//    println(sum)

//12
//    val n = readln().toInt()
//    var sum = 0.0
//    var sumx = 1.0
//    for (i in 1 .. n) {
//        sum = i/10.0 +1
//        sumx *= sum
//    }
//    println(sumx)

//13
//    val n = readln().toInt()
//    var sum = 0.0
//    var sumx = 1.0
//    for (i in 1 .. n) {
//        sum = i/10.0 +1
//        sumx += sum* Math.pow(-1.0 , i.toDouble())
//    }
//    println(sumx)

//14
//    val n = readln().toInt()
//    var sum = 0
//    for (i in 1 .. 2 * n - 1 step 2) {
//        sum += i
//        println("sum = $sum, i = $i")
//
//    }
//    println(sum)

//15
//    val a = readln().toDouble()
//    val n = readln().toInt()
//    var sum = 1.0
//    for (i in 1..n) {
//        sum *= a
//    }
//    println(sum)

//16
//    val a = readln().toDouble()
//    val n = readln().toInt()
//    var p = 1.0
//    for (i in 1 .. n){
//        p *= a
//    }
//    println("$a nin $n darejesi = $p")

//17
//    val a = readln().toDouble()
//    val n = readln().toInt()
//    var sum = 1
//    var p = 1
//    for (i in 1 .. n){
//        p += i
//        sum += p
//    }
//    print(sum)

//18
//    val a = readln().toInt()
//    val n = readln().toInt()
//    var s = 1
//    var sum = 0.0
//    for (i in 1 .. n){
//        s += a
//        sum *= s * Math.pow(-1.0, i.toDouble())
//    }
//    println(sum)

//19
//    val n = readln().toInt()
//    var s = 1
//    for (i in 1 .. n) {
//        s *= i
//
//    }
//    println(s)

//20
//    val n = readln().toInt()
//    var s = 1
//    var plus = 0
//    for (i in 1 .. n) {
//        s *= i
//        plus += s
//        println(plus)
//    }

//21
//    val n = readln().toInt()
//    var s = 1
//    var plus = 0.0
//    for (i in 1 .. n) {
//        s *= i
//        plus += 1.0/s
//        println(plus)
//    }

//22
//    val x = readln().toDouble()
//    val n = readln().toInt()
//    var s = 1.0
//    var f = 1.0
//    var plus = 1.0
//    for (i in 1 .. n) {
//        s *= x
//        f *= i
//        plus += s / f
//    }
//    println(plus)

//23
//    val x = readln().toDouble()
//    val n = readln().toInt()
//    var s = 0.0
//    var f = 1.0
//    var p = 1.0
//    var checker = 1
//    for (i in 1 .. n) {
//        p *= x
//        f *= i
//        if(i % 2 == 1){
//            s += p * checker / f
//            checker *= -1
//        }
//    }
//    println(s)

//24
//    val x = readln().toDouble()
//    val n = readln().toInt()
//    var s = 0.0
//    var f = 1.0
//    var p = 1.0
//    var checker = 1
//    for (i in 1 .. n) {
//        p *= x
//        f *= i
//        if(i % 2 == 0){
//            s += p * checker / f
//            checker *= -1
//        }
//    }
//    println(s)

//25
//    val n = readln().toInt()
//    val x = readln().toInt()
//    var s = 0.0
//    for (i in 1..n) {
//        s += Math.pow(-1.0, i-1.toDouble()) * Math.pow(x.toDouble(), i.toDouble()) / i
//    }
//    println(s)

//26
//    val n = readln().toInt()
//    val x = readln().toInt()
//    var s = 0.0
//    var f = 1.0
//    var p = 1.0
//    var checker = 1
//    for (i in 1..n) {
//        s += Math.pow(-1.0, i-1.toDouble()) * Math.pow(x.toDouble(), i.toDouble()) / i
//        if(i % 2 == 1){
//            s += p * checker / f
//            checker *= -1
//        }
//    }
//    println(s)

//29
//    var a = readln().toDouble()
//    var b = readln().toDouble()
//    var n = readln().toInt()
//    var y = 0
//    val p = (b - a) / n
//    for(i in 1 .. n){
//        println(a + i * p) }

//30
//    var a = readln().toDouble()
//    var b = readln().toDouble()
//    var n = readln().toInt()
//    val p = (b - a) / n
//    var s = a
//    for (i in 1..n) {
//        s += p
//        println(1 - Math.sin(s))
//    }

//31
//    var a = 2.0
//    val n = readln().toInt()
//    for (i in 0 .. n){
//        a = 2.0 + 1/a
//        println(a)
//    }

//32
//    var a = 1.0
//    val n = readln().toInt()
//    for (i in 1..n) {
//        a = (a + 1.0 )/ i
//        println(a)
//    }

//33
//    var f1 = 1
//    var f2 = 1
//    val n = readln().toInt()
//    for (i in 3 .. n){
//        var f = f1 + f2
//        f1 = f2
//        f2 = f
//        println(f)
//    }

//34
//    var n = readln().toInt()
//    var a1 = 1.0
//    var a2 = 2.0
//    for (k in 3..n){
//        var a = a2 + 2 * a1
//        a1 = a2
//        a2 = a
//        println(a)
//     }

//35
//    var n = readln().toInt()
//    var a1 = 1.0
//    var a2 = 2.0
//    var a3 = 3.0
//    for (k in 4..n){
//        var a = a1 + a2 - 2 * a3
//        a1 = a2
//        a2 = a3
//        a3 = a
//        println(a)
//     }

//36
//    var n = readln().toInt()
//    var k = readln().toInt()
//    var s = 0
//    var p = 1
//    for (i in  1.. n) {
//        for(j in 1..k){
//            p *= i
//        }
//        println("p = $p")
//        s += p
//        p = 1
//        println(s)
//    }

//37
//    var n1 = readln().toInt()
//    var s = 0
//    for (i in 1 .. n1){
//            var p = 1
//        for (k in 1 .. i){
//            p *= i
//        }
//        s += p
//        println(s)
//    }

//38
//    var n = readln().toInt()
//    var m = n
//    var s = 0
//
//    for (i in 1 ..n) {
//        var k = 0
//        for (j in 1 .. m) {
//            k *= i
//        }
//        m--
//        s += k
//    }
//    println(s)

//39
//    var a = readln().toInt()
//    var b = readln().toInt()
//    for (i in a .. b ){
//        for (k in 1 .. i){
//            print(i)
//        }
//    }


//40
//    var a = readln().toInt()
//    var b = readln().toInt()
//    for (i in a .. b ){
//        for (k in a .. i){
//            print(i )
//        }
//
//    }


}
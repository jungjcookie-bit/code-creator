import java.awt.Image
import java.nio.IntBuffer
import java.time.Year
import java.util.Scanner
import kotlin.concurrent.fixedRateTimer
import kotlin.math.abs
import kotlin.math.atan

fun main() {
//ARRAY

    val input = Scanner(System.`in`)

//1
    /*    var n = input.nextInt()
    var array = IntArray(n)
    array[0] = 1
    print("${array[0]}  ")
    for (i in 1 .. n - 1) {
        array[i] = array[i - 1] + 2
        print("${array[i]}  ")
    }*/

//2
    /*    var n = input.nextInt()
    var array = IntArray(n)
    array[0] = 2
    print("${array[0]}  ")
    for (i in 1 .. n - 1) {
        array[i] = array[i - 1] * 2
        print("${array[i]}  ")
    }*/

//3
    /*        print("Enter N num: ")
        var n = input.nextInt()

        print("Enter D num: ")
        var D = input.nextInt()


        var array = IntArray(n)


        array[0] = input.nextInt()
        print("${array[0]}  ")
        for (i in 1 until n) {
            array[i] = array[i - 1] + D
            print("${array[i]}  ")
        }*/

//4
    /*    var n = input.nextInt()
        var a = input.nextInt()
        var d = input.nextInt()
        var c = 1
        var array = IntArray(n)
        array[0] = a
        for (i in 1 until n) {
            array[i] = a * Math.pow(d.toDouble(), c.toDouble()).toInt()
            c++
            print("${array[i]} ")
        }*/

//5
    /*    val k = readln().toInt()
        val fibo = IntArray(k)
        fibo[0] = 1
        fibo[1] = 1
        for (i in 2 until k) {
            fibo[i] = fibo[i - 1] + fibo[i - 2]

            print("${fibo[i]} \n")
        }
        print("fibo1: ${fibo[0]} fibo2: ${fibo[1]}")*/


//6
    /*    var n = input.nextInt()
        var array = IntArray(n)
        array[0] = input.nextInt()
        array[1] = input.nextInt()
        print("${array[0]} ${array[1]}")
        var sum = array[0] + array[1]
        for (i in 2 until n) {
            array[i] = sum
            sum += array[i]
            print("${array[i]}")
        }*/


//7
    /*    var n = input.nextInt()
        var array = IntArray(n)
        repeat(n) {
            array[it] = input.nextInt()
        }
        for (i in n - 1 downTo 0) {
            print("${array[i]}")
        }
    ///////ВТОРОЙ СПОСОБ ЭТОЙ ЗАДАЧИ///////////////////
        n -= 1
        while (n >= 0) {
            print("${array[n]}")
            n--
        }*/


//8
    /*    var n = input.nextInt()
        var array = IntArray(n)
        var count = 0
        repeat(n) {
            var x = input.nextInt()
            if (x % 2 == 1) {
                count++
            }
        }
        println("Количество нечетных чисел: $count")*/

//9
    /*    var n = input.nextInt()
        var array = IntArray(n)
        var count = 0
        repeat(n) {
            var x = input.nextInt()
            if (x % 2 == 0) {
                count++
            }
        }
        println("Количество четных чисел: $count")*/

//10
    /*    var n = input.nextInt()
        var array = IntArray(n)
        repeat(n) {
            array[it] = input.nextInt()
            if (it % 2 == 0) {
                println("${array[it]}")
            }
        }*/

//11
    /*    var n = input.nextInt()
        var k = input.nextInt()
        var array = IntArray(n)

        repeat(n) {
            var a = input.nextInt()
            array[it] = a
        }
        var index = k
        if (index< n) {
            index += k
            println("${array[index]} ")
        }*/

//12
    /*    var n = input.nextInt()
        var array = IntArray(n)
        repeat(n ) {
            var a = input.nextInt()
            array[it] = a
        }
        var index = 0
        for (i in index until n step 2) {

            println("${array[i]}")
        }*/


//13
    /*    var n = input.nextInt()
        var array = IntArray(n)
        repeat(n ) {
            var a = input.nextInt()
            array[it] = a
        }
        var index = 1
        for (i in index until n step 2) {

            println("${array[i]}")
        }*/


//14
    /*    var n = input.nextInt()
        var array = IntArray(n)

        repeat(n){
            var x = input.nextInt()
            array[it] = x
        }

        for (i in 0 .. n - 1 step 2)
            print("${array[i]} ")

        for (i in 1 until n - 1 step 2)
            print("${array[i]} ")*/

//15
    /*    var n = input.nextInt()
        var array = IntArray(n)

        repeat(n) {
            var x = input.nextInt()
            array[it] = x
        }

        for (i in 0 .. n - 1 step 2) {
            print("${array[i]}")
        }
        for (i in n-1 downTo 1 step 2) {
            print("${array[i]} ")
        }*/

//16
    /*    var n = input.nextInt()
        var array = IntArray(n)
        repeat(n) {
            var x = input.nextInt()
            array[it] = x
        }
        for (i in 1 .. (n + 1) / 2) {
            print("${array[i]}")

        if (n - i - 1 !=  i) {
            print("${array[n - i - 1]}")
        }
        }
        */

//17
    /*
        var n = input.nextInt()
        var array = IntArray(n)

        repeat(n) {
            var x = input.nextInt()
            array[it] = x
        }
        for (i in 0..<(n) / 2 step 2) {
            print("${array[i]} ${array[i + 1]} ")
            if (n - i - 1 != i) print("${n - i - 1} ")
            if (n - i - 1 != i - 1) print("${n - i - 2} ")
        }
    */


//18
    /*    var array = IntArray(10){input.nextInt()}

        var checker = false
        var ans = 0
        for(i in 0 until 9){
            if(array[9] > array[i]) {
                ans = array[i]
                checker = true; break
            }
        }
        if(checker) {
            println(ans)
        } else println(0)*/


//19
    /*
        var n = input.nextInt()
        var array = IntArray(n) {input.nextInt()}
        var index = 0
        for (i in 0 until n - 1) {
            if (array[i] >array[n - 1] && array[i] > array[0] ) index = 1
        }
        println(index)
    */

//20
    /*    var n = input.nextInt()
        val a = IntArray(n) {input.nextInt()}
        var k = readln().toInt()
        var l = readln().toInt()
        var sum = 0
        for (i in 0 ..< n) {
            if (k <= i && l >= i) {
                sum += a[i]
            }
            print("sum: $sum ")
        }*/


//21
    /*
        var n = input.nextInt()
        val a = IntArray(n) {input.nextInt()}
        var k = readln().toInt()
        var l = readln().toInt()3
    1 2 3 4 5
        var sum = 0
        for (i in 0 until n) {
            sum += a[i]
            if (k <= i && l >= i) {
                 sum -= a[i]
            }
        }
        println("sum: $sum ")
    */


//23
    /*    var n = input.nextInt()
        val a = IntArray(n) {input.nextInt()}
        var k = readln().toInt()
        var l = readln().toInt()
        var sum = 0
        var s = 0
        for (i in 0 until n) {
            sum += a[i]
            if (k <= i && l >= i) {
                sum -= a[i]
            }
        }

        println(sum)*/


//24 //2 5 8 11 14
    /*    var n = input.nextInt()
        var array = IntArray(n){input.nextInt()}
        var k = array[1] - array[0]
        var bool = true
        for (i in 1 until n - 1) {
            if (array[i] + k != array[i + 1]) {
                bool = false
                break
            }
        }
        if (bool) println(k)
        else println(0)*/


//25
    /*    val n = input.nextInt()
        val array = IntArray(n) {input.nextInt()}
        val k = array[1] - array[0]
        var bool = true
        for (i in 1 until n-1) {
            if (array[i +1] / array[i] != array[i + 2] / array[i ]) {
                bool = false
                break
            }
        }
        if (bool) print(k)
        else print(0)*/


//26
    /*    val n = input.nextInt()
        val array = IntArray(n) {input.nextInt()}
        var ans = 0
        for (i in 1 until n) {
            if (array[i] % 2 == array[i - 1] % 2){
                ans = i
                break
            }

        }

        println(ans)*/


//27
    /*    val n = input.nextInt()
        val array = IntArray(n) {input.nextInt()}
        var ans = 0
        for (i in 1 until n) {
            if (array[i] > 0 && array[i - 1] < 0 ||
                array[i] < 0 && array[i - 1] > 0) {
                ans = i
                break
            }
        }
        print(ans)*/


//28
    /* var n = input.nextInt()
        var array = IntArray(n) {input.nextInt()}
        var min = Int.MAX_VALUE

        for (i in 0 until n step 2) {
            if (min > array[i]) min = array[i]
        }
        print(min)*/


//29
    /*    var n = input.nextInt()
        var array = IntArray(n) {input.nextInt()}
        var min = Int.MAX_VALUE

        for (i in 1 until n step 2) {
            if (min > array[i]) min = array[i]
        }
        print(min)*/


//30
    /*    var n = input.nextInt()
        var array = IntArray(n) {input.nextInt()}
        var count = 0

        for (i in 0 until n - 1) {
            if (array[i] > array[i + 1]){
                count++
                print("${array[i]} ")
            }
        }
        println("\nCount: $count")*/


//31
    /*    var n = input.nextInt()
        var array = IntArray(n) {input.nextInt()}
        var count = 0
        for (i in 1 until n ) {
            if (array[i] > array[i - 1]) {
                count++
                print("${array[i]} ")
            }
        }
        println("\nCount: $count")*/


//32
    /*    var n = input.nextInt()
        var array = IntArray(n) {input.nextInt()}
        for (i in 0 until n - 1) {
            if (array[i +1] > array[i] && array[i] < array[i - 1]) {
                print("Localmax$i \n")
            }
        }*/


//33
    /*    var n = input.nextInt()
        var array = IntArray(n) {input.nextInt()}
        for (i in 0 until n - 1) {
            if (array[i +1] < array[i] && array[i] > array[i - 1]) {
                print("Local max: $i \n")
            }
        }*/


//34
    /*    var n = input.nextInt()
        var array = IntArray(n) {input.nextInt()}
        var max = Int.MIN_VALUE

        for (i in 0 until n - 1) {
            if (array[i + 1] > array[i] && array[i] < array[i - 1]) {
                if (array[i] > max) {
                    max = array[i]
                }
            }
        }
        println("Max num in local min nums: $max")*/


//35
    /*    var n = input.nextInt()
        var array = IntArray(n) {input.nextInt()}
        var min = Int.MAX_VALUE

        for (i in 0 until n - 1) {
            if (array[i + 1] < array[i] && array[i] > array[i - 1]) {
                if (array[i] > min) {
                    min = array[i]
                }
            }
        }
        println("Max num in local min nums: $min")*/


//36
    /*    var n = input.nextInt()
        var a = IntArray(n) {input.nextInt()}
        var max = Int.MIN_VALUE

        for (i in 1 until n - 1) {
            if (a[i] > a [i + 1] && a[i] > a[i - 1] || a[i] < a[i + 1] && a[i] < a[i - 1]){
                max = a[i]
            }
        }
        if (max == Int.MIN_VALUE)
            max = 0
        }
        println(max)*/


//37
    /*    var n = input.nextInt()
        var array = IntArray(n) { input.nextInt() }
        //15: (8 9) (0 4 6 7 9) (0 7) 6 5 ( 3 4 6 8 9)
        //5: 9 8 7 6 5
        var otv = 0

        var checker = false
        for (i in 0 until n - 1) {
            if (array[i] < array[i + 1]) {
                checker = true
            } else {
                if(checker){
                    otv++
                    checker = false
                }
            }
        }

        if(checker){
            otv++
        }

        println(otv)*/

//38
    /*    var n = input.nextInt()
        var array = IntArray(n) {input.nextInt()}
        var counter = 0
        var ans = 0
        for (i in 0 until n - 1) {
            if (array[i] > array[i + 1]) {
                counter++
            } else {
                if (counter > 0) {
                    ans++
                    counter = 0
                }
            }
        }
        if (counter > 0) {
            ans++
        }
        println(ans)*/


//39
    /*    var n = input.nextInt()
        var array = IntArray(n) {input.nextInt()}
        var counter1 = 0
        var ans1 = 0
        var counter2 = 0
        var ans2 = 0
        for (i in 0 until n - 1) {
            if (array[i] < array[i + 1]) {
                counter1++
            } else {
                ans1++
                counter1 = 0
            }

            if (array[i] > array[i + 1]) {
                counter2++
            } else {
                ans2++
                counter2 = 0
            }
        }
        if (counter1 > 0) {
            ans1++
        }

        if (counter2 > 0) {
            ans2++
        }
        println("Answer 1: $ans1\nAnswer 2: $ans2")*/


//40
    /*    var n = input.nextInt()
        var array = IntArray(n) {input.nextInt()}
        var k = input.nextInt()
        var min = abs(k - array[0])
        var index = 0
        for (i in 1 until n) {
            val l = abs(k - array[i])
            if (l < min) {
                min = l
                index = i
            }
        }
        println("${array[index]}, araligi: $min")*/


//41
    /*    var n = input.nextInt()
        var a = IntArray(n) {input.nextInt()}
        var r1 = 0
        var r2 = 0
        var l = 0
        for (i in 0 until n - 1) {
            if (a[i - 1] < a[i]) {
                r1 = a[i - 1]
                r2 = a[i]
            }
        }
        println("1: $r1, 2: $r2")*/


//42
    /*    var n = input.nextInt()
        var array = IntArray(n) {input.nextInt()}
        val r = input.nextInt()
        var ans = 0
        var lenght = Int.MAX_VALUE

        for (i in 0 until n) {
            var k = abs(array[i] - r)
            if (k < lenght) {
                lenght = k
                ans = array[i]
            }
        }
        println("Answer: $ans, min lenght: $lenght")*/


//43
    /*    var n = input.nextInt()
        var array = IntArray(n) {input.nextInt()}
        var counter = 1
        var last = array[0]
        print(last )
        for (i in 0 until n) {
            if (array[i] != last) {
                counter++
                last = array[i]
                print(last )
            }
        }
        print("\n$counter")*/


//44
    // 66 66 55 55 44 44
    /*    var n = input.nextInt()
        var a = IntArray(n) {input.nextInt()}
        for (i in 0 until n - 1) {
            for (j in i + 1 until n) {
                println("$i $j")
                break
            }
        }
        print("\nThe end")*/


//45
    /*    var n = input.nextInt()
        var array = IntArray(n) {input.nextInt()}
        var min = Int.MAX_VALUE
        for (i in 0 until n) {
            var minus = abs(min - array[0])
            if (array[i] > array[i + 1] && array[i - 1] < array[i]) {
                min = array[i]
            }

        }

        println(min)*/


//46
    /*    var n = input.nextInt()
        var a = IntArray(n) {input.nextInt()}
        var r = readln().toInt()
        var t1 = 0
        var t2 = 0
        var i = 1
        var min = Int.MAX_VALUE
        while (i < n - 1) {
            for (j in i + 1 until n ) {
                i++
                var c = a[j - 1] + a[j]
                var x = abs(c - r)
                if (min > x) {
                    t1 = a[j - 1]
                    t2 = a[j]
                    min = x
                }
            }
        }
        println("$t1 and $t2")*/


//48
    /*    var n = input.nextInt()
        var a = IntArray(n) {input.nextInt()}
        var max = Int.MIN_VALUE
        var index = -1
        for (i in 0 until n - 1) {
            var counter = 1
            for (j in i + 1 until n) {
                if (a[i] == a[j]) {
                    counter++
                }
            }
            if (counter > max) {
                max = counter
                index  = 1
            }
        }
        println("$max, ${a[index]}")*/


//49
    /*
       var Array = intArrayOf(1, 2, 3, 4, 5)
       var index = 0
       for (i in 0 until Array.size) {
           if ( Array[i] < 0 || Array[i] > Array. size) {
               index = i
               break
           }
           for (k in i+1 until Array. size) {
               if (Array[i] == Array[k]) {
                   index = k
                   break
               }
           }
           }
           println(index)
       */


//50
    /*
        var a = intArrayOf(1, 6, 2, 1, 8, 4)
        var counter = 0
        for (i in 1 until a.size - 1) {
            if (a[i] > a[i + 1]) {
                counter++
            }
        }
        println(counter)
        */


//51
    /*    var n = input.nextInt()
        var a = IntArray(n) {input.nextInt()}
        var b = IntArray(n) {input.nextInt()}
        for (i in 0 until n) {
            var temp = a[i]
            a[i] = b[i]
            b[i] = temp
        }
        for (i in a) {
            print("$i ")
        }
        for (i in b) {
            print("$i ")
        }*/


//52
    /*    var n = input.nextInt()
        var a = IntArray(n) {input.nextInt()}
        var b = FloatArray(n)
        for (i in 0 until n) {
            if (a[i] < 5) {
                b[i] = a[i] * 2f
            } else {
                b[i] = a[i] / 2f
            }
        }
        for(i in b){
            print("$i ")
        }*/

//a - 1 2 3 4 5
//b - 2 1 3 5 4

//53
    /*    var n = input.nextInt()
        var a = IntArray(n) {input.nextInt()}
        var b = IntArray(n) {input.nextInt()}
        var c = IntArray(n)
        for (i in 0 until n) {
            var max = a[i]
            if (b[i] > max) max = b[i]
            c[i] = max
        }
        for (i in c) {
            print("$i ")
        }*/

//54
    /*    var n = input.nextInt()
        var a = FloatArray(n)
        var m = 0
        for(i in 0 until n){
            val x = input.nextFloat()
            a[i] = x

            if(x % 2 == 0f){
                m++
            }

        }
        var b = FloatArray(m)
        var j = 0
        for (i in 0 until n) {
            if (a[i] % 2 == 0f) {
                b[j] = a[i]
                j++
            }
        }
        for (i in b) {
            print("$i ")
        }*/


//55
    /*    var n = input.nextInt()
        var a = FloatArray(n)
        var m = 0
        for(i in 0 until n){
            val x = input.nextFloat()
            a[i] = x

            if(x % 2 == 1f){
                m++
            }

        }
        var b = FloatArray(m)
        var j = 0
        for (i in 0 until n) {
            if (a[i] % 2 == 1f) {
                b[j] = a[i]
                j++
            }
        }
        for (i in b) {
            print("$i ")
        }*/


//56
    /*    var n = input.nextInt()
        var a = FloatArray(n)
        var m = 0
        for(i in 0 until n step 3) {
            val x = input.nextFloat()
            a[i] = x

            if(a[i] >= 15){
                m++
            }
        }
        var b = FloatArray(m)
        var j = 0
        for (i in 0 until n) {
            if (a[i] % 2 == 1f) {
                b[j] = a[i]
                j++
            }
        }
        for (i in b) {
            print("$i ")
        }*/


//57
    /*var n = input.nextInt()
    var a = IntArray(n) {input.nextInt()}
    var ch = IntArray(n) // 1 2 3 4 5 6  1 3 5 2 4 6

    var j = 0
    for (i in 0 until n step 2) { //0 2 4 6  0 1 2
        ch[j] = a[i]
        j++
    }

    for (i in 1 until n step 2) {
        ch[j] = a[i]
        j++
    }
    for (i in ch) {
        print("$i ")
    }*/


//58
    /*
        var n = input.nextInt()
        var a = IntArray(n) {input.nextInt()}
        var b = IntArray(n)
        b[0] = a[0]
        var sum = b[0]
        for (i in 1 until n) {
            b[i] = sum + a[i]
            sum += b[i]
        }
        for (i in b) {
            print("$i ")
        }
    */


//59
    /*    var n = input.nextInt()
        var a = IntArray(n) {input.nextInt()}
        var b = DoubleArray(n)
        b[0] = a[0] + 0.0
        var t = 1.0
        var sum = b[0] / t
        for (i in 1 until n) {
            t++
            b[i] = (sum + a[i]) / t
            sum += b[i]
        }
        for (i in a) {
            print("$i ")
        }
        println()
        for (i in b) {
            print("$i ")
        }*/


//60
    /*    var n = input.nextInt()
        var a = IntArray(n) {input.nextInt()} //1 5 9 3  18 17 12 3
        var b = IntArray(n)
        var sum = 0
        for (i in 0 until n) {
            sum += a[i]
        }
        for (i in 0 until n) {
            b[i] = sum
            sum -= a[i]

        }*/


//61
    /*    var n = input.nextInt()
        var a = IntArray(n) {input.nextInt()}
        var b = IntArray(n)
        var sum = 0
        for (i in 0 until n) {
            sum += a[i]
        }
        for (i in 0 until n) {
            b[i] = sum
            sum -= a[i]
        }
        for (i in a) {
            print("$i ")
        }
        println()
        for (i in b) {
            print("$i ")
        }*/


//62
    /*    var n = input.nextInt()
        var a = IntArray(n) {input.nextInt()}
        var c1 = 0
        var c2 = 0
        for (i in 0 until n) {
            if (a[i] > 0) {
                c1++
            } else {
                c2++
            }
        }
        var b = IntArray(c1)
        var c = IntArray(c2)
        var k1 = 0
        var k2 = 0
        for (i in 0 until n) {
            if (a[i] > 0) {
                b[k1] = a[i]
                k1++
            }else {
                c[k2] = a[i]
                k2++
            }
        }
        for (i in a) {
            print("$i ")
        }
        println("\nCount massive b: $k1")
        for (i in b) {
            print("$i ")
        }
        println("\nCount massive c: $k2")
        for (i in c) {
            print("$i ")
        }*/


//63
    /*    var n = 5
        var a = IntArray(n) {input.nextInt()}
        var b = IntArray(n) {input.nextInt()}
        var c = IntArray(2 * n)

        for(i in 0 until n){
            c[i] = a[i]
            c[i + n] = b[i]
        }

        println()
        c.sort()

        for (i in c) {
            print("$i ")
        }*/


//64
    /*    print("Enter count n: ")
        var n = input.nextInt()
        print("Enter massive a: ")
        var a = IntArray(n) {input.nextInt()}
        print("Enter massive b: ")
        var b = IntArray(n) {input.nextInt()}
        print("Enter massive c: ")
        var c = IntArray(n) {input.nextInt()}
        var d = IntArray(n * 3)
        for (i in 0 until n) {
            d[i] = a[i]
            d[i + n] = b[i]
            d[i + 2 * n] = c[i]
        }
        d.sortDescending()
        for (i in d) print("$i ")*/

    /*val s = intArrayOf(1, 4, 2)
    s.sortDescending()
    for (i in s) print("$i ")*/


//65
    /*    var n = input.nextInt()
        var a = IntArray(n) {input.nextInt()}
        var k = readln().toInt()
        var m = IntArray(n)
        var c = 0
        for (i in 1 until n) {
            if (1 < k ||k > a[i]) {
                m[i] = a[i] + a[i - 1]

            }
        }
            for (i in m) {
            print("$i ")
        }*/


//66
    /*    var n = input.nextInt()
        var a = IntArray(n ) {input.nextInt()}
        var c = IntArray(n)
        for (i in 0 until n) {
            if (i % 2 == 0) {
                c[i] = a[i] * a[i - 1]
            }
        }
        for (i in c) {
            print("$i ")
        }*/


//67
    /*    var n = input.nextInt()
        var a = IntArray(n) {input.nextInt()}
        var c = IntArray(n)
        for (i in 0 until n ) {
            if (i % 2 == 1) {
                c[i] = a[i] * a[i - 1]
            }
        }
        for (i in c) {
            print("$i ")
        }*/


//68
    /*    var n = input.nextInt()
        var a = IntArray(n) { input.nextInt()}
        var MIN = Int.MAX_VALUE
        var MAX = Int.MIN_VALUE
        var min = 0
        var max = 0

        for (i in 0 until n ) {
            if (a[i] > MAX) {
                MAX = a[i]
                max = i
            }
            if (a[i] < MIN) {
                MIN = a[i]
                min = i
            }
        }
        a[max] = min
        a[min] = max
        for (i in 0 until n) {
            println("${a[i]} ")
        }*/


//69
/*    var n = readln().toInt()
    var a = IntArray(n) { input.nextInt() }
    for (i in 1 until n step 2) {
        //1 - joli
        *//*val k = a[i]
        a[i] = a[i - 1]
        a[i - 1] = k*//*


        //2 - joli
        //a[i - 1] = a[i].also { a[i] = a[i - 1] }
    }

    for(i in a) print("$i ")*/
















}


















































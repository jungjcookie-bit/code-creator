import java.security.Principal
import java.util.Scanner
import kotlin.math.max
import kotlin.math.min

// list qa kirisiw

fun main() {

//MIN MAX


    val input = Scanner(System.`in`)


    /*    val input = Scanner(System.`in`)
        val n = input.nextInt()
        var max = Int.MIN_VALUE //-2^31
        //Integer < Long -2^63 ... 2^63 - 1
        var min = Int.MAX_VALUE //2^31 - 1
        for(i in 1 .. n){
            val x = input.nextInt()
            if(x > max) max = x
            if(x < min) min = x
        }
        println("$min, $max")*/


//1
    /*    val input = Scanner(System.`in`)
        val n = input.nextInt()
        var max = Int.MIN_VALUE
        var min = Int.MAX_VALUE

        for (i in 1 .. n) {
            var x = input.nextInt()
            if (x > max) max = x
            if (x < min) min = x

        }
        println("Min: $min, Max: $max")*/

//2
    /*    val n = input.nextInt()
        var min = Int.MAX_VALUE
        repeat(n) {
            val a = input.nextInt()
            val b = input.nextInt()
            var s = a * b
            if (min > s) min = s
        }
        println(min)*/

//3
    /*    val n = input.nextInt()
        var max = Int.MIN_VALUE
        var a = input.nextInt()
        var b = input.nextInt()
        repeat(n) {
            var p = (a + b) * 2
            if (max < p ) max = p
        }
        println(max)*/

//4
    /*    var n = input.nextInt()
        var min = Int.MAX_VALUE
        var s = 0
        repeat(n) {
            var x = input.nextInt()
            if (min > x) {
                min = x
                s = it + 1
            }
        }
        println("$s min element")*/

//5
    /*    var n = input.nextInt()
        var min = Int.MAX_VALUE
        var max = Int.MIN_VALUE

        repeat(n){
            var m = input.nextInt()
            var v = input.nextInt()

            max = max(max, m)
            min = min(min, v)
        }
        var t = max / min.toDouble()
        println("en lken plotnost $t")*/

//6
    /*    var n = input.nextInt()
        var min = Int.MAX_VALUE
        var max = Int.MIN_VALUE

        var indexMin = 0
        var indexMax = 0
        repeat(n) {
            var a = input.nextInt()

            if (a < min) {
                min = a
                indexMin = it + 1
            }

            if (a >= max) {
                max = a
                indexMax = it + 1
            }
        }
        println("indexMin: $indexMin, indexMax: $indexMax")*/

//7
/*        var n = input.nextInt()
        var min = Int.MAX_VALUE
        var max = Int.MIN_VALUE
        var indexMin = 0
        var indexMax = 0
        repeat(n) {
            var a = input.nextInt()
            if (a <= min ) {
                min = a
                indexMin = it + 1
            }
            if (a > min ) {
                max = a
                indexMax = it + 1
            }
        }
        println("indexMin: $indexMin, indexMax: $indexMax")*/

//8
    /*    var n = input.nextInt()
        var min = Int.MAX_VALUE
        var indexMin1  = 0
        var indexMin2 = 0
        repeat(n) {
            var a = input.nextInt()
            if (a < min) {
                min = a
                indexMin1 = it + 1
            }
            if (a <= min) {
                min = a
                indexMin2 = it + 1
            }
        }
        println("indexMin1: $indexMin1, indexMin2: $indexMin2")*/

//9
    /*    var n = input.nextInt()
        var max = Int.MIN_VALUE
        var indexMax1  = 0
        var indexMax2 = 0
        repeat(n) {
            var a = input.nextInt()
            if (a < max) {
                max = a
                indexMax1 = it + 1
            }
            if (a <= max) {
                max = a
                indexMax2 = it + 1
            }
        }
        println("indexMax1: $indexMax1, indexMax2: $indexMax2")*/

//10
    /*    var n = input.nextInt()
        var min = Int.MAX_VALUE
        var max = Int.MIN_VALUE
        var indexMin = 0
        var indexMax = 0
        repeat(n) {
            var a = input.nextInt()
            if (a < min) {
                min = a
                indexMin = it + 1
            }
            if (a > max) {
                max = a
                indexMax = it + 1
            }
            if (indexMax > indexMin) {
                println("indexExtrem: $indexMin")
            } else {
                println("indexExtrem: $indexMax")
            }
        }*/


//11
    /*
        var n = input.nextInt()
        var min = Int.MAX_VALUE
        var max = Int.MIN_VALUE
        var indexMin = 0
        var indexMax = 0
        repeat(n) {
            var a = input.nextInt()
            if (a <= min) {
                min = a
                indexMin = it + 1
            }
            if (a >= max) {
                max = a
                indexMax = it + 1
            }
            if (indexMax > indexMin) {
                println("indexExtrem: $indexMin")
            } else {
                println("indexExtrem: $indexMax")
            }
        }
    */


//12
    /*
        var n = input.nextInt()
        var min = Int.MAX_VALUE
        var indexMin = 0

        repeat(n) {
            var a = input.nextInt()
            if (a < min) {
                min = a
                indexMin = it + 1
            }
            if (indexMin > 0) {
                println("indexMin plus: $indexMin")
            } else {
                println("indexMin plus: 0")
            }
    */

//13
    /*    var n = input.nextInt()
        var max = Int.MIN_VALUE
        var indexMax = 0

        repeat(n) {
            var a = input.nextInt()
            if (a > max) {
                max = a
                indexMax = it + 1
            }
            if (indexMax % 2 == 1) {
                println("indexMax taq: $indexMax")
            } else {
                println("indexMax taq: 0")
            }*/

//14
    /*    var n = input.nextInt()
        var min = Int.MAX_VALUE
        var indexX = 0
        repeat(n) {
            var B = input.nextInt()
            if (B < min) {
                min = B
            }
            var x = input.nextInt()
            if(x < min && x > B) {
                indexX = it + 1
            }
        }
        println("Index of min number: $indexX ")*/


//15
    /*    var n = input.nextInt()
        var max = Int.MIN_VALUE
        var indexMax = 0
        var indexMax2 = 0
        var B = input.nextInt()
        var C = input.nextInt()
        repeat(n) {
            var a = input.nextInt()
            if (a > max) {
                max = a
                indexMax = it + 1
            }
            if (B < max && C < max) {
                indexMax2 += 1
            }
        }
        print("IndexMax2: $indexMax2")*/


//16
    /*    var n = input.nextInt()
        var min = Int.MAX_VALUE
        var indexMin = -1

        repeat(n) {
            var a = input.nextInt()
            if (a < min) {
                min = a
                indexMin = it
            }
        }
        println("Count of elements before MinIdex: $indexMin")*/

//17
    /*    var n = input.nextInt()
        var max = Int.MIN_VALUE
        var indexMax = -1

        repeat(n) {
            var a = input.nextInt()
            if (a <= max) {
                max = a
                indexMax = it
            }
        }
        println("Count of elements before MaxIdex: $indexMax")*/

//18
    /*
        val n = input.nextInt()
        var max = Int.MIN_VALUE
        var max2 = Int.MIN_VALUE
        var i1 = 0
        var i2 = 0
        repeat(n) {
            val num = input.nextInt()
            if (num < max2) {
                max2 = num
                i1 = it
            }
            if (num <= max) {
                max = num
                i2 = it
            }

        }
        println(i2 - i1 + 1)
    */

//19
    /*    val n = input.nextInt()
        var i = 0
        var min = Int.MAX_VALUE
        repeat(n) {
            val num = input.nextInt()
            if (num < min) {
                min = num
                i += 1
            }else if(min==num)
            {
                i++
            }
        }
        println("Coint of min numbers: $i")*/

//20
    /*    var n = input.nextInt()
        var min = Int.MAX_VALUE
        var max = Int.MIN_VALUE
        var i1 = 0
        var i2 = 0
        repeat(n) {
            var a = input.nextInt()
            if (a <= min) {
                min = a
                i1 += 1
            }
            if (a >= max) {
                max = a
                i2 += 1
            }
        }
        print("Coint of min num: $i1, and coint of max num: $i2")*/

//21
    /*    var n = input.nextInt()

        var min = Int.MAX_VALUE
        var max = Int.MIN_VALUE

        var minCount = 0
        var maxCount = 0

        var sum = 0

        repeat(n) {
            var x = input.nextInt()
            sum += x
            if(x > max){
                max = x
                maxCount = 1
            } else if(x == max) maxCount++

            if(x < min){
                min = x
                minCount = 1
            } else if(min == x) minCount++
        }
        var result = (sum - minCount * min - maxCount * max) / (n - maxCount - minCount)

        println("Среднее значение без min - max num: $result")*/


//22
    /*    var n = input.nextInt()
        var min1 = Int.MAX_VALUE
        var min2 = Int.MAX_VALUE
        repeat(n) {
            var a = input.nextInt()
            if (a < min1) {
                min2 = min1
                min1 = a
            } else if (a < min2) {
                min2 = a
            }
        }
        print("First min num: $min1, second min num: $min2")*/

//23
    /*    var n = input.nextInt()
        var max1 = Int.MIN_VALUE
        var max2 = Int.MIN_VALUE
        var max3 = input.nextInt()
        repeat(n) {
            var a = input.nextInt()
            if (a > max1) {
                max3 = max2
                max2 = max1
                max1 = a
            } else if (a > max2) {
                max3 = max2
                max2 = a
            } else if (a > max3) {
                max3 = a
            }
        }
        print("First max num: $max1, second max num: $max2, third max num: $max3")*/

//24
    /*    var n = input.nextInt()
        var max = Int.MIN_VALUE
        var max1 = 0
        var max2 = 0

        repeat(n) {
            var x = input.nextInt()
            if (x > max1) {
                max2 = max1
                max1 = x
            } else if (x > max2) {
                max2 = x
            }
        }
        print("max1: $max1, max2: $max2")*/

//25
    /*    var n = input.nextInt()
        var i1 = 0
        var i2 = 0
        var ans = -1
        var s = 1
        repeat(n) {
            var x = input.nextInt()
            if (it != 0) {
                s *= x
                if (ans < s) {
                    ans = s
                    i2 = it + 1
                    i1 = it
                }
            }
            s = x
        }
        print("i1: $i1  i2: $i2")*/


//26
/*
    val n = input.nextInt()
    var ansCount = 0
    var currCount = 0
    repeat(n) {
        val x = input.nextInt()
        if(x % 2 == 0){
            if(currCount > 0) currCount++
            else {
                currCount = 1
            }
        }

        if(currCount > ansCount) {
            ansCount = currCount
        }
        if(x % 2 == 1) currCount = 0


    }
    println(ansCount)
*/


//27
/*        var n = input.nextInt()
        var ansCount = 0
        var currCount = 0
        repeat(n) {
            var x = input.nextInt()
            if (x == 0 || x == 1) {
                if (currCount > 0) currCount++
                else {
                    currCount = 1
                }
            }
            if (currCount > ansCount) {
                ansCount = currCount
            }
            if (x > 1) currCount = 0
        }
    println(ansCount)*/


//28
    /*print("Введите числа только 0 и 1: ") todo
    var n = input.nextInt()


    var ansCount = 0
    var currCount = 0

    var ansIndex = 0
    var currIndex = 0

    var last = -1
    repeat(n) {
        val x = input.nextInt()

        if(last != x && x == 0){
            if(currCount >= ansIndex){
                ansCount = currCount
                ansIndex = currIndex
            }
            currCount = 0
            currIndex = 0
        } else if(x == 1){
            if(last == x) currCount++
            else {
                currCount = 1
                currIndex = it
            }
        }
        last = x
    }
    if(currCount >= ansIndex){
        ansCount = currCount
        ansIndex = currIndex
    }
    println("$ansIndex $ansCount")*/


//29
/*    var n = input.nextInt()
    var currCount = 0
    var max = Int.MIN_VALUE
    var min = Int.MAX_VALUE
    var index = -1
    repeat(n) {
        var x = input.nextInt()
        if (x < min) {
            min = x
            currCount = 1
            index = it
        } else if (x == min) {
            if(index == it - 1){
                currCount
                index = it
            } else {
                if(max < currCount) {
                    max = currCount
                    index = it
                    currCount = 1
                }
        }
            println("$index, $currCount, $max, $min")
    }
        if (currCount > max) max = currCount
        println(max)*/

//30
/*    var n = input.nextInt()
    var min = Int.MAX_VALUE
    var max = Int.MIN_VALUE
    var counter = 0
    var index = -1

    repeat(n) {
        var x = input.nextInt()
        if (x > max) {
            max = x
            counter = 1
            index = it
        } else if (x == max) {
            if (index == it - 1 ) {
                counter++
                index = it
            } else {
                if (min > counter) {
                    min = counter
                    index = it
                    counter = 1
                }
            }
        }
        println("$index, $counter, $min, $max")
    }

    if(counter < min) min = counter
    println("$min")*/

}

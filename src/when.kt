import kotlin.math.sqrt

fun main() {
//WHEN


//1
        /*    print("Введите число от 1 до 7: ")
            val n = readln().toInt()
            val day = when (n) {
                1 -> "Понедельник"
                2 -> "Вторник"
                3 -> "Среда"
                4 -> "Четверг"
                5 -> "Пятница"
                6 -> "Суббота"
                7 -> "Воскресенье"
                else -> "Ошибка"
            }
            println(day)*/

//2
        /*    print("Введите оценку: ")
            val k = readln().toInt()
            val mark = when (k) {
                1 -> "Плохо"
                2 -> "Неудовлеторительно"
                3 -> "Удовлеторительно"
                4 -> "Хорошо"
                5 -> "Отлично"
                else -> "Ошибка!"
            }
            println(mark)*/

//3
        /*    print("Enter a month number: ")
            val m = readln().toInt()
            val season = when (m) {
                12, 1, 2 -> "Winter"
                3, 4, 5 -> "Spring"
                6, 7, 8 -> "Summer"
                9, 10, 11 -> "Autumn"
                else -> "Error!"
            }
            println("Season: $season")*/

//4
        /*    print("Enter a month number: ")
            val m = readln().toInt()
            val day = when (m) {
                1, 3, 5, 7, 8,10,12 -> "31 days"
                6, 4, 9, 11 -> "30 days"
                else -> "28 days"
            }
            println(day)*/

//5
        /*    print("Enter number a: ")
            val a = readln().toInt()
            print("Enter number b: ")
            val b = readln().toInt()
            print("Enter number 1 - 4: ")
            val n = when (readln().toInt()) {
                1 -> a + b
                2 -> a - b
                3 -> a * b
                4 -> a / b
                else -> "Error!"
            }
            print("Answer: $n")*/

//6
        /*    print("Enter number 1-5: ")
            val d = readln().toInt()
            val m = when (readln().toInt()) {
                1 -> d / 10
                2 -> d / 1000
                3 -> d
                4 -> d * 1000
                5 -> d * 100
                else -> "Error!"
            }
            print("$m metres")*/

//7
        /*    print("Enter number 1-5: ")
            val d = readln().toInt()
            val m = when (readln().toInt()) {
                1 -> d
                2 -> d / 1000
                3 -> d / 100
                4 -> d * 1000
                5 -> d * 10000
                else -> "Error!"
            }
            print("$m kg")*/

//8
        /*    print("Enter a day number: ")
            val day = readln().toInt()
            print("Enter a month number: ")
            val mon = readln().toInt()
            val k = when() {

            }
            print(k)*/

//9
        /*    print("Enter a day number: ")
            val day = readln().toInt()
            print("Enter a month number: ")
            val mon = readln().toInt()
            val k = when() {

            }
            print(k)*/

//10
        /*    print("Введите новую команду для робота: ")
            val n = readln().toInt()
            val s = when (n) {
                0 -> "Направляется на север"
                1 -> "Направляется на запад"
                -1 -> "Направляется на восток"
                else -> "Ошибка!"
            }
            print("Новое направление робота: $s")*/

//11
        /*    print("Введите новую перую команду для робота: ")
            val n1 = readln().toInt()
            print("Введите новую вторую команду для робота: ")
            val n2 = readln().toInt()
            val s = when (n1 ) {
                1 -> "Направляется на запад"
                -1 -> "Направляется на восток"
                2 -> "Направляется на юг"
                else -> "Ошибка!"
            }
            val s2 = when (n2 ) {
                1 -> "Направляется на запад"
                -1 -> "Направляется на восток"
                2 -> "Направляется на юг"
                else -> "Ошибка!"
            }
            print("Новое направлении робота: первое - $s , второе - $s2")*/
//12
        /*    print("Введите n: ")
            val input = readln().toDouble()
            val pi = 3.14
            print("Введите число команды: ")
            val command = readln().toInt()
            val radius = when (command) {
                1 -> input
                2 -> input / 2
                3 -> input / (2 * pi)
                else -> sqrt(input / pi)
            }
            val d = radius * 2
            val s = pi * (radius * radius)
            val l = 2 * pi * radius
            val r = when(command){
                1 -> "D = $d s = $s l = $l "
                else -> "Ошибка!"
            }
            println(r)*/

//13
        /*    print("Введите радиус n: ")
            val input = readln().toDouble()
            val pi = 3.14
            print("Введите число команды: ")
            val command = readln().toInt()
            val catet = when (command) {
                1 -> input
                2 -> input / 2
                3 -> input * sqrt(2.0)
                else -> (input /2) / (input * sqrt(2.0)) * 2
            }
            val g = catet * sqrt(2.0)
            val h = g / 2
            val S = g * h / 2
            val result = when(command){
                1 -> "Гипотенуза = $g Высота = $h Площадь = $S "
                else -> "Ошибка!"
            }
            println(result)*/

//14
        /*    print("Введите n: ")
            val input = readln().toDouble()
            print("Введите число команды: ")
            val command = readln().toInt()
            val a = when (command) {
                1 -> input
                2 -> input / sqrt(3.0) * 6
                3 -> 2 / input
                else -> (input * input) / sqrt(3.0) * 4
            }
            val r1 = a * sqrt(3.0) / 6
            val r2 = 2 * r1
            val S = (a * a) * sqrt(3.0) * 4
            val result = when(command){
                1 -> "R1 = $r1 R2 = $r2 S = $S "
                else -> "Ошибка!"
            }
            println(result)*/

//15
        /*    print("Введите достоинство карты (6 - 14): ")
            val n = readln().toInt()
            print("Введите масть карты (1 - 4): ")
            val m = readln().toInt()
            val type = when (m) {
                1 -> "Пики"
                2 -> "Трефы"
                3 -> "Бубны"
                else -> "Червь"
            }
            val x = when(n) {
                6 -> "Шесть"
                7 -> "Семь"
                8 -> "Восемь"
                9 -> "Девять"
                10 -> "Десять"
                11 -> "Валет"
                12 -> "Дама"
                13 -> "Король"
                else -> "Туз"
            }
            print("Вид карты : $x $type")*/

//16
        /*    print("Enter your age number (20 - 69): ")
            val age = readln().toInt()
            val a = when (age / 10) {
                2 -> "Twenty"
                3 -> "Thirty"
                4 -> "Fourty"
                5 -> "Fifty"
                else -> "Sixty"
            }
            val b = when (age % 10) {
                1 -> "one"
                2 -> "two"
                3 -> "three"
                4 -> "four"
                5 -> "five"
                6 -> "six"
                7 -> "seven"
                8 -> "eight"
                else -> "nine"
            }
            print("You on your $a $b years")*/

//17
        /*    print("Enter your study activities (10 -40): ")
            val n = readln().toInt()
            val a = when (n / 10) {
                1 -> "Ten"
                2 -> "Twenty"
                3 -> "Thirty"
                else -> "Fourty"
            }
            val b = when (n % 10) {
                1 -> "one"
                2 -> "two"
                3 -> "three"
                4 -> "four"
                5 -> "five"
                6 -> "six"
                7 -> "seven"
                8 -> "eight"
                else -> "nine"
            }
            print("$a $b study activities")*/

//18
    /*    print("Enter number (100 - 999) : ")
        val n = readln().toInt()
        val a = when(n / 100) {
            1 -> "One hundred"
            2 -> "Two hundred"
            3 -> "Three hundred"
            4 -> "Four hundred"
            5 -> "Five hundred"
            6 -> "Six hundred"
            7 -> "Seven hundred"
            8 -> "Eight hundred"
            else -> "Nine hundred"
        }
        val b = when (n / 10) {
            1 -> "ten"
            2 -> "twenty"
            3 -> "thirty"
            4 -> "fourty"
            5 -> "fifty"
            6 -> "sixty"
            7 -> "seventy"
            8 -> "eighty"
            else -> "ninty"
        }
        val c = when (n % 10) {
            1 -> "one"
            2 -> "two"
            3 -> "three"
            4 -> "four"
            5 -> "five"
            6 -> "six"
            7 -> "seven"
            8 -> "eight"
            else -> "nine"
        }
        print("Your number : $a $b $c ")*/











}
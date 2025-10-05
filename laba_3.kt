fun main() {
    var number = 1
    while (number <= 5) {
        println("Число: $number")
        number++
    }
}

fun main() {
    println("Пример с break:")
    var number = 1
    while (number <= 10) {
        println(number)
        number++
        if (number == 5) {
            println("Останавливаемся на $number")
            break
        }
    }

    println("\nПример с continue:")
    var number2 = 0
    while (number2 < 10) {
        number2++
        if (number2 == 3) {
            println("Пропускаем число $number2")
            continue
        }
        println(number2)
    }

    println("\nБесконечный цикл (для выхода введите 'выход'):")
    while (true) {
        val input = readln()
        if (input == "выход") {
            println("До свидания!")
            break
        }
        println("Вы ввели: $input")
    }

    println("\nАнглийский алфавит:")
    var letter = 'A'
    while (letter <= 'Z') {
        print(letter)
        letter++
    }
    println()
}
fun main() {
    var level = 0
    println("Добро пожаловать в Подземелье!")

    while (level < 5) {
        println("\nВы на уровне $level.")
        println("Выберите действие: [1] Вперёд | [2] Осмотреться | [0] Сдаться")

        val input = readln()

        when (input) {
            "1" -> {
                level++
                println("Вы продвинулись на уровень $level!")
            }
            "2" -> {
                println("Вы осматриваетесь. Тут ничего интересного.")
                continue
            }
            "0" -> {
                println("Вы сдались. Игра окончена.")
                break
            }
            else -> {
                println("Неверный ввод. Попробуйте снова.")
                continue
            }
        }
    }

    if (level == 5) {
        println("Поздравляем! Вы выбрались из подземелья!")
    }
}

fun main() {

    var number: Int
    do {
        print("Введите число больше 10: ")
        number = readln().toInt()
    } while (number <= 10)
    println("Спасибо! Вы ввели $number.")

    println("\nПроверка пароля (while):")
    print("Введите пароль: ")
    var password: String? = readln()

    while (password != "qwerty") {
        print("Введите пароль: ")
        password = readln()
    }
    println("Доступ разрешён!")

    println("\nПроверка пароля (do...while):")
    var password2: String?

    do {
        print("Введите пароль: ")
        password2 = readln()
    } while (password2 != "qwerty")

    println("Доступ разрешён!")
}
fun main() {

    println("Числа от 1 до 5:")
    for (i in 1..5) {
        println("Шаг $i")
    }


    println("\nСписок фруктов:")
    val fruits = listOf("apple", "banana", "cherry")
    for (fruit in fruits) {
        println("Фрукт: $fruit")
    }


    println("\nЧетные числа от 2 до 10:")
    for (i in 2..10 step 2) {
        println(i)
    }


    println("\nОбратный отсчет от 5 до 1:")
    for (i in 5 downTo 1) {
        println(i)
    }
}

fun main() {

    val sentence = "Kotlin is awesome"
    val words = sentence.split(" ")
    println("Разделенная строка: $words")
    val data = "apple,banana;cherry:orange"
    val fruits = data.split(",", ";", ":")
    println("Фрукты: $fruits")
    val fullName = "Иван Иванов"
    val nameParts = fullName.split(" ")
    val firstName = nameParts[0]
    val lastName = nameParts[1]
    println("Имя: $firstName, Фамилия: $lastName")
    print("Введите числа через пробел: ")
    val input = readln()
    val numbers = input.split(" ")
    var sum = 0

    for (number in numbers) {
        sum += number.toInt()
    }
    println("Сумма чисел: $sum")
}


fun main() {
    print("Введите первое число, знак операции и второе число через пробел: ")
    val input = readln().split(" ")

    if (input.size != 3) {
        println("Ошибка: нужно ввести 3 значения через пробел")
        return
    }

    val firstNumber = input[0].toDouble()
    val symbol = input[1]
    val secondNumber = input[2].toDouble()

    var result = 0.0

    when (symbol) {
        "/" -> result = firstNumber / secondNumber
        "*" -> result = firstNumber * secondNumber
        "+" -> result = firstNumber + secondNumber
        "-" -> result = firstNumber - secondNumber
        else -> {
            println("Некорректный ввод операции")
            return
        }
    }

    println("$firstNumber $symbol $secondNumber = $result")
}

import kotlin.random.Random

fun main() {
    println("Случайное целое: ${Random.nextInt()}")
    println("Случайное Long: ${Random.nextLong()}")
    println("Случайное Float: ${Random.nextFloat()}")
    println("Случайное Double: ${Random.nextDouble()}")
    println("\nЧисла в диапазонах:")
    println("От 0 до 100: ${Random.nextInt(100)}")
    println("От 1 до 100: ${Random.nextInt(1, 100)}")
    println("Double от 0.0 до 5.0: ${Random.nextDouble(5.0)}")
    println("\n--- Игра 'Угадай число' ---")
    val target = Random.nextInt(1, 101)
    println("Угадай число от 1 до 100")

    while (true) {
        print("Введи число: ")
        val input = readln().toInt()

        when {
            input < target -> println("Загаданное число больше.")
            input > target -> println("Загаданное число меньше.")
            else -> {
                println("Поздравляю! Ты угадал число: $target")
                break
            }
        }
    }
    println("\n--- Бросок кубиков ---")
    val dice1 = Random.nextInt(1, 7)
    val dice2 = Random.nextInt(1, 7)
    val sum = dice1 + dice2
    println("Первый кубик: $dice1")
    println("Второй кубик: $dice2")
    println("Сумма: $sum")
    println("\n--- Среднее трех чисел ---")
    val num1 = Random.nextDouble(0.0, 10.0)
    val num2 = Random.nextDouble(0.0, 10.0)
    val num3 = Random.nextDouble(0.0, 10.0)
    val average = (num1 + num2 + num3) / 3
    println("Числа: $num1, $num2, $num3")
    println("Среднее: $average")
}


fun main() {
    val part1 = arrayOf("Опытный", "Безумный", "Легендарный", "Скрытый", "Гигачад")
    val part2 = arrayOf("стрелок", "геймер", "воин", "волшебник", "трейдер")
    val part3 = arrayOf("из CS60", "на максималках", "из будущего", "в бане у Габена", "с проклятым лугом")

    val rand1 = (Math.random() * part1.size).toInt()
    val rand2 = (Math.random() * part2.size).toInt()
    val rand3 = (Math.random() * part3.size).toInt()

    val phrase = "${part1[rand1]} ${part2[rand2]} ${part3[rand3]}"
    println("Ваш титул: $phrase")
}
//задания
fun main() {
    val target = Random.nextInt(1, 51)
    println("Угадай число от 1 до 50")

    while (true) {
        print("Введите число: ")
        val guess = readln().toInt()

        when {
            guess < target -> println("Загаданное число больше")
            guess > target -> println("Загаданное число меньше")
            else -> {
                println("Поздравляю! Вы угадали число $target")
                break
            }
        }
    }
}


fun countVowels(text: String): Int {
    val vowels = "aeiouyаеёиоуыэюя"
    var count = 0

    for (char in text.lowercase()) {
        if (char in vowels) {
            count++
        }
    }
    return count
}

fun main() {
    print("Введите строку: ")
    val input = readln()
    val vowelCount = countVowels(input)
    println("Количество гласных: $vowelCount")
}

fun main() {
    print("Введите число N: ")
    val n = readln().toInt()
    for (i in n downTo 1) {
        println(i)
    }
}

fun generatePassword(): String {
    val uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    val lowercase = "abcdefghijklmnopqrstuvwxyz"
    val digits = "0123456789"
    val special = "!@#$%^&*"
    val allChars = uppercase + lowercase + digits + special
    val length = Random.nextInt(8, 17)
    var password = ""
    password += uppercase[Random.nextInt(uppercase.length)]
    password += lowercase[Random.nextInt(lowercase.length)]
    password += digits[Random.nextInt(digits.length)]
    password += special[Random.nextInt(special.length)]
    for (i in 4 until length) {
        password += allChars[Random.nextInt(allChars.length)]
    }
    return password.toList().shuffled().joinToString("")
}

fun main() {
    val password = generatePassword()
    println("Сгенерированный пароль: $password")
}

fun main() {
    print("Введите ваше имя: ")
    val name = readln()

    print("Ваш любимый цвет: ")
    val color = readln()

    print("Ваш любимый фильм: ")
    val movie = readln()

    print("Ваше хобби: ")
    val hobby = readln()

    val feedbacks = listOf(
        "Ты крутой!",
        "Хорошая работа!",
        "Отличные ответы!",
        "Интересный выбор!",
        "Молодец!"
    )
    val randomFeedback = feedbacks[Random.nextInt(feedbacks.size)]
    println("\n--- Результаты опроса ---")
    println("Имя: $name")
    println("Любимый цвет: $color")
    println("Любимый фильм: $movie")
    println("Хобби: $hobby")
    println("Отзыв: $randomFeedback")
}

fun main() {
    print("Введите число N: ")
    val n = readln().toInt()
    var sum = 0
    for (i in 1..n) {
        sum += i
    }
    println("Сумма чисел от 1 до $n = $sum")
}

fun main() {
    println("10 бросков шестигранного кубика:")
    for (i in 1..10) {
        val roll = Random.nextInt(1, 7)
        println("Бросок $i: $roll")
    }
}
fun main() {
    val num1 = Random.nextInt(0, 6)
    val num2 = Random.nextInt(0, 6)
    val num3 = Random.nextInt(0, 6)
    println("Результаты слот-машины: $num1 $num2 $num3")
    if (num1 == num2 && num2 == num3) {
        println("Джекпот!")
    } else {
        println("Повезет в следующий раз!")
    }
}

fun main() {
    var balance = Random.nextInt(100, 1001)
    var day = 1
    println("Начальный баланс: $balance рублей")
    while (balance > 0) {
        val withdrawal = Random.nextInt(10, 101)
        if (withdrawal > balance) {
            println("День $day: Снятие $withdrawal рублей (осталось только $balance рублей)")
            balance = 0
        } else {
            balance -= withdrawal
            println("День $day: Снято $withdrawal рублей. Остаток: $balance рублей")
        }
        day++
    }

    println("Счет опустошен!")
}

fun main() {
    val daysOfWeek = listOf("Понедельник", "Вторник", "Среда", "Четверг", "Пятница", "Суббота", "Воскресенье")
    val temperatures = mutableListOf<Int>()
    println("Прогноз погоды на неделю:")
    for (day in daysOfWeek) {
        val temp = Random.nextInt(-10, 31)
        temperatures.add(temp)
        println("$day: $temp°C")
    }
    println("\nДни с температурой ниже нуля:")
    for (i in daysOfWeek.indices) {
        if (temperatures[i] < 0) {
            println("${daysOfWeek[i]}: ${temperatures[i]}°C")
        }
    }
}
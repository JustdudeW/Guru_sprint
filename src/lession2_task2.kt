fun main() {
    val secret = "засекречено"
    var input: String

    do {
        print("Введите пароль: ")
        input = readLine() ?: ""
        if (input != secret) {
            println("Неверный пароль")
        }
    } while (input != secret)

    println("Доступ разрешен")
}
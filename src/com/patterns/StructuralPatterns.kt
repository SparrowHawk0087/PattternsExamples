package com.patterns

// Структурные паттерны
object StructuralPatterns {

    // 1. Адаптер (Adapter)
    fun adapterExample() {
        println("\n=== Адаптер (Adapter) ===")
        println("Пример: работа с приложением через Firestore DataBase и Room")

        val firestoreDB = FirestoreDatabase()
        val roomDB = RoomDatabase()

        val firestoreAdapter = DatabaseAdapter(firestoreDB)
        val roomAdapter = DatabaseAdapter(roomDB)

        println("Firestore: ${firestoreAdapter.query("SELECT * FROM users")}")
        println("Room: ${roomAdapter.query("SELECT * FROM users")}")
    }

    // 2. Мост (Bridge)
    fun bridgeExample() {
        println("\n=== Мост (Bridge) ===")
        println("Пример: Яндекс Алиса и умный дом")

        println("\n=== Яндекс Алиса с Свет ===")
        val alice = AliceAssistant()
        val light = LightDevice()
        val aliceWithLight = SmartHomeAssistant(alice, light)

        aliceWithLight.executeCommand("включи")
        aliceWithLight.executeCommand("статус")

        println("\n=== Яндекс Алиса с Термостат (20°C) ===")
        val thermostat = ThermostatDevice()
        val aliceWithThermostat = SmartHomeAssistant(alice, thermostat)
        aliceWithThermostat.executeCommand("выключи")

        println("\n=== Google Assistant с Замок ===")
        val google = GoogleAssistant()
        val lock = LockDevice()
        val googleWithLock = SmartHomeAssistant(google, lock)
        googleWithLock.executeCommand("turn on")
    }

    // 3. Компоновщик (Composite)
    fun compositeExample() {
        println("\n=== Компоновщик (Composite) ===")
        println("Пример: IT компания")

        println("\n=== Организационная структура IT компании ===")

        val ceo = Manager("Иван Петров", "Генеральный директор", 500000.0)

        val androidManager = Manager("Анна Сидорова", "Android разработка", 250000.0)
        androidManager.addEmployee(Employee("Сергей", "Junior", 80000.0))
        androidManager.addEmployee(Employee("Мария", "Senior", 180000.0))

        val iosManager = Manager("Петр Иванов", "iOS разработка", 250000.0)
        iosManager.addEmployee(Employee("Алексей", "Middle", 120000.0))
        iosManager.addEmployee(Employee("Ольга", "Senior", 190000.0))

        ceo.addEmployee(androidManager)
        ceo.addEmployee(iosManager)

        ceo.printStructure()

        println("\n=== Финансовый отчет ===")
        println("Общий фонд оплаты труда: ${ceo.calculateTotalSalary()} руб.")
    }

    // 4. Декоратор (Decorator)
    fun decoratorExample() {
        println("\n=== Декоратор (Decorator) ===")
        println("Пример: добавление обвертки @Composable над любым графическим элементом")

        println("\n=== Базовый компонент ===")
        val button = Button("Нажми меня")
        println(button.render())

        println("\n=== Декорированный Material + Clickable ===")
        val decoratedButton = ClickableDecorator(MaterialDecorator(button))
        println(decoratedButton.render())

        println("\n=== Полностью декорированный компонент ===")
        val image = Image_("logo.png")
        val fullDecorated = PaddingDecorator(SizeDecorator(
            ClickableDecorator(MaterialDecorator(image))
        ))
        println(fullDecorated.render())

        println("\n=== Декоратор для TextField ===")
        val textField = TextField("Введите текст")
        val decoratedTextField = WidthDecorator(MaterialDecorator(textField))
        println(decoratedTextField.render())
    }

    // 5. Фасад (Facade)
    fun facadeExample() {
        println("\n=== Фасад (Facade) ===")
        println("Пример: реализация работы с библиотекой Firebase Auth")

        val authFacade = FirebaseAuthFacade()

        println("\n=== Регистрация нового пользователя ===")
        authFacade.registerUser("user@example.com", "Иван Иванов", "password123")

        println("\n==================================================")
        println("\n=== Вход в систему ===")
        authFacade.loginUser("user@example.com", "password123")

        println("\n==================================================")
        println("\n=== Сброс пароля ===")
        authFacade.resetPassword("user@example.com")
    }

    // 6. Легковес (Flyweight)
    fun flyweightExample() {
        println("\n=== Легковес (Flyweight) ===")
        println("Пример: множество мобов в MineCraft")

        println("\n=== Minecraft: Генерация мира с мобами ===")

        val mobFactory = MobFactory()

        val zombieType = mobFactory.getMobType("Зомби", 20, "green")
        val skeletonType = mobFactory.getMobType("Скелет", 20, "white")
        val creeperType = mobFactory.getMobType("Крипер", 20, "green")

        println("✅ Создан НОВЫЙ тип моба: Зомби")
        println("✅ Создан НОВЫЙ тип моба: Скелет")
        println("✅ Создан НОВЫЙ тип моба: Крипер")
        println("Всего уникальных типов мобов: ${mobFactory.getTypeCount()}")

        val mobs = mutableListOf<Mob>()
        repeat(100) { mobs.add(Mob(it, 64, 0, zombieType)) }
        repeat(50) { mobs.add(Mob(100 + it, 64, 0, skeletonType)) }
        repeat(20) { mobs.add(Mob(150 + it, 64, 0, creeperType)) }

        println("Всего мобов в мире: ${mobs.size}")
        println("Память: ${mobFactory.getTypeCount()} типа мобов + ${mobs.size} экземпляров (вместо ${mobs.size * mobFactory.getTypeCount()} объектов)")

        println("\n=== Первые 5 мобов ===")
        for (i in 0 until 5) {
            println(mobs[i])
        }

        println("\n=== Атака мобов ===")
        mobs[0].takeDamage(5)
        println(mobs[0])

        println("\n=== Статистика ===")
        println("Зомби: ${mobs.count { it.type.name == "Зомби" }} мобов")
        println("Скелет: ${mobs.count { it.type.name == "Скелет" }} мобов")
        println("Крипер: ${mobs.count { it.type.name == "Крипер" }} мобов")
    }

    // 7. Заместитель (Proxy)
    fun proxyExample() {
        println("\n=== Заместитель (Proxy) - Структурный паттерн ===")
        println("Пример: ImageLoader для тяжелых изображений")

        println("\nИзображение создано (но не загружено). Место в оперативной памяти почти не занято.")

        val image = HeavyImageProxy("photo_high_resolution.jpg")

        println("\n-- Пользователь прокрутил ленту, изображение нужно показать --")
        image.display()

        println("\n-- Повторный вызов display() --")
        image.display()
    }
}

// Классы для Адаптера
interface Database {
    fun executeQuery(query: String): String
}

class FirestoreDatabase : Database {
    override fun executeQuery(query: String): String {
        return "Firestore: Выполнен запрос '$query'"
    }
}

class RoomDatabase : Database {
    override fun executeQuery(query: String): String {
        return "Room: Выполнен запрос '$query'"
    }
}

class DatabaseAdapter(private val database: Database) {
    fun query(sql: String): String {
        return database.executeQuery(sql)
    }
}

// Классы для Моста
interface Assistant {
    fun recognizeCommand(command: String): String
}

interface SmartDevice {
    fun execute(command: String): String
    fun getStatus(): String
}

class AliceAssistant : Assistant {
    override fun recognizeCommand(command: String): String {
        return "🅰️ Алиса: Распознала команду '$command'"
    }
}

class GoogleAssistant : Assistant {
    override fun recognizeCommand(command: String): String {
        return "Ⓖ Google Assistant: Распознал команду '$command'"
    }
}

class LightDevice : SmartDevice {
    private var isOn = false

    override fun execute(command: String): String {
        return when (command) {
            "включи", "turn on" -> {
                isOn = true
                "💡 Свет включен"
            }
            "выключи", "turn off" -> {
                isOn = false
                "💡 Свет выключен"
            }
            else -> "💡 Неизвестная команда"
        }
    }

    override fun getStatus(): String {
        return "Устройство: Свет"
    }
}

class ThermostatDevice : SmartDevice {
    private var isOn = true
    private var temperature = 20.0

    override fun execute(command: String): String {
        return when (command) {
            "выключи", "turn off" -> {
                isOn = false
                "🌡️ Термостат выключен"
            }
            else -> "🌡️ Неизвестная команда"
        }
    }

    override fun getStatus(): String {
        return "Термостат: ${if (isOn) "Вкл ($temperature°C)" else "Выкл"}"
    }
}

class LockDevice : SmartDevice {
    private var isLocked = false

    override fun execute(command: String): String {
        return when (command) {
            "turn on", "включи" -> {
                isLocked = true
                "🔒 Дверь заблокирована"
            }
            else -> "🔒 Неизвестная команда"
        }
    }

    override fun getStatus(): String {
        return "Замок: ${if (isLocked) "Заблокирован" else "Открыт"}"
    }
}

class SmartHomeAssistant(
    private val assistant: Assistant,
    private val device: SmartDevice
) {
    fun executeCommand(command: String) {
        println(assistant.recognizeCommand(command))
        println(device.execute(command))
    }

    fun getStatus() {
        println(assistant.recognizeCommand("статус"))
        println(device.getStatus())
    }
}

// Классы для Компоновщика
interface EmployeeComponent {
    fun getName(): String
    fun getPosition(): String
    fun getSalary(): Double
    fun calculateTotalSalary(): Double
    fun printStructure(indent: String = "")
}

class Employee(
    private val name: String,
    private val position: String,
    private val salary: Double
) : EmployeeComponent {
    override fun getName() = name
    override fun getPosition() = position
    override fun getSalary() = salary
    override fun calculateTotalSalary() = salary

    override fun printStructure(indent: String) {
        println("$indent👨‍💻 Разработчик ($position) $name - ЗП: $salary руб.")
    }
}

class Manager(
    private val name: String,
    private val position: String,
    private val salary: Double
) : EmployeeComponent {
    private val subordinates = mutableListOf<EmployeeComponent>()

    override fun getName() = name
    override fun getPosition() = position
    override fun getSalary() = salary

    fun addEmployee(employee: EmployeeComponent) {
        subordinates.add(employee)
    }

    override fun calculateTotalSalary(): Double {
        return salary + subordinates.sumOf { it.calculateTotalSalary() }
    }

    override fun printStructure(indent: String) {
        println("$indent👔 Руководитель ($position) $name - ЗП: $salary руб.")
        if (subordinates.isNotEmpty()) {
            println("$indent└── Подчиненные:")
            subordinates.forEach { it.printStructure("$indent    ") }
        }
    }
}

// Классы для Декоратора
interface UIComponent {
    fun render(): String
}

class Button(private val text: String) : UIComponent {
    override fun render() = "Button('$text')"
}

class Image_(private val src: String) : UIComponent {
    override fun render() = "Image(src='$src')"
}

class TextField(private val hint: String) : UIComponent {
    override fun render() = "TextField(hint='$hint')"
}

abstract class ComponentDecorator(private val component: UIComponent) : UIComponent {
    override fun render(): String {
        return component.render()
    }
}

class MaterialDecorator(component: UIComponent) : ComponentDecorator(component) {
    override fun render(): String {
        return """
            @Composable
            fun Component() {
                MaterialTheme {
                    ${super.render()}
                }
            }
        """.trimIndent()
    }
}

class ClickableDecorator(component: UIComponent) : ComponentDecorator(component) {
    override fun render(): String {
        return "${super.render()}.clickable { println('Клик!') }"
    }
}

class SizeDecorator(component: UIComponent) : ComponentDecorator(component) {
    override fun render(): String {
        return "${super.render()}.modifier(Modifier.size(100.dp))"
    }
}

class PaddingDecorator(component: UIComponent) : ComponentDecorator(component) {
    override fun render(): String {
        return "${super.render()}.padding(8.dp)"
    }
}

class WidthDecorator(component: UIComponent) : ComponentDecorator(component) {
    override fun render(): String {
        return "${super.render()}.modifier(Modifier.fillMaxWidth())"
    }
}

// Классы для Фасада
class FirebaseAnalytics {
    fun logEvent(event: String, params: Map<String, String>) {
        println("Firebase Analytics: Событие '$event' с параметрами $params")
    }
}

class FirebaseAuth {
    fun createUser(email: String, password: String): String {
        println("Firebase: Создание пользователя с email $email")
        return "firebase_${(1000000000..9999999999).random()}"
    }

    fun login(email: String, password: String): String {
        println("Firebase: Вход с email $email")
        return "firebase_${(1000000000..9999999999).random()}"
    }

    fun sendPasswordResetEmail(email: String) {
        println("Firebase: Отправка письма для сброса пароля на $email")
    }

    fun sendEmailVerification() {
        println("Firebase: Отправка письма для верификации email")
    }
}

class FirebaseDatabase {
    fun saveProfile(uid: String, profile: Map<String, String>) {
        println("Firebase DB: Сохранение профиля для пользователя $uid")
    }

    fun getProfile(uid: String): Map<String, String> {
        println("Firebase DB: Получение профиля пользователя $uid")
        return mapOf("name" to "Иван Иванов")
    }
}

class FirebaseAuthFacade {
    private val analytics = FirebaseAnalytics()
    private val auth = FirebaseAuth()
    private val database = FirebaseDatabase()

    fun registerUser(email: String, name: String, password: String) {
        analytics.logEvent("registration_started", mapOf("email" to email))

        val uid = auth.createUser(email, password)
        database.saveProfile(uid, mapOf("name" to name, "email" to email))
        auth.sendEmailVerification()

        analytics.logEvent("registration_success", mapOf("uid" to uid))
        println("✅ Регистрация успешна для пользователя: $name")
    }

    fun loginUser(email: String, password: String) {
        analytics.logEvent("login_attempt", mapOf("method" to "email"))

        val uid = auth.login(email, password)
        val profile = database.getProfile(uid)

        analytics.logEvent("login_success", mapOf("uid" to uid))
        println("✅ Вход выполнен успешно")
    }

    fun resetPassword(email: String) {
        analytics.logEvent("password_reset_requested", mapOf("email" to email))

        auth.sendPasswordResetEmail(email)
        println("✅ Инструкции по сбросу пароля отправлены на $email")
    }
}

// Классы для Легковеса
data class MobType(
    val name: String,
    val maxHealth: Int,
    val texture: String
)

class Mob(
    private val x: Int,
    private val y: Int,
    private val z: Int,
    val type: MobType
) {
    private var health = type.maxHealth

    fun takeDamage(amount: Int) {
        health -= amount
        if (health < 0) health = 0
    }

    override fun toString(): String {
        return "Моб [$x, $y, $z] - ${type.name}, HP: $health/${type.maxHealth}"
    }
}

class MobFactory {
    private val mobTypes = mutableMapOf<String, MobType>()

    fun getMobType(name: String, maxHealth: Int, texture: String): MobType {
        return mobTypes.getOrPut("$name-$maxHealth-$texture") {
            MobType(name, maxHealth, texture)
        }
    }

    fun getTypeCount(): Int = mobTypes.size
}

// Классы для Заместителя
interface ImageInterface {
    fun display()
}

class HeavyImage(private val filename: String) : ImageInterface {
    init {
        println("Загрузка тяжелого изображения '$filename' с диска... (это долгая операция)")
    }

    override fun display() {
        println("Отображение изображения '$filename'")
    }
}

class HeavyImageProxy(private val filename: String) : ImageInterface {
    private var realImage: HeavyImage? = null

    override fun display() {
        if (realImage == null) {
            realImage = HeavyImage(filename)
        }
        realImage?.display()
    }
}
package com.patterns
// Порождающие паттерны
object CreationalPatterns {

    // 1. Фабричный метод (Factory Method)
    fun factoryMethodExample() {
        println("\n=== Фабричный метод (Factory Method) ===")
        println("Пример: компания по продаже разных видов продуктов питания")

        val bakery = Bakery()
        val pastryShop = PastryShop()

        println("Пекарня производит: ${bakery.createProduct().name}")
        println("Кондитерская производит: ${pastryShop.createProduct().name}")
    }

    // 2. Абстрактная фабрика (Abstract Factory)
    fun abstractFactoryExample() {
        println("\n=== Абстрактная фабрика (Abstract Factory) ===")
        println("Пример: комплекты тюнинга для автомобилей")

        println("\nКомплект тюнинга:")
        val trophyFactory: TuningFactory = TrophyTuningFactory()
        println("- ${trophyFactory.createWheels()}")
        println("- ${trophyFactory.createSplitter()}")
        println("- ${trophyFactory.createSpoiler()}")

        println("\n--")

        println("\nКомплект тюнинга:")
        val sportFactory: TuningFactory = SportTuningFactory()
        println("- ${sportFactory.createWheels()}")
        println("- ${sportFactory.createSplitter()}")
        println("- ${sportFactory.createSpoiler()}")
    }

    // 3. Строитель (Builder)
    fun builderExample() {
        println("\n=== Строитель (Builder) ===")
        println("Пример: сборка ПК")

        println("\n=== Спецификации ПК ===")
        val gamingPC = PCBuilder()
            .setCPU("AMD Ryzen 7 7800X3D")
            .setGPU("AMD Radeon RX 7900 XTX")
            .setRAM("64GB DDR5 5600MHz")
            .setStorage("1TB SSD + 2TB HDD")
            .setMotherboard("Gigabyte X670")
            .setCooling("Noctua воздушное охлаждение")
            .build()

        println(gamingPC)

        println("\n-- Через директора --")

        println("\n=== Спецификации ПК ===")
        val gamingPC2 = PCDirector().constructGamingPC()
        println(gamingPC2)

        println("\n-- Офисный ПК --")

        println("\n=== Спецификации ПК ===")
        val officePC = PCDirector().constructOfficePC()
        println(officePC)
    }

    // 4. Прототип (Prototype)
    fun prototypeExample() {
        println("\n=== Прототип (Prototype) ===")
        println("Пример: Android устройства")

        val phonePrototype = Smartphone(
            "Galaxy S23 Ultra",
            6.1,
            3900,
            true,
            200,
            1199.99
        )

        println("\n=== Смартфон ===")
        println(phonePrototype)

        val tabletPrototype = Tablet(
            "Tab S8 Ultra",
            14.6,
            8000,
            true,
            true,
            1099.99
        )

        println("\n=== Планшет ===")
        println(tabletPrototype)

        val foldablePrototype = FoldablePhone(
            "Z Fold5 Base",
            6.2,
            7.6,
            4400,
            "Книжка",
            1799.99
        )

        println("\n=== Складной телефон ===")
        println(foldablePrototype)

        println("\n-- Еще один телефон --")

        val anotherPhone = phonePrototype.copy(
            model = "Galaxy S23+",
            screenSize = 6.6,
            cameraMP = 50,
            price = 999.99
        )

        println("\n=== Смартфон ===")
        println(anotherPhone)
    }

    // 5. Одиночка (Singleton)
    fun singletonExample() {
        println("\n=== Одиночка (Singleton) ===")
        println("Пример: AppSettings (Настройки приложения)")

        val settings1 = AppSettings.getInstance()
        val settings2 = AppSettings.getInstance()

        settings1.setTheme("Dark")
        settings1.setLanguage("ru")
        settings1.setNotificationsEnabled(true)

        println("Настройки из первого экземпляра: ${settings1}")
        println("Настройки из второго экземпляра: ${settings2}")
        println("Один и тот же экземпляр: ${settings1 === settings2}")
    }
}

// Интерфейсы и классы для Фабричного метода
interface Product {
    val name: String
}

class Bread : Product {
    override val name = "Хлеб"
}

class Cake : Product {
    override val name = "Торт"
}

abstract class FoodShop {
    abstract fun createProduct(): Product
}

class Bakery : FoodShop() {
    override fun createProduct() = Bread()
}

class PastryShop : FoodShop() {
    override fun createProduct() = Cake()
}

// Интерфейсы и классы для Абстрактной фабрики
interface TuningFactory {
    fun createWheels(): String
    fun createSplitter(): String
    fun createSpoiler(): String
}

class TrophyTuningFactory : TuningFactory {
    override fun createWheels() = "Trophy - Диски с матовым покрытием"
    override fun createSplitter() = "Trophy - Карбоновый передний сплиттер"
    override fun createSpoiler() = "Trophy - Агрессивный задний спойлер"
}

class SportTuningFactory : TuningFactory {
    override fun createWheels() = "Sport - Легкосплавные диски"
    override fun createSplitter() = "Sport - ABS пластик"
    override fun createSpoiler() = "Sport - Спортивный диффузор"
}

// Классы для Строителя
class PC(
    val cpu: String,
    val gpu: String,
    val ram: String,
    val storage: String,
    val motherboard: String,
    val cooling: String
) {
    override fun toString(): String {
        return """
            Процессор: $cpu
            Видеокарта: $gpu
            Оперативная память: $ram
            Накопитель: $storage
            Материнская плата: $motherboard
            Охлаждение: $cooling
        """.trimIndent()
    }
}

class PCBuilder {
    private var cpu: String = ""
    private var gpu: String = ""
    private var ram: String = ""
    private var storage: String = ""
    private var motherboard: String = ""
    private var cooling: String = ""

    fun setCPU(cpu: String) = apply { this.cpu = cpu }
    fun setGPU(gpu: String) = apply { this.gpu = gpu }
    fun setRAM(ram: String) = apply { this.ram = ram }
    fun setStorage(storage: String) = apply { this.storage = storage }
    fun setMotherboard(mb: String) = apply { this.motherboard = mb }
    fun setCooling(cooling: String) = apply { this.cooling = cooling }

    fun build() = PC(cpu, gpu, ram, storage, motherboard, cooling)
}

class PCDirector {
    fun constructGamingPC(): PC {
        return PCBuilder()
            .setCPU("Intel Core i9-13900K")
            .setGPU("NVIDIA RTX 4090")
            .setRAM("32GB DDR5 6000MHz")
            .setStorage("2TB NVMe SSD")
            .setMotherboard("ASUS ROG Maximus Z790")
            .setCooling("Жидкостное охлаждение 360mm")
            .build()
    }

    fun constructOfficePC(): PC {
        return PCBuilder()
            .setCPU("Intel Core i5-13400")
            .setGPU("Intel UHD Graphics")
            .setRAM("16GB DDR4 3200MHz")
            .setStorage("512GB SSD")
            .setMotherboard("ASUS Prime B760")
            .setCooling("Стандартное охлаждение")
            .build()
    }
}

// Классы для Прототипа
data class Smartphone(
    val model: String,
    val screenSize: Double,
    val battery: Int,
    val has5G: Boolean,
    val cameraMP: Int,
    val price: Double
) {
    override fun toString(): String {
        return """
            Модель: $model
            Экран: ${screenSize}"
            Батарея: ${battery}mAh
            5G: ${if (has5G) "Да" else "Нет"}
            Камера: ${cameraMP}MP
            Цена: ${price}$
        """.trimIndent()
    }
}

data class Tablet(
    val model: String,
    val screenSize: Double,
    val battery: Int,
    val stylus: Boolean,
    val keyboard: Boolean,
    val price: Double
) {
    override fun toString(): String {
        return """
            Модель: $model
            Экран: ${screenSize}"
            Батарея: ${battery}mAh
            Стилус: ${if (stylus) "В комплекте" else "Нет"}
            Клавиатура: ${if (keyboard) "Поддерживается" else "Нет"}
            Цена: ${price}$
        """.trimIndent()
    }
}

data class FoldablePhone(
    val model: String,
    val foldedScreen: Double,
    val unfoldedScreen: Double,
    val battery: Int,
    val foldType: String,
    val price: Double
) {
    override fun toString(): String {
        return """
            Модель: $model
            Экран сложенный: ${foldedScreen}"
            Экран развернутый: ${unfoldedScreen}"
            Батарея: ${battery}mAh
            Тип складывания: $foldType
            Цена: ${price}$
        """.trimIndent()
    }
}

// Класс для Одиночки
class AppSettings private constructor() {
    private var theme: String = "Light"
    private var language: String = "en"
    private var notificationsEnabled: Boolean = true

    companion object {
        private var instance: AppSettings? = null

        fun getInstance(): AppSettings {
            if (instance == null) {
                instance = AppSettings()
            }
            return instance!!
        }
    }

    fun setTheme(theme: String) { this.theme = theme }
    fun setLanguage(language: String) { this.language = language }
    fun setNotificationsEnabled(enabled: Boolean) { this.notificationsEnabled = enabled }

    override fun toString(): String {
        return "Theme: $theme, Language: $language, Notifications: $notificationsEnabled"
    }
}
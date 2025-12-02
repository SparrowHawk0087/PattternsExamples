package com.patterns

// Поведенческие паттерны
object BehavioralPatterns {

    // 1. Цепочка обязанностей (Chain of Responsibility)
    fun chainOfResponsibilityExample() {
        println("\n=== Цепочка обязанностей (Chain of Responsibility) ===")
        println("Пример: системы заказов в небольшой кондитерской")

        val orderSystem = OrderSystem()

        println("\n=== Заказ 1: Постоянный клиент, маленький заказ ===")
        orderSystem.processOrder(
            Order(
                customerType = "Постоянный клиент",
                product = "торт",
                quantity = 1,
                price = 3000.0
            )
        )

        println("\n=== Заказ 2: VIP клиент, большой заказ ===")
        orderSystem.processOrder(
            Order(
                customerType = "VIP клиент",
                product = "пирожное",
                quantity = 100,
                price = 50.0
            )
        )

        println("\n=== Заказ 3: Новый клиент, недостаточно товара ===")
        orderSystem.processOrder(
            Order(
                customerType = "Новый клиент",
                product = "печенье",
                quantity = 150,
                price = 30.0
            )
        )
    }

    // 2. Команда (Command)
    fun commandExample() {
        println("\n=== Команда (Command) ===")
        println("Пример: GitHub desktop с множеством кнопок")

        println("\n=== GitHub Desktop Симуляция ===")

        val gitController = GitController()

        println("\n🖱️ Нажата кнопка: Add File")
        val addFileCommand = AddFileCommand("Main.kt")
        addFileCommand.execute()

        println("\n🖱️ Нажата кнопка: Commit")
        val commitCommand = CommitCommand("Добавлен основной файл", "main")
        commitCommand.execute()

        println("\n🖱️ Нажата кнопка: Checkout to develop")
        val checkoutCommand = CheckoutCommand("develop")
        checkoutCommand.execute()

        println("\n=== Выполнение макроса команд ===")
        val macro = CommandMacro()
        macro.addCommand(addFileCommand)
        macro.addCommand(commitCommand)
        macro.addCommand(PushCommand("develop"))
        macro.executeAll()

        println("\n=== История изменений ===")
        gitController.printHistory()
    }

    // 3. Итератор (Iterator)
    fun iteratorExample() {
        println("\n=== Итератор (Iterator) ===")
        println("Пример: социальный граф в мобильном приложении")

        val userProfile = UserProfile("Алексей")

        userProfile.addAchievement(Achievement("Первый квиз", "2024-01-15", 10))
        userProfile.addAchievement(Achievement("Мастер спорта", "2024-02-20", 100))
        userProfile.addAchievement(Achievement("Быстрый ум", "2024-03-10", 50))
        userProfile.addAchievement(Achievement("Эксперт", "2024-03-25", 75))

        userProfile.addQuizResult(QuizResult("История Древнего Рима", "История", 8, 10))
        userProfile.addQuizResult(QuizResult("Программирование на Kotlin", "Программирование", 9, 10))
        userProfile.addQuizResult(QuizResult("Вторая мировая война", "История", 7, 10))
        userProfile.addQuizResult(QuizResult("Алгоритмы и структуры данных", "Программирование", 10, 10))
        userProfile.addQuizResult(QuizResult("Философия Аристотеля", "Философия", 6, 10))

        println("\n=== Достижения пользователя ${userProfile.name} ===")
        val achievementIterator = userProfile.createAchievementIterator()
        while (achievementIterator.hasNext()) {
            println(achievementIterator.next())
        }

        println("\n=== Все квизы пользователя ===")
        val quizIterator = userProfile.createQuizIterator()
        while (quizIterator.hasNext()) {
            println(quizIterator.next())
        }

        println("\n=== Квизы по категории 'История' ===")
        val historyIterator = userProfile.createCategoryIterator("История")
        while (historyIterator.hasNext()) {
            println(historyIterator.next())
        }

        println("\n=== Последние 2 достижения ===")
        val recentAchievements = userProfile.getRecentAchievements(2)
        recentAchievements.forEach { println(it) }

        println("\n=== Использование в for-loop ===")
        for (quiz in userProfile) {
            println("📝 ${quiz.title}")
        }
    }

    // 4. Посредник (Mediator)
    fun mediatorExample() {
        println("\n=== Посредник (Mediator) ===")
        println("Пример: система разных объектов в морском порту")

        println("\n=== Управление морским портом ===")

        val port = PortMediator()

        val titanic = Ship("Титаник", port)
        val aurora = Ship("Аврора", port)
        val crane1 = Crane("Кран-A1", port)
        val crane2 = Crane("Кран-B2", port)
        val warehouse = Warehouse("Основной склад", port)
        val tugboat = Tugboat("Буксир-1", port)

        port.register(titanic)
        port.register(aurora)
        port.register(crane1)
        port.register(crane2)
        port.register(warehouse)
        port.register(tugboat)

        println("\n=== Прибытие корабля ===")
        titanic.send("Получатель не указан", "Прибыл в порт")

        println("\n=== Назначение крана ===")
        titanic.send("Кран-A1", "Нужен кран для разгрузки")

        println("\n=== Разгрузка ===")
        crane1.send("Титаник", "Готов к разгрузке")
        titanic.send("Основной склад", "Разгрузить 50 единиц груза")

        println("\n=== Широковещательное сообщение ===")
        port.broadcast("Диспетчерская башня", "Штормовое предупреждение! Усиление ветра до 15 м/с")

        println("\n=== Помощь буксира ===")
        aurora.send("Буксир-1", "Нужен буксир для маневрирования")

        println("\n=== Статус компонентов ===")
        port.printStatus()
    }

    // 5. Снимок (Memento)
    fun mementoExample() {
        println("\n=== Снимок (Memento) ===")
        println("Пример: снимков кодовой базы по аналогии с системой Git")

        println("\n=== Git-like система контроля версий ===")

        val versionControl = VersionControlSystem()
        val file = CodeFile("Main.kt")

        println("\n📝 Файл 'Main.kt' изменен")
        file.content = "fun main() {\n    println(\"Hello, World!\")\n}"
        versionControl.commit(file, "alex", "Initial commit")

        println("\n=== Содержимое файла 'Main.kt' ===")
        file.printContent()

        println("\n➕ В файл 'Main.kt' добавлен текст")
        file.content += "\n\nfun calculateSum(a: Int, b: Int): Int {\n    return a + b\n}"
        versionControl.commit(file, "alex", "Add calculateSum function")

        println("\n➕ В файл 'Main.kt' добавлен текст")
        file.content += "\n\nfun calculateProduct(a: Int, b: Int): Int {\n    return a * b\n}"
        versionControl.commit(file, "alex", "Add calculateProduct function")

        println("\n=== История коммитов ===")
        versionControl.printHistory()

        println("\n=== Отмена последнего коммита ===")
        versionControl.undo(file)

        println("\n=== Содержимое файла 'Main.kt' ===")
        file.printContent()

        println("\n=== Повтор отмененного коммита ===")
        versionControl.redo(file)

        println("\n=== Содержимое файла 'Main.kt' ===")
        file.printContent()

        println("\n=== Переход к первому коммиту ===")
        versionControl.goToCommit(file, 0)

        println("\n=== Создание экспериментальной ветки ===")
        val experimentalFile = CodeFile("Experimental.kt")
        versionControl.goToCommit(experimentalFile, 2)
        experimentalFile.content += "\n\n// Экспериментальное изменение"

        println("Файл создан в экспериментальной ветке")
        println("\n=== Содержимое файла 'Experimental.kt' ===")
        experimentalFile.printContent()
    }

    // 6. Наблюдатель (Observer)
    fun observerExample() {
        println("\n=== Наблюдатель (Observer) ===")
        println("Пример: слушателя состояний в ViewModels в Android Compose")

        println("\n=== Паттерн Наблюдатель в Android Compose ===")

        val viewModel = MainScreenViewModel()

        val mainScreen = ComposableObserver("MainScreen")
        val header = ComposableObserver("Header")
        val contentList = ComposableObserver("ContentList")
        val analytics = AnalyticsObserver()
        val logger = StateLogger()

        viewModel.addObserver(mainScreen)
        viewModel.addObserver(header)
        viewModel.addObserver(contentList)
        viewModel.addObserver(analytics)
        viewModel.addObserver(logger)

        println("\n==================================================")
        println("1. Начинаем загрузку данных...")
        viewModel.setState(ScreenState.Loading)

        println("\n==================================================")
        println("2. Загрузка завершена...")
        viewModel.setState(ScreenState.DataLoaded(listOf("Элемент 1", "Элемент 2", "Элемент 3", "Элемент 4", "Элемент 5")))

        println("\n==================================================")
        println("3. Произошла ошибка...")
        viewModel.setState(ScreenState.Error("Сетевое соединение потеряно"))

        println("\n==================================================")
        println("4. Очищаем данные...")
        viewModel.setState(ScreenState.Empty)

        println("\n==================================================")
        println("5. Удаляем наблюдателя Header...")
        viewModel.removeObserver(header)

        println("\n6. Загружаем новые данные...")
        viewModel.setState(ScreenState.DataLoaded(listOf("Новый элемент")))

        println("\n=== Лог аналитики ===")
        analytics.printLog()

        println("\n==================================================")
        println("Текущее состояние ViewModel:")
        println(viewModel.getCurrentState())
    }

    // 7. Состояние (State)
    fun stateExample() {
        println("\n=== Состояние (State) ===")
        println("Пример: система состояний UI для экранов в Android приложении")

        println("\n=== Паттерн Состояние для UI в Android ===")
        println("\n=== Простая версия ===")

        val simpleUI = SimpleUIState()
        simpleUI.showContent()
        simpleUI.showLoading()
        simpleUI.showError()
        simpleUI.showEmpty()

        println("\n=== Умная версия с историей ===")
        val smartUI = SmartUIState()

        println("\n🎨 Обновление UI для состояния: Empty")
        smartUI.transitionTo(EmptyState())

        println("\n👆 Пользователь нажал 'Обновить'")
        smartUI.transitionTo(LoadingState())

        println("\n🔄 Переход: Loading → Content")
        smartUI.transitionTo(ContentState())

        println("\n💥 Имитация ошибки")
        smartUI.transitionTo(ErrorState())

        println("\n👆 Пользователь нажал 'Обновить'")
        smartUI.transitionTo(LoadingState())

        println("\n🔄 Переход: Loading → Content")
        smartUI.transitionTo(ContentState())

        println("\n🗑️ Пользователь очистил данные")
        smartUI.transitionTo(EmptyState())

        println("\n=== Возврат к предыдущему состоянию ===")
        smartUI.goBack()
        smartUI.goBack()

        println("\n==================================================")
        println("Симуляция реального сценария:")

        println("\n1. Пользователь открывает экран")
        val realUI = SmartUIState()
        realUI.transitionTo(EmptyState())

        println("\n2. Начинается автоматическая загрузка")
        realUI.transitionTo(LoadingState())

        println("\n3. Загрузка успешна")
        realUI.transitionTo(ContentState())

        println("\n4. Пользователь делает pull-to-refresh")
        realUI.transitionTo(LoadingState())
        realUI.transitionTo(ContentState())

        println("\n5. Пользователь нажимает 'Назад'")
        realUI.goBack()
        realUI.goBack()
    }

    // 8. Стратегия (Strategy)
    fun strategyExample() {
        println("\n=== Стратегия (Strategy) - Поведенческий паттерн ===")
        println("Пример: система оплаты в интернет-магазине")

        val paymentSystem = PaymentSystem()

        println("\nОплата 1500.0 руб. с помощью кредитной карты 1234-5678-9012-3456.")
        paymentSystem.setPaymentStrategy(CreditCardPayment("1234-5678-9012-3456"))
        paymentSystem.processPayment(1500.0)

        println("\n-- Новая покупка --")

        println("\nОплата 299.99 руб. в криптовалюте на кошелек 1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa.")
        paymentSystem.setPaymentStrategy(CryptoPayment("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa"))
        paymentSystem.processPayment(299.99)
    }

    // 9. Шаблонный метод (Template Method)
    fun templateMethodExample() {
        println("\n=== Шаблонный метод (Template Method) ===")
        println("Пример: система отчетов")

        println("\n=== Паттерн Шаблонный метод для системы отчетов ===")

        println("\n============================================================")
        println("Генерация отчета: SalesReport")
        println("============================================================")

        val salesReport = SalesReport()
        salesReport.generateReport()

        println("\n============================================================")
        println("Генерация отчета: EmployeePerformanceReport")
        println("============================================================")

        val employeeReport = EmployeePerformanceReport()
        employeeReport.generateReport()

        println("\n============================================================")
        println("Генерация отчета: FinancialReport")
        println("============================================================")

        val financialReport = FinancialReport()
        financialReport.generateReport()

        println("\n============================================================")
        println("Детальная демонстрация EmployeePerformanceReport")
        println("============================================================")

        val detailedReport = EmployeePerformanceReport()
        detailedReport.generateDetailedReport()
    }

    // 10. Посетитель (Visitor)
    fun visitorExample() {
        println("\n=== Посетитель (Visitor) - Поведенческий паттерн ===")
        println("Пример: Документ состоит из различных элементов")

        println("\n-- HTML Экспорт --")
        val document = Document()
        document.addElement(Header("Мой красивый документ"))
        document.addElement(Paragraph("Это первый абзац текста."))
        document.addElement(Image("diagram.png"))
        document.addElement(Paragraph("А это второй абзац."))

        val htmlExporter = HTMLExportVisitor()
        document.accept(htmlExporter)

        println("\n-- Проверка Орфографии --")
        val spellChecker = SpellCheckVisitor()
        document.accept(spellChecker)
    }
}

// Классы для Цепочки обязанностей
data class Order(
    val customerType: String,
    val product: String,
    val quantity: Int,
    val price: Double
)

abstract class OrderHandler {
    protected var next: OrderHandler? = null

    fun setNext(handler: OrderHandler): OrderHandler {
        this.next = handler
        return handler
    }

    abstract fun handle(order: Order): Boolean
}

class StockCheckHandler : OrderHandler() {
    private val stock = mapOf(
        "торт" to 10,
        "пирожное" to 50,
        "печенье" to 100
    )

    override fun handle(order: Order): Boolean {
        println("\n📦 Проверка наличия: ${order.product}...")

        val available = stock[order.product] ?: 0
        if (available >= order.quantity) {
            println("✅ Товар в наличии")
            return next?.handle(order) ?: true
        } else {
            println("❌ Недостаточно товара '${order.product}' на складе. Доступно: $available")
            return false
        }
    }
}

class PriceCalculationHandler : OrderHandler() {
    override fun handle(order: Order): Boolean {
        println("💰 Расчет стоимости...")

        var total = order.price * order.quantity
        when (order.customerType) {
            "Постоянный клиент" -> {
                total *= 0.9
                println("Применена скидка 10% для постоянного клиента")
            }
            "VIP клиент" -> {
                total *= 0.8
                println("Применена скидка 20% для VIP клиента")
            }
        }

        println("Итоговая стоимость: ${"%.2f".format(total)} руб.")
        return next?.handle(order) ?: true
    }
}

class ManagerApprovalHandler : OrderHandler() {
    override fun handle(order: Order): Boolean {
        println("👔 Согласование менеджером...")

        if (order.quantity > 50 || order.price * order.quantity > 100000) {
            println("✅ Заказ согласован менеджером")
            return next?.handle(order) ?: true
        } else {
            println("✅ Заказ не требует согласования менеджера")
            return next?.handle(order) ?: true
        }
    }
}

class PaymentHandler : OrderHandler() {
    override fun handle(order: Order): Boolean {
        println("💳 Обработка оплаты...")
        println("✅ Платеж обработан успешно")

        println("Результат: 🎉 Заказ оформлен! Стоимость: ${order.price * order.quantity} руб.")
        return true
    }
}

class OrderSystem {
    private val chain: OrderHandler

    init {
        val stockCheck = StockCheckHandler()
        val priceCalc = PriceCalculationHandler()
        val managerApproval = ManagerApprovalHandler()
        val payment = PaymentHandler()

        stockCheck.setNext(priceCalc).setNext(managerApproval).setNext(payment)
        chain = stockCheck
    }

    fun processOrder(order: Order) {
        chain.handle(order)
    }
}

// Классы для Команды
interface Command {
    fun execute()
    fun undo()
}

class AddFileCommand(private val filename: String) : Command {
    override fun execute() {
        println("Команда: Добавить файл $filename")
        println("➕ Файл '$filename' добавлен в stage area")
    }

    override fun undo() {
        println("❌ Файл '$filename' удален из stage area")
    }
}

class CommitCommand(private val message: String, private val branch: String) : Command {
    override fun execute() {
        println("Команда: Коммит: $message")
        println("✅ Коммит создан: '$message' на ветке '$branch'")
    }

    override fun undo() {
        println("❌ Коммит отменен: '$message'")
    }
}

class CheckoutCommand(private val branch: String) : Command {
    override fun execute() {
        println("Команда: Переключение на ветку $branch")
        println("🌿 Переключение с ветки 'main' на ветку '$branch'")
    }

    override fun undo() {
        println("🌿 Возврат к предыдущей ветке")
    }
}

class PushCommand(private val branch: String) : Command {
    override fun execute() {
        println("📤 Отправка изменений в ветку '$branch' на удаленный репозиторий...")
        println("Изменения отправлены успешно")
    }

    override fun undo() {
        println("❌ Отправка отменена")
    }
}

class CommandMacro {
    private val commands = mutableListOf<Command>()

    fun addCommand(command: Command) {
        commands.add(command)
    }

    fun executeAll() {
        commands.forEach { it.execute() }
    }

    fun undoAll() {
        commands.reversed().forEach { it.undo() }
    }
}

class GitController {
    fun printHistory() {
        println("Текущая ветка: develop")
        println("Коммиты: [[main] Добавлен основной файл, [develop] Добавлен основной файл]")
    }
}

// Классы для Итератора
data class Achievement(
    val title: String,
    val date: String,
    val points: Int
) {
    override fun toString(): String {
        return "🏆 $title: Пройден первый квиз\nДата: $date, Очки: $points"
    }
}

data class QuizResult(
    val title: String,
    val category: String,
    val score: Int,
    val maxScore: Int
) {
    override fun toString(): String {
        return "📝 $title [$category]\nРезультат: $score/$maxScore"
    }
}

class UserProfile(val name: String) : Iterable<QuizResult> {
    private val achievements = mutableListOf<Achievement>()
    private val quizResults = mutableListOf<QuizResult>()

    fun addAchievement(achievement: Achievement) {
        achievements.add(achievement)
    }

    fun addQuizResult(quizResult: QuizResult) {
        quizResults.add(quizResult)
    }

    fun createAchievementIterator(): Iterator<Achievement> {
        return achievements.iterator()
    }

    fun createQuizIterator(): Iterator<QuizResult> {
        return quizResults.iterator()
    }

    fun createCategoryIterator(category: String): Iterator<QuizResult> {
        return quizResults.filter { it.category == category }.iterator()
    }

    fun getRecentAchievements(count: Int): List<Achievement> {
        return achievements.takeLast(count).reversed()
    }

    override fun iterator(): Iterator<QuizResult> {
        return quizResults.iterator()
    }
}

// Классы для Посредника
interface PortComponent {
    val name: String
    fun receive(sender: String, message: String)
    fun getStatus(): String
}

class PortMediator {
    private val components = mutableMapOf<String, PortComponent>()

    fun register(component: PortComponent) {
        components[component.name] = component
        println("🚢 ${component.name} зарегистрирован в диспетчерской")
    }

    fun send(sender: String, receiver: String, message: String) {
        println("📡 Диспетчерская: Передача от $sender к $receiver")
        components[receiver]?.receive(sender, message)
            ?: println("❌ $sender: Получатель '$receiver' не найден")
    }

    fun broadcast(sender: String, message: String) {
        println("📢 Диспетчерская: Широковещательное сообщение от $sender")
        components.values.forEach { it.receive(sender, message) }
    }

    fun printStatus() {
        components.values.forEach { println("${it.name}: ${it.getStatus()}") }
    }
}

class Ship(
    override val name: String,
    private val mediator: PortMediator
) : PortComponent {

    override fun receive(sender: String, message: String) {
        println("🛳️ $name получил от $sender: $message")
    }

    override fun getStatus(): String {
        return "Корабль: В ожидании"
    }

    fun send(receiver: String, message: String) {
        println("\n🛳️ $name отправляет: '$message'")
        mediator.send(name, receiver, message)
    }
}

class Crane(
    override val name: String,
    private val mediator: PortMediator
) : PortComponent {

    override fun receive(sender: String, message: String) {
        println("🏗️ $name получил от $sender: $message")
    }

    override fun getStatus(): String {
        return "Кран: Свободен"
    }

    fun send(receiver: String, message: String) {
        println("\n🏗️ $name отправляет: '$message'")
        mediator.send(name, receiver, message)
    }
}

class Warehouse(
    override val name: String,
    private val mediator: PortMediator
) : PortComponent {

    private var cargo = 0

    override fun receive(sender: String, message: String) {
        println("🏭 $name получил от $sender: $message")
        if (message.contains("Разгрузить")) {
            cargo += 50
        }
    }

    override fun getStatus(): String {
        return "Склад: $cargo/500"
    }
}

class Tugboat(
    override val name: String,
    private val mediator: PortMediator
) : PortComponent {

    override fun receive(sender: String, message: String) {
        println("🚤 $name получил от $sender: $message")
    }

    override fun getStatus(): String {
        return "Буксир: Активен"
    }
}

// Классы для Снимка
class CodeFile(val filename: String) {
    var content: String = ""
        set(value) {
            field = value
            lastModified = System.currentTimeMillis()
        }

    private var lastModified: Long = System.currentTimeMillis()

    fun createMemento(): FileMemento {
        return FileMemento(content, lastModified)
    }

    fun restore(memento: FileMemento) {
        content = memento.content
        lastModified = memento.timestamp
        println("⏪ Файл '$filename' восстановлен из снимка")
    }

    fun printContent() {
        println(content)
        println("Размер: ${content.length} символов")
        println("Последнее изменение: ${java.time.Instant.ofEpochMilli(lastModified)}")
    }
}

data class FileMemento(
    val content: String,
    val timestamp: Long
)

data class Commit(
    val id: String,
    val author: String,
    val timestamp: Long,
    val message: String,
    val preview: String,
    val memento: FileMemento
)

class VersionControlSystem {
    private val history = mutableListOf<Commit>()
    private var currentIndex = -1

    fun commit(file: CodeFile, author: String, message: String) {
        val memento = file.createMemento()
        val commit = Commit(
            id = "commit_${System.currentTimeMillis()}",
            author = author,
            timestamp = System.currentTimeMillis(),
            message = message,
            preview = file.content.take(50) + (if (file.content.length > 50) "..." else ""),
            memento = memento
        )

        history.add(commit)
        currentIndex = history.size - 1

        println("✅ Создан коммит: Commit ${commit.id} by ${commit.author} at ${java.time.Instant.ofEpochMilli(commit.timestamp)}")
        println("Сообщение: ${commit.message}")
        println("Превью кода: ${commit.preview}")
    }

    fun undo(file: CodeFile): Boolean {
        if (currentIndex > 0) {
            currentIndex--
            file.restore(history[currentIndex].memento)
            return true
        }
        return false
    }

    fun redo(file: CodeFile): Boolean {
        if (currentIndex < history.size - 1) {
            currentIndex++
            file.restore(history[currentIndex].memento)
            return true
        }
        return false
    }

    fun goToCommit(file: CodeFile, index: Int): Boolean {
        if (index in 0 until history.size) {
            currentIndex = index
            file.restore(history[index].memento)
            return true
        }
        return false
    }

    fun printHistory() {
        history.forEachIndexed { index, commit ->
            val prefix = if (index == currentIndex) "➤ " else ""
            println("${prefix}${index + 1}. Commit ${commit.id} by ${commit.author} at ${java.time.Instant.ofEpochMilli(commit.timestamp)}")
            println("   ${commit.message}")
            println("   Код: ${commit.preview}")
        }
    }
}

// Классы для Наблюдателя
sealed class ScreenState {
    object Empty : ScreenState()
    object Loading : ScreenState()
    data class DataLoaded(val items: List<String>) : ScreenState()
    data class Error(val message: String) : ScreenState()
}

interface Observer {
    fun update(state: ScreenState)
}

class MainScreenViewModel {
    private val observers = mutableListOf<Observer>()
    private var currentState: ScreenState = ScreenState.Empty

    fun addObserver(observer: Observer) {
        observers.add(observer)
        println("👀 Добавлен наблюдатель: ${observer::class.simpleName}")
        observer.update(currentState)
    }

    fun removeObserver(observer: Observer) {
        observers.remove(observer)
        println("🚫 Удален наблюдатель: ${observer::class.simpleName}")
    }

    fun setState(state: ScreenState) {
        println("\n🔄 Изменение состояния ViewModel 'Главный экран':")
        println("Было: ${describeState(currentState)}")
        println("Стало: ${describeState(state)}")

        currentState = state
        notifyObservers()
    }

    private fun notifyObservers() {
        observers.forEach { it.update(currentState) }
    }

    private fun describeState(state: ScreenState): String {
        return when (state) {
            is ScreenState.Empty -> "Экран: Главный экран"
            is ScreenState.Loading -> "Экран: Главный экран"
            is ScreenState.DataLoaded -> "Экран: Главный экран"
            is ScreenState.Error -> "Экран: Главный экран"
        }
    }

    fun getCurrentState(): String {
        return when (currentState) {
            is ScreenState.Empty -> "Экран: Главный экран\nЗагрузка: false\nДанных: 0 элементов\nОшибка: Нет"
            is ScreenState.Loading -> "Экран: Главный экран\nЗагрузка: true\nДанных: 0 элементов\nОшибка: Нет"
            is ScreenState.DataLoaded -> "Экран: Главный экран\nЗагрузка: false\nДанных: ${(currentState as ScreenState.DataLoaded).items.size} элементов\nОшибка: Нет"
            is ScreenState.Error -> "Экран: Главный экран\nЗагрузка: false\nДанных: 0 элементов\nОшибка: ${(currentState as ScreenState.Error).message}"
        }
    }
}

class ComposableObserver(private val name: String) : Observer {
    override fun update(state: ScreenState) {
        println("\n🎨 Composable '$name' получил обновление состояния:")
        when (state) {
            is ScreenState.Empty -> {
                println("Экран: Главный экран")
                println("Загрузка: false")
                println("Данных: 0 элементов")
                println("Ошибка: Нет")
                println("Время: ${java.time.Instant.now()}")
                println("📭 Отображаю пустое состояние")
            }
            is ScreenState.Loading -> {
                println("Экран: Главный экран")
                println("Загрузка: true")
                println("Данных: 0 элементов")
                println("Ошибка: Нет")
                println("Время: ${java.time.Instant.now()}")
                println("🌀 Отображаю индикатор загрузки...")
            }
            is ScreenState.DataLoaded -> {
                println("Экран: Главный экран")
                println("Загрузка: false")
                println("Данных: ${state.items.size} элементов")
                println("Ошибка: Нет")
                println("Время: ${java.time.Instant.now()}")
                println("📊 Отображаю ${state.items.size} элементов данных")
                state.items.take(3).forEachIndexed { index, item ->
                    println("${index + 1}. $item")
                }
                if (state.items.size > 3) {
                    println("... и еще ${state.items.size - 3} элементов")
                }
            }
            is ScreenState.Error -> {
                println("Экран: Главный экран")
                println("Загрузка: false")
                println("Данных: 0 элементов")
                println("Ошибка: ${state.message}")
                println("Время: ${java.time.Instant.now()}")
                println("❌ Отображаю ошибку: ${state.message}")
            }
        }
    }
}

class AnalyticsObserver : Observer {
    private val log = mutableListOf<String>()

    override fun update(state: ScreenState) {
        val event = when (state) {
            is ScreenState.Empty -> "SCREEN_EMPTY"
            is ScreenState.Loading -> "SCREEN_LOADING"
            is ScreenState.DataLoaded -> "SCREEN_DATA_LOADED"
            is ScreenState.Error -> "SCREEN_ERROR"
        }

        log.add("${java.time.Instant.now()} - $event: Главный экран")
        println("📊 Analytics: Записан event '$event' для экрана 'Главный экран'")
    }

    fun printLog() {
        log.forEach { println(it) }
    }
}

class StateLogger : Observer {
    override fun update(state: ScreenState) {
        println("📝 Logger: Состояние экрана 'Главный экран' изменено")
        when (state) {
            is ScreenState.Empty -> {
                println("Данные: 0 элементов")
                println("Ошибка: Нет")
                println("Загрузка: false")
            }
            is ScreenState.Loading -> {
                println("Данные: 0 элементов")
                println("Ошибка: Нет")
                println("Загрузка: true")
            }
            is ScreenState.DataLoaded -> {
                println("Данные: ${state.items.size} элементов")
                println("Ошибка: Нет")
                println("Загрузка: false")
            }
            is ScreenState.Error -> {
                println("Данные: 0 элементов")
                println("Ошибка: ${state.message}")
                println("Загрузка: false")
            }
        }
    }
}

// Классы для Состояния
interface UIState {
    fun render()
    fun handleUserAction(action: String): UIState
}

class EmptyState : UIState {
    override fun render() {
        println("Показываю пустой экран")
    }

    override fun handleUserAction(action: String): UIState {
        return when (action) {
            "refresh" -> LoadingState()
            else -> this
        }
    }
}

class LoadingState : UIState {
    override fun render() {
        println("Показываю индикатор загрузки...")
    }

    override fun handleUserAction(action: String): UIState {
        return when (action) {
            "success" -> ContentState()
            "error" -> ErrorState()
            else -> this
        }
    }
}

class ContentState : UIState {
    override fun render() {
        println("📊 Отображение контента:")
        println("1. Данные 1")
        println("2. Данные 2")
        println("3. Данные 3")
    }

    override fun handleUserAction(action: String): UIState {
        return when (action) {
            "error" -> ErrorState()
            "clear" -> EmptyState()
            "refresh" -> LoadingState()
            else -> this
        }
    }
}

class ErrorState : UIState {
    override fun render() {
        println("Показываю сообщение об ошибке")
    }

    override fun handleUserAction(action: String): UIState {
        return when (action) {
            "retry" -> LoadingState()
            else -> this
        }
    }
}

class SimpleUIState {
    private var state: UIState = EmptyState()

    fun showContent() {
        state = ContentState()
        state.render()
    }

    fun showLoading() {
        state = LoadingState()
        println("⏳ Перехожу в состояние загрузки...")
        state.render()
    }

    fun showError() {
        state = ErrorState()
        println("❌ Ошибка в контенте: Ошибка сети")
        state.render()
    }

    fun showEmpty() {
        state = EmptyState()
        println("🗑️ Очищаю контент...")
        state.render()
    }
}

class SmartUIState {
    private var currentState: UIState = EmptyState()
    private val stateHistory = mutableListOf<UIState>()

    fun transitionTo(state: UIState) {
        stateHistory.add(currentState)
        println("📋 История состояний: ${stateHistory.map { it::class.simpleName }}")
        println("🔄 Переход: ${currentState::class.simpleName} → ${state::class.simpleName}")

        currentState = state
        println("🎨 Обновление UI для состояния: ${state::class.simpleName}")
        state.render()
    }

    fun goBack() {
        if (stateHistory.isNotEmpty()) {
            currentState = stateHistory.removeAt(stateHistory.size - 1)
            println("🎨 Обновление UI для состояния: ${currentState::class.simpleName}")
            currentState.render()
        }
    }
}

// Классы для Стратегии
interface PaymentStrategy {
    fun pay(amount: Double): String
}

class CreditCardPayment(private val cardNumber: String) : PaymentStrategy {
    override fun pay(amount: Double): String {
        return "Оплата $amount руб. кредитной картой $cardNumber прошла успешно."
    }
}

class PayPalPayment(private val email: String) : PaymentStrategy {
    override fun pay(amount: Double): String {
        return "Оплата $amount руб. через PayPal аккаунт $email прошла успешно."
    }
}

class CryptoPayment(private val wallet: String) : PaymentStrategy {
    override fun pay(amount: Double): String {
        return "Оплата $amount руб. в криптовалюте на кошелек $wallet прошла успешно."
    }
}

class PaymentSystem {
    private var paymentStrategy: PaymentStrategy? = null

    fun setPaymentStrategy(strategy: PaymentStrategy) {
        this.paymentStrategy = strategy
    }

    fun processPayment(amount: Double) {
        val result = paymentStrategy?.pay(amount) ?: "Способ оплаты не выбран"
        println(result)
    }
}

// Классы для Шаблонного метода
abstract class Report {
    fun generateReport() {
        prepareData()
        generateHeader()
        generateBody()
        generateFooter()
        printReport()
    }

    fun generateDetailedReport() {
        println("1. Метаданные: Генератор: ${this::class.simpleName}, Время: ${java.time.Instant.now()}")
        println("2. Валидация данных: ✅ Успешно")
        println("3. Сгенерированный отчет:")
        generateReport()
    }

    protected abstract fun prepareData()
    protected abstract fun generateHeader()
    protected abstract fun generateBody()
    protected abstract fun generateFooter()

    protected open fun printReport() {
        println("\n📋 Метаданные: Генератор: ${this::class.simpleName}, Время: ${java.time.Instant.now()}")
    }
}

class SalesReport : Report() {
    override fun prepareData() {
        // Подготовка данных о продажах
    }

    override fun generateHeader() {
        println("\n==============================")
        println("ОТЧЕТ О ПРОДАЖАХ")
        println("==============================")
        println("Период: Январь - Март 2024")
        println("Компания: ООО \"Ромашка\"")
    }

    override fun generateBody() {
        println("\nДАННЫЕ О ПРОДАЖАХ:")
        println("==============================")
        println("• Январь: 150,000 руб.")
        println("• Февраль: 180,000 руб.")
        println("• Март: 220,000 руб.")
        println("\nИТОГО: 550,000 руб.")
        println("СРЕДНЕЕ: 183,333 руб./мес.")
    }

    override fun generateFooter() {
        println("\n==============================")
        println("Подпись руководителя: _____________________")
        println("Дата формирования: ${java.time.LocalDate.now()}")
        println("==============================")
    }

    override fun printReport() {
        super.printReport()
        println("-- Страница 1 из 1 --")
    }
}

class EmployeePerformanceReport : Report() {
    override fun prepareData() {
        // Подготовка данных о сотрудниках
    }

    override fun generateHeader() {
        println("\n╔══════════════════════════════╗")
        println("║ ОЦЕНКА ЭФФЕКТИВНОСТИ ║")
        println("║ СОТРУДНИКОВ ║")
        println("╚══════════════════════════════╝")
        println("Квартал: Q1 2024")
        println("Отдел: Разработка")
    }

    override fun generateBody() {
        println("\n════════════════════════════════════════")
        println("Сотрудник: Иванов И.И.")
        println("Оценки: 8, 9, 7, 8, 9")
        println("Средняя: 8.20")
        println("Максимум: 9")
        println("Минимум: 7")
        println("Уровень: Хорошо ★★★★☆")

        println("\n════════════════════════════════════════")
        println("Сотрудник: Петров П.П.")
        println("Оценки: 6, 7, 8, 7, 6")
        println("Средняя: 6.80")
        println("Максимум: 8")
        println("Минимум: 6")
        println("Уровень: Требует улучшения ★★☆☆☆")

        println("\n════════════════════════════════════════")
        println("Сотрудник: Сидорова С.С.")
        println("Оценки: 9, 9, 10, 9, 9")
        println("Средняя: 9.20")
        println("Максимум: 10")
        println("Минимум: 9")
        println("Уровень: Отлично ★★★★★")
    }

    override fun generateFooter() {
        println("\nИТОГИ:")
        println("• Всего сотрудников: 3")
        println("• Средняя оценка по отделу: 8.07")
        println("• Лучший показатель: Сидорова С.С.")
        println("\nОтчет сгенерирован автоматически.")
        println("⚡ КОНФИДЕНЦИАЛЬНО ⚡")
    }
}

class FinancialReport : Report() {
    override fun prepareData() {
        // Подготовка финансовых данных
    }

    override fun generateHeader() {
        println("\n░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░")
        println("░ ФИНАНСОВЫЙ ОТЧЕТ ░")
        println("░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░")
        println("Год: 2024")
        println("Валюта: RUB")
    }

    override fun generateBody() {
        println("\nДОХОДЫ:")
        println("• Продажи продукции: 5,200,000 руб.")
        println("• Услуги: 1,800,000 руб.")
        println("• Инвестиции: 400,000 руб.")

        println("\nРАСХОДЫ:")
        println("• Зарплаты: 3,500,000 руб.")
        println("• Аренда: 600,000 руб.")
        println("• Налоги: 900,000 руб.")
        println("• Маркетинг: 300,000 руб.")

        println("\nБАЛАНС:")
        println("• Общий доход: 7,400,000 руб.")
        println("• Общий расход: 5,300,000 руб.")
        println("• Чистая прибыль: 2,100,000 руб.")
        println("• Рентабельность: 28.4%")
    }

    override fun generateFooter() {
        println("\nАУДИТОРСКОЕ ЗАКЛЮЧЕНИЕ:")
        println("Отчет соответствует требованиям МСФО.")
        println("Проверено: ${java.time.LocalDate.now()}")
        println("\nГенеральный директор")
        println("_____________________ /А.Б. Смирнов/")
    }
}

// Классы для Посетителя
interface DocumentElement {
    fun accept(visitor: DocumentVisitor)
}

class Header(private val text: String) : DocumentElement {
    override fun accept(visitor: DocumentVisitor) {
        visitor.visit(this)
    }

    fun getText() = text
}

class Paragraph(private val text: String) : DocumentElement {
    override fun accept(visitor: DocumentVisitor) {
        visitor.visit(this)
    }

    fun getText() = text
}

class Image(private val src: String) : DocumentElement {
    override fun accept(visitor: DocumentVisitor) {
        visitor.visit(this)
    }

    fun getSrc() = src
}

interface DocumentVisitor {
    fun visit(header: Header)
    fun visit(paragraph: Paragraph)
    fun visit(image: Image)
}

class HTMLExportVisitor : DocumentVisitor {
    override fun visit(header: Header) {
        println("<h1>${header.getText()}</h1>")
    }

    override fun visit(paragraph: Paragraph) {
        println("<p>${paragraph.getText()}</p>")
    }

    override fun visit(image: Image) {
        println("<img src=\"${image.getSrc()}\">")
    }
}

class SpellCheckVisitor : DocumentVisitor {
    override fun visit(header: Header) {
        println("Проверка орфографии в заголовке: '${header.getText()}'")
    }

    override fun visit(paragraph: Paragraph) {
        println("Проверка орфографии в параграфе: '${paragraph.getText()}'")
    }

    override fun visit(image: Image) {
        println("Проверка ссылки на изображение: '${image.getSrc()}' (орфография не проверяется)")
    }
}

class Document {
    private val elements = mutableListOf<DocumentElement>()

    fun addElement(element: DocumentElement) {
        elements.add(element)
    }

    fun accept(visitor: DocumentVisitor) {
        elements.forEach { it.accept(visitor) }
    }
}
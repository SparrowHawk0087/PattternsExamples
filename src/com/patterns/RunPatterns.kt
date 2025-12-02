package com.patterns

// Функции запуска всех примеров
fun runCreationalPatterns() {
    println("1. Фабричный метод (Factory Method)")
    CreationalPatterns.factoryMethodExample()

    println("\n2. Абстрактная фабрика (Abstract Factory)")
    CreationalPatterns.abstractFactoryExample()

    println("\n3. Строитель (Builder)")
    CreationalPatterns.builderExample()

    println("\n4. Прототип (Prototype)")
    CreationalPatterns.prototypeExample()

    println("\n5. Одиночка (Singleton)")
    CreationalPatterns.singletonExample()
}

fun runStructuralPatterns() {
    println("1. Адаптер (Adapter)")
    StructuralPatterns.adapterExample()

    println("\n2. Мост (Bridge)")
    StructuralPatterns.bridgeExample()

    println("\n3. Компоновщик (Composite)")
    StructuralPatterns.compositeExample()

    println("\n4. Декоратор (Decorator)")
    StructuralPatterns.decoratorExample()

    println("\n5. Фасад (Facade)")
    StructuralPatterns.facadeExample()

    println("\n6. Легковес (Flyweight)")
    StructuralPatterns.flyweightExample()

    println("\n7. Заместитель (Proxy)")
    StructuralPatterns.proxyExample()
}

fun runBehavioralPatterns() {
    println("1. Цепочка обязанностей (Chain of Responsibility)")
    BehavioralPatterns.chainOfResponsibilityExample()

    println("\n2. Команда (Command)")
    BehavioralPatterns.commandExample()

    println("\n3. Итератор (Iterator)")
    BehavioralPatterns.iteratorExample()

    println("\n4. Посредник (Mediator)")
    BehavioralPatterns.mediatorExample()

    println("\n5. Снимок (Memento)")
    BehavioralPatterns.mementoExample()

    println("\n6. Наблюдатель (Observer)")
    BehavioralPatterns.observerExample()

    println("\n7. Состояние (State)")
    BehavioralPatterns.stateExample()

    println("\n8. Стратегия (Strategy)")
    BehavioralPatterns.strategyExample()

    println("\n9. Шаблонный метод (Template Method)")
    BehavioralPatterns.templateMethodExample()

    println("\n10. Посетитель (Visitor)")
    BehavioralPatterns.visitorExample()
}
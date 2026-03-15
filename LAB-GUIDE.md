# Практика 3 — схемы и пояснения к коду

Этот документ помогает понять **логику и структуру** заданий. Диаграммы (Mermaid) и пояснения дополняют комментарии в исходном коде. Сверяйтесь с [страницей курса](https://aliebraheem-fun.github.io/Modern-Programming-Technologies/#/practice3) и с `HINTS.md`.

---

## Часть 1. Ветвление

### Задание 1.1 — Классификация числа

Метод `classify(int)` возвращает строку в зависимости от диапазона. Порядок проверок важен: сначала особые случаи (отрицательное, ноль), затем по величине.

```mermaid
flowchart TD
    Start[number]
    Start --> A{number < 0?}
    A -->|Yes| Neg[отрицательное]
    A -->|No| B{number == 0?}
    B -->|Yes| Zero[ноль]
    B -->|No| C{number >= 1000?}
    C -->|Yes| Big[большое]
    C -->|No| D{number >= 100?}
    D -->|Yes| Three[трёхзначное]
    D -->|No| E{number >= 10?}
    E -->|Yes| Two[двузначное]
    E -->|No| One[однозначное]
```

### Задание 1.2 — Оценка успеваемости (switch)

Два варианта: **классический** `switch` (несколько `case` без `break` дают fall-through) и **стрелочный** (Java 14+) с выражением `switch`. Деление `score / 10` сводит диапазоны к одному значению (9, 8, 7, 6).

```mermaid
flowchart LR
    Score[score]
    Score --> Tier[score/10: 10,9,8,7,6,...]
    Tier --> Classic[getGradeClassic: switch case 10: case 9:]
    Tier --> Arrow[getGradeArrow: case 10, 9 ->]
```

### Задание 1.3 — Pattern matching в switch (Java 17+)

Тип и дополнительное условие (`when`) определяют ветку. Порядок `case`: от более конкретного к общему (например, `Integer i when i > 0` перед `Integer i`).

---

## Часть 2. Циклы

### Задание 2.1 — Таблица умножения

Вложенные циклы: внешний — строка (множитель `i`), внутренний — столбец (множитель `j`). Значение в ячейке = `i * j`.

```mermaid
flowchart LR
    subgraph outer [for i = 1 to 10]
        subgraph inner [for j = 1 to 10]
            Cell[i*j]
        end
    end
```

### Задание 2.2 — Числа Фибоначчи

Итерация хранит два последних значения; каждое следующее = сумма предыдущих. Граничные случаи: F(0)=0, F(1)=1.

```mermaid
flowchart LR
    a[a] --> b[b]
    b --> next[a+b]
    next --> a
```

### Задание 2.4 — Метки outer и search

- **outer:** именует цикл `while`. Команда `continue outer` прерывает внутренний цикл `for` и переходит к **следующей итерации** `while`.
- **search:** именует вложенные `for`. Команда `break search` выходит **из обоих** циклов сразу.

```mermaid
flowchart TD
    subgraph block1 [Блок 1: простое > 100]
        W[while true]
        W --> CheckEven{чётное?}
        CheckEven -->|Да| Inc1[n++; continue]
        CheckEven -->|Нет| For[for d = 3 to sqrt]
        For --> Div{n % d == 0?}
        Div -->|Да| Inc2[n++; continue outer]
        Div -->|Нет| NextD[следующий d]
        NextD --> For
        Div -->|Нет, все d| Break[break: n простое]
    end
    subgraph block3 [Блок 3: поиск в матрице]
        Search[search: for row for col]
        Search --> Found{matrix == target?}
        Found -->|Да| BreakSearch[break search]
    end
```

---

## Часть 3. Наследование и инкапсуляция

### Задание 3.1 — Иерархия транспорта

Базовый абстрактный класс задаёт общее состояние и шаблонные методы; подклассы реализуют `getFuelConsumption()` и `getType()`. Электромобиль одновременно наследует Car и реализует интерфейс Electric.

```mermaid
classDiagram
    direction TB
    class Vehicle {
        <<abstract>>
        -brand
        -model
        -year
        -fuelLevel
        +getFuelConsumption()*
        +getType()*
        +calculateFuelNeeded(double)
        +canTravel(double, double)
    }
    class Car {
        -doors
        -automatic
        +getFuelConsumption()
        +honk()
    }
    class Truck {
        -cargoCapacityTons
        +getFuelConsumption()
    }
    class Electric {
        <<interface>>
        +getBatteryLevel()
        +getRangeKm()
        +charge(double)
    }
    class ElectricCar {
        -batteryLevel
        -maxRangeKm
        +getFuelConsumption()
        +getRangeKm()
        +charge(double)
    }
    Vehicle <|-- Car
    Vehicle <|-- Truck
    Car <|-- ElectricCar
    Electric <|.. ElectricCar
```

### Задание 3.2 — BankAccount (PIN и блокировка)

Поле `pin` не экспонируется наружу (инкапсуляция). Логика снятия: сначала проверка блокировки, затем проверка PIN; при неверном PIN — увеличение счётчика и при 3 попытках — блокировка.

```mermaid
flowchart TD
    W[withdraw]
    W --> Blocked{blocked?}
    Blocked -->|Yes| Refuse[Отказ]
    Blocked -->|No| Pin{validatePin?}
    Pin -->|No| Inc[failedAttempts++]
    Inc --> Three{failedAttempts >= 3?}
    Three -->|Yes| SetBlock[blocked = true]
    Three -->|No| Refuse
    Pin -->|Yes| Reset[failedAttempts = 0]
    Reset --> Amount{amount OK?}
    Amount -->|No| Refuse
    Amount -->|Yes| Deduct[balance -= amount]
```

---

## Часть 4. Полиморфизм

### Задание 4.1 — Перегрузка (overloading)

Один и тот же имя метода `calculateDiscount`, разные списки параметров. Компилятор выбирает метод по типам и количеству аргументов.

```mermaid
flowchart LR
    Call[calculateDiscount(...)]
    Call --> A[price, String]
    Call --> B[price, int]
    Call --> C[price, String, boolean]
    Call --> D[4-я перегрузка]
```

### Задание 4.2 — Иерархия фигур (переопределение)

Базовый абстрактный класс Shape; Circle и Rectangle переопределяют area(), perimeter(), draw(). Square наследует Rectangle и переопределяет только draw().

```mermaid
classDiagram
    direction TB
    class Shape {
        <<abstract>>
        #color
        +area()*
        +perimeter()*
        +draw()*
        +compareArea(Shape)
    }
    class Circle {
        -radius
        +area()
        +perimeter()
        +draw()
    }
    class Rectangle {
        #width
        #height
        +area()
        +perimeter()
        +draw()
    }
    class Square {
        +draw()
    }
    Shape <|-- Circle
    Shape <|-- Rectangle
    Rectangle <|-- Square
```

---

## Часть 5. Зоопарк

Иерархия: Animal (абстрактный) → Herbivore / Predator (абстрактные) → Elephant / Lion. Lion дополнительно реализует Trainable. Zoo хранит список Animal и вызывает полиморфные методы.

```mermaid
classDiagram
    direction TB
    class Animal {
        <<abstract>>
        #name
        #age
        #weight
        #energyLevel
        +eat(int)
        +sleep(int)
        +makeSound()*
    }
    class Herbivore {
        +graze()
    }
    class Predator {
        +hunt()
    }
    class Elephant {
        +makeSound()
        +trumpet()
    }
    class Lion {
        +makeSound()
        +roar()
        +train(String)
        +listCommands()
    }
    class Trainable {
        <<interface>>
        +train(String)
        +listCommands()
    }
    class Zoo {
        -animals
        +addAnimal(Animal)
        +feedAll()
        +makeNoise()
        +getHungryAnimals()
        +findAnimal(String)
    }
    Animal <|-- Herbivore
    Animal <|-- Predator
    Herbivore <|-- Elephant
    Predator <|-- Lion
    Trainable <|.. Lion
    Zoo o-- Animal
```

---

## Как пользоваться этим гайдом

1. Перед тем как писать или менять код, откройте схему соответствующей части — так видна общая структура.
2. Читайте комментарии в самих `.java` файлах: там поясняются параметры, возвращаемые значения и нетривиальные шаги.
3. Запускайте класс с `main` и сверяйте вывод с ожидаемым на странице курса.

Все диаграммы используют английские ключевые слова и имена (как в коде); подписи на русском там, где это пояснение для задания.

# Практика 3: Ветвление, циклы и ООП

Стартовый репозиторий для **Практики 3** курса «Современные технологии программирования».

**Страница курса (формулировки заданий и ожидаемый вывод):**  
[https://aliebraheem-fun.github.io/Modern-Programming-Technologies/#/practice3](https://aliebraheem-fun.github.io/Modern-Programming-Technologies/#/practice3)

**Исходный текст заданий:** `practice3.md` в основном репозитории курса.

---

## Учебные цели

- **Ветвление:** `if/else`, `switch` (классический и стрелочный), pattern matching в `switch` (Java 17+).
- **Циклы:** `for`, `while`, вложенные циклы; `break`, `continue`, метки.
- **ООП:** наследование, инкапсуляция (приватные поля, геттеры/сеттеры, валидация), полиморфизм (перегрузка и переопределение методов).

В результате практики вы должны уметь **реализовывать** иерархии классов, корректно использовать ветвление и циклы и **объяснять** использование `super`, `@Override`, инкапсуляции и сокрытия информации.

---

## Требования и инструменты

- **Java:** 17+ (для pattern matching в `switch`).
- **IDE:** IntelliJ IDEA (достаточно Community Edition).
- **Git:** вы работаете в своём репозитории, выданном через GitHub Classroom.

---

## Как работать с этой практикой

1. **Внимательно прочитайте** формулировки заданий Практики 3 на сайте и в `practice3.md`.
2. В этом репозитории код — **шаблон и примеры**; дополняйте и дорабатывайте его по заданию.
3. **Схемы и пояснения к коду** (диаграммы Mermaid, логика ветвления и циклов, иерархии классов) — в файле **`LAB-GUIDE.md`**. Используйте его вместе с комментариями в исходниках.
4. **Задания для самостоятельного выполнения:** в файле **`STUDENT-TASKS.md`** перечислены задачи «дописать код → запустить → проверить результат». В коде ищите комментарии **СТУДЕНТ** и подсказки рядом с заглушками.
5. Для каждой части откройте соответствующий класс с `main`, запустите его и сверяйте вывод с ожидаемым на странице курса.
6. Подсказки по частям — в файле `HINTS.md`.
7. Не меняйте пакеты и сигнатуры методов, указанные в задании, чтобы проект оставался компилируемым.

---

## Как запустить

Из корня проекта (папка, где лежит `src/`). Структура пакетов повторяет части и задания: **Часть N, Задание N.M** → пакет `partN.taskN_M`.

Компиляция всех исходников:

```bash
javac src/part1/task1_1/*.java src/part1/task1_2/*.java src/part1/task1_3/*.java src/part2/task2_1/*.java src/part2/task2_2/*.java src/part2/task2_3/*.java src/part2/task2_4/*.java src/part3/task3_1/*.java src/part3/task3_2/*.java src/part4/task4_1/*.java src/part4/task4_2/*.java src/part5/task5_1/*.java
```

Или одной командой (если shell поддерживает):  
`javac src/part*/*/*.java`

Запуск (указывайте полное имя класса с пакетом):

```bash
java -cp src part1.task1_1.NumberClassifier
java -cp src part1.task1_2.GradeChecker
java -cp src part1.task1_3.PatternMatchDemo
java -cp src part2.task2_1.MultiplicationTable
java -cp src part2.task2_2.Fibonacci
java -cp src part2.task2_3.StringProcessor
java -cp src part2.task2_4.LoopControl
java -cp src part3.task3_1.FleetDemo
java -cp src part3.task3_2.BankAccount
java -cp src part4.task4_1.DiscountCalculator
java -cp src part4.task4_2.ShapeTest
java -cp src part5.task5_1.ZooDemo
```

**Задание 1.3 (PatternMatchDemo):** при Java 17–20 для pattern matching в `switch` может потребоваться флаг `--enable-preview` при компиляции и запуске. В Java 21+ не нужен.

В IntelliJ IDEA: откройте папку, пометьте `src` как **Sources Root**, запускайте нужный класс с `main`.

---

## Структура и задания

Иерархия пакетов соответствует [Практике 3](https://aliebraheem-fun.github.io/Modern-Programming-Technologies/#/practice3): **Часть N, Задание N.M** → пакет `partN.taskN_M`, в нём лежат все файлы этого задания.

```
src/
├── part1/
│   ├── task1_1/   ← Задание 1.1 (NumberClassifier)
│   ├── task1_2/   ← Задание 1.2 (GradeChecker)
│   └── task1_3/   ← Задание 1.3 (PatternMatchDemo)
├── part2/
│   ├── task2_1/   ← Задание 2.1 (MultiplicationTable)
│   ├── task2_2/   ← Задание 2.2 (Fibonacci)
│   ├── task2_3/   ← Задание 2.3 (StringProcessor)
│   └── task2_4/   ← Задание 2.4 (LoopControl)
├── part3/
│   ├── task3_1/   ← Задание 3.1 (Vehicle, Car, Truck, Electric, ElectricCar, FleetDemo)
│   └── task3_2/   ← Задание 3.2 (BankAccount)
├── part4/
│   ├── task4_1/   ← Задание 4.1 (DiscountCalculator)
│   └── task4_2/   ← Задание 4.2 (Shape, Circle, Rectangle, Square, ShapeTest)
└── part5/
    └── task5_1/   ← Задание 5.1 (Animal, Herbivore, Predator, Lion, Elephant, Trainable, Zoo, ZooDemo)
```

### Часть 1. Ветвление

| Задача | Пакет | Файл(ы) | Содержание |
|--------|-------|---------|------------|
| 1.1 | `part1.task1_1` | `NumberClassifier.java` | Классификация числа. |
| 1.2 | `part1.task1_2` | `GradeChecker.java` | Оценка успеваемости: классический и стрелочный `switch`. |
| 1.3 | `part1.task1_3` | `PatternMatchDemo.java` | `describe(Object)` с pattern matching в `switch`. |

### Часть 2. Циклы

| Задача | Пакет | Файл(ы) | Содержание |
|--------|-------|---------|------------|
| 2.1 | `part2.task2_1` | `MultiplicationTable.java` | Таблица умножения 1–10. |
| 2.2 | `part2.task2_2` | `Fibonacci.java` | Итеративный расчёт, F(0)..F(15), первое > 1000. |
| 2.3 | `part2.task2_3` | `StringProcessor.java` | Гласные, палиндром, реверс, самое длинное слово. |
| 2.4 | `part2.task2_4` | `LoopControl.java` | Метки, `break`/`continue`. |

### Часть 3. Наследование и инкапсуляция

| Задача | Пакет | Файл(ы) | Содержание |
|--------|-------|---------|------------|
| 3.1 | `part3.task3_1` | `Vehicle`, `Car`, `Truck`, `Electric`, `ElectricCar`, `FleetDemo` | Иерархия транспорта. |
| 3.2 | `part3.task3_2` | `BankAccount.java` | PIN, блокировка, `getMaskedBalance()`. |

### Часть 4. Полиморфизм

| Задача | Пакет | Файл(ы) | Содержание |
|--------|-------|---------|------------|
| 4.1 | `part4.task4_1` | `DiscountCalculator.java` | Перегрузка `calculateDiscount`, 4-я перегрузка. |
| 4.2 | `part4.task4_2` | `Shape`, `Circle`, `Rectangle`, `Square`, `ShapeTest` | Фигуры, `Square`, переопределение `draw()`. |

### Часть 5. Комплексное задание — зоопарк

| Задача | Пакет | Файл(ы) | Содержание |
|--------|-------|---------|------------|
| 5.1 | `part5.task5_1` | `Animal`, `Herbivore`, `Predator`, `Lion`, `Elephant`, `Trainable`, `Zoo`, `ZooDemo` | Система зоопарка. |

### Часть 6. Контрольные вопросы

Ответы оформляются письменно (в отчёте или по указанию преподавателя). Список вопросов — на странице курса и в `HINTS.md`.

---

## Безопасность, корректность и академическая честность

- **Безопасность:** учебные данные (номера счетов, PIN) — только для демонстрации; не храните реальные секреты в коде.
- **Научная и академическая корректность:** используйте общепринятую терминологию (инкапсуляция, сокрытие информации, полиморфизм, перегрузка и переопределение методов, динамическое связывание). Опирайтесь на материалы курса и официальную документацию Java (JLS, API).
- **Академическая честность:** пишите собственный код и формулируйте ответы на контрольные вопросы самостоятельно; при заимствовании указывайте источники.

---

## Сдача работы

Добавьте в **корень репозитория** файл **`answers.txt`** (ответы на контрольные вопросы Части 6 и краткие результаты заданий из STUDENT-TASKS). Выполните push кода и `answers.txt` в свой репозиторий на GitHub. Подробная инструкция (клон, IntelliJ, ответы, push) — в руководстве для студентов (ссылку даёт преподаватель).

---

## Ожидаемый вывод

Полный ожидаемый вывод по каждому заданию приведён на странице курса. Запускайте соответствующий класс и сверяйте вывод с заданием.

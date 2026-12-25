# Основные конструкции и стиль Java

## 1. String

`String` - класс для хранения и обработки текстовых строк. Строки в Java являются неизменяемыми (immutable), то есть после создания их содержимое нельзя изменить. Любая операция изменения создаёт новую строку

```java
String name = "Yuriy";
String surname = "Ivanov";

String fullName = name + " " + surname;
System.out.println(fullName);
```

**Основные методы String:**

- `length()` - возвращает длину строки
- `charAt(index)` - возвращает символ по индексу
- `equals()` - сравнивает содержимое строк
- `equalsIgnoreCase()` - сравнивает без учёта регистра
- `toUpperCase()` - переводит строку в верхний регистр
- `toLowerCase()` - переводит строку в нижний регистр
- `substring()` - извлекает часть строки
- `contains()` - проверяет наличие подстроки
- `isEmpty()` - проверяет, пуста ли строка
- `isBlank()` - проверяет, состоит ли строка только из пробелов или пуста

Пример:

```java
String text = "Hello Java";

System.out.println(text.length());             // 10
System.out.println(text.equals("Hello Java")); // true
System.out.println(text.toUpperCase());        // HELLO JAVA
System.out.println(text.contains("Java"));     // true
```

**StringBuilder** - класс для работы с изменяемыми строками. Удобен, когда необходимо многократно изменять текст

```java
StringBuilder builder = new StringBuilder("Hello");
builder.append(" Java");

System.out.println(builder);
```

## 2. Format

`printf()` и `String.format()` используются для форматированного вывода и создания строк с заданным форматом

Основные спецификаторы:

- `%s` - строка
- `%d` - целое число
- `%f` - вещественное число
- `%.2f` - вещественное число с двумя знаками после запятой
- `%c` - символ
- `%b` - логическое значение
- `%n` - перенос строки

Пример:

```java
String name = "Yuriy";
int age = 23;
double score = 95.678;

System.out.printf("Имя: %s, возраст: %d%n", name, age);

String result = String.format("Результат: %.2f", score);

System.out.println(result);
```

Результат:

```text
Имя: Yuriy, возраст: 23
Результат: 95.68
```

Разница:
- `System.out.printf()` - форматирует и сразу выводит текст
- `String.format()` - форматирует и возвращает готовую строку

## 3. Style - стиль написания кода

Стиль программирования (Code Style) - правила оформления кода, которые делают его понятным, единообразным и удобным для чтения

### Основные соглашения об именовании

**camelCase** - каждое новое слово начинается с заглавной буквы, первое слово пишется с маленькой

Используется для переменных и методов

```java
int playerAge;
String userName;

public void showInfo() {}
public int calculateSum() {}
```

**PascalCase (UpperCamelCase)** - каждое слово начинается с заглавной буквы

Используется для названий классов и интерфейсов

```java
public class Main {}
public class PlayerCharacter {}
public interface Comparable {}
```

**snake_case** - слова разделяются символом `_`, все буквы обычно строчные

```java
int player_age;
String user_name;
```

В Java этот стиль обычно не используется для переменных и методов, но встречается в других языках и названиях некоторых файлов

**UPPER_SNAKE_CASE** - все буквы заглавные, слова разделяются `_`

Используется для констант

```java
public static final int MAX_SIZE = 100;
public static final double PI = 3.14159;
```

### Дополнительные правила

- Названия классов должны отражать их назначение
- Названия методов обычно обозначают действие: `calculateSum()`, `showInfo()`
- Переменные должны иметь понятные имена: `playerAge`, а не `x`
- Для отступов обычно используются 4 пробела
- Фигурные скобки должны оформляться единообразно
- Не рекомендуется использовать транслитерацию и бессмысленные сокращения

## 4. Enum

`enum` - специальный тип данных для создания перечислений. Он позволяет задать ограниченный набор заранее известных значений

Пример:

```java
public enum Race {
    HUMAN,
    ELF,
    OGR
}
```

Использование:

```java
Race race = Race.ELF;

if (race == Race.ELF) {
    System.out.println("Это эльф");
}
```

Перечисления удобны, когда переменная может принимать только определённые значения

Например:
- Виды персонажей
- Дни недели
- Статусы заказа
- Уровни доступа

Enum также может содержать поля, конструкторы и методы

```java
public enum Difficulty {
    EASY(1),
    NORMAL(2),
    HARD(3);

    private final int level;

    Difficulty(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }
}
```

## 5. Switch

`switch` - конструкция для выбора одного из нескольких вариантов выполнения программы в зависимости от значения переменной

Классический вариант:

```java
int number = 2;

switch (number) {
    case 1:
        System.out.println("Один");
        break;
    case 2:
        System.out.println("Два");
        break;
    case 3:
        System.out.println("Три");
        break;
    default:
        System.out.println("Неизвестное значение");
}
```

- `case` - отдельный вариант
- `break` - завершает выполнение текущего блока switch
- `default` - выполняется, если ни один вариант не подошёл

Современный вариант switch (Java 14+):

```java
int number = 2;

String result = switch (number) {
    case 1 -> "Один";
    case 2 -> "Два";
    case 3 -> "Три";
    default -> "Неизвестно";
};

System.out.println(result);
```

В новом синтаксисе `->` не требует использования `break`

`switch` поддерживает, в частности, типы `int`, `char`, `String` и перечисления `enum`

Пример с enum:

```java
Race race = Race.ELF;

switch (race) {
    case HUMAN -> System.out.println("Человек");
    case ELF -> System.out.println("Эльф");
    case OGR -> System.out.println("Огр");
}
```

## 6. ArrayList

`ArrayList` - динамическая коллекция из Java Collections Framework, которая хранит элементы в виде списка и автоматически изменяет размер при добавлении или удалении элементов

В отличие от обычного массива, размер ArrayList не нужно задавать заранее

Подключение:

```java
import java.util.ArrayList;
```

Создание и заполнение:

```java
ArrayList<String> names = new ArrayList<>();

names.add("Alex");
names.add("John");
names.add("Max");
```

Основные методы:

- `add()` - добавление элемента
- `get(index)` - получение элемента
- `set(index, value)` - изменение элемента
- `remove(index)` - удаление элемента по индексу
- `size()` - количество элементов
- `contains()` - проверка наличия элемента
- `isEmpty()` - проверка на пустоту
- `clear()` - удаление всех элементов

Пример:

```java
ArrayList<Integer> numbers = new ArrayList<>();

numbers.add(10);
numbers.add(20);
numbers.add(30);

numbers.set(1, 25);
numbers.remove(0);

for (int number : numbers) {
    System.out.println(number);
}
```

Результат:

```text
25
30
```

### Перебор ArrayList

Обычный цикл `for`:

```java
for (int i = 0; i < numbers.size(); i++) {
    System.out.println(numbers.get(i));
}
```

Цикл `for-each`:

```java
for (int number : numbers) {
    System.out.println(number);
}
```

**Особенности ArrayList:**

- Хранит элементы в определённом порядке
- Поддерживает повторяющиеся значения
- Индексация начинается с нуля
- Размер изменяется автоматически
- Для хранения примитивных типов используются классы-обёртки: `Integer`, `Double`, `Character`, `Boolean`

Например, вместо `ArrayList<int>` используется `ArrayList<Integer>`

## Итог

- `String` - работа с текстовыми строками
- `Format` - форматирование и вывод данных
- `Style` - правила оформления и именования кода
- `Enum` - создание перечислений с фиксированными значениями
- `Switch` - выбор одного из нескольких вариантов выполнения
- `ArrayList` - динамический список элементов

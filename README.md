# Автотесты для фронтенда

В проекте демонстрируется применение автотестов для проверки пользовательского интерфейса на платформе 
[UI Test Automation Playground](http://www.uitestingplayground.com/home).

## Системные требования

- Java 21
- Maven
- Allure Report

## Проверяемые темы

1. [Sample App](http://www.uitestingplayground.com/sampleapp)
2. [Frames](http://www.uitestingplayground.com/frames)
3. [Class Attribute](http://www.uitestingplayground.com/classattr)
4. [Text Input](http://www.uitestingplayground.com/textinput)
5. [Non-Breaking Space](http://www.uitestingplayground.com/nbsp)

В каждой теме описан сценарий, который требуется протестировать.

## Запуск автотестов

Для запуска:

1. Откройте терминал в папке проекта.
2. Введите команду для запуска тестов:
    ```bash
       mvn clean test
    ```
3. Введите команду для генерации allure-отчета:
    ```bash
       allure serve target/allure-results
    ```

Если тестирование проводится через IntelliJ IDEA, то можно запустить тесты через панель справа:

1. Нажмите иконку Maven.
2. Раскройте список `Lifecycle`.
3. Нажмите пункт `test`.
4. Раскройте список `Plugins`.
5. Раскройте список `allure`.
6. Нажмите `allure:serve`.

## Отчет Allure

![Главная страница](img/allure_main.png)

![Отчет внутри](img/allure_inside.png)
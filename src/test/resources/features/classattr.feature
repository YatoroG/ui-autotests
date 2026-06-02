# language: ru
Функция: ClassAttribute UI

  Сценарий: Проверка страницы Class Attribute
    Дано загружаем страницу "ClassAttributePage"
    Когда нажмем на кнопку "Blue"
    Тогда проверим, что в Label "Popup" содержится значение "Primary button pressed"

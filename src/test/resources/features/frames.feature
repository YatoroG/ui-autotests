# language: ru
Функция: Frames UI

  Структура сценария: Проверка кнопок во внешнем и внутреннем фреймах
    Дано загружаем страницу "FramesPage"
    Когда нажмем на кнопку "<Фрейм>.<Кнопка>"
    Тогда проверим, что в Label "<Фрейм>.Pressed" содержится значение "<Ожидаемый Текст>"

    Примеры:

      | Фрейм | Кнопка  | Ожидаемый Текст          |
      | Outer | Edit    | Button pressed: Edit     |
      | Outer | Submit  | Button pressed: Submit   |
      | Outer | ClickMe | Button pressed: Click me |
      | Outer | Primary | Button pressed: Primary  |
      | Inner | Edit    | Button pressed: Edit     |
      | Inner | Submit  | Button pressed: Submit   |
      | Inner | ClickMe | Button pressed: Click me |
      | Inner | Primary | Button pressed: Primary  |

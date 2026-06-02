# language: ru
Функция: SampleApp UI

  Сценарий: Проверка авторизации
    Дано загружаем страницу "SampleAppPage"
    Когда введем в поле "UserName" значение "User"
    И введем в поле "Password" значение "pwd"
    И нажмем на кнопку "Login"
    Тогда проверим, что в Label "Status" содержится значение "Welcome, User!"

    Когда нажмем на кнопку "Login"
    Тогда проверим, что в Label "Status" содержится значение "User logged out."

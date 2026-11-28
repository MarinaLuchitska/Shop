<!DOCTYPE html>
<html lang="uk">
<head>
    <meta charset="UTF-8">
    <title>Реєстрація</title>
</head>
<body>
<h2>Реєстрація нового користувача</h2>
<form method="post" action="/registration">
    <p>Логін: <input type="text" name="username" required></p>
    <p>Пароль: <input type="password" name="password" required></p>
    <button type="submit">Зареєструватися</button>
</form>
<p>Вже маєте акаунт? <a href="/login">Увійти</a></p>
</body>
</html>
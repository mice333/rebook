<#import "base.ftlh" as base/>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>My Reviews</title>
    <script>
        // Функция для загрузки данных пользователя
        async function loadUserData() {
            try {
                const token = getAuthToken();
                if (!token) {
                    console.log('No auth token found');
                    return;
                }

                const response = await fetch('/api/user/profile', {
                    headers: {
                        'Authorization': 'Bearer ' + token
                    }
                });

                if (response.ok) {
                    const userData = await response.json();
                    console.log('Данные пользователя:', userData);
                } else if (response.status === 401) {
                    console.log('Token invalid, redirecting to login');
                    window.location.href = '/auth/login';
                }
            } catch (error) {
                console.error('Ошибка:', error);
            }
        }

        // Загружаем данные при загрузке страницы
        document.addEventListener('DOMContentLoaded', loadUserData);
    </script>
</head>
<body>
<@base.nav id="1"/>
<h1>Мои обзоры книг</h1>

<#if reviews?? && reviews?size gt 0>
    <ul>
        <#list reviews as review>
            <li>
                <h3>${review.title!""}</h3>
                <p>Рейтинг: ${review.rating!0}/5</p>
                <#if review.imageUrl??>
                    <img src="${review.imageUrl}" alt="Обложка книги" style="max-width: 200px;">
                </#if>
            </li>
        </#list>
    </ul>
<#else>
    <p>У вас пока нет обзоров. <a href="/reviews/new">Создайте первый!</a></p>
</#if>

<a href="/auth/logout">Выйти</a>
</body>
</html>
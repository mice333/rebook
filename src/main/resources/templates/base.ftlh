<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${title!"Rebook"}</title>
    <script>
        // Функция для получения токена из cookie
        function getAuthToken() {
            const cookies = document.cookie.split(';');
            for (let cookie of cookies) {
                const [name, value] = cookie.trim().split('=');
                if (name === 'authToken') {
                    return decodeURIComponent(value);
                }
            }
            return null;
        }

        // Функция для AJAX запросов с авторизацией
        function authFetch(url, options = {}) {
            const token = getAuthToken();
            if (token) {
                options.headers = {
                    ...options.headers,
                    'Authorization': 'Bearer ' + token
                };
            }
            return fetch(url, options);
        }
    </script>
</head>
<body>
<#macro nav id>
    <nav class="container">
        <a href="/"><img src="/images/logo.png" alt="" width="150px"></a>
        <#if _csrf??>
            <input type="hidden" name="_csrf" value="${_csrf.token}"/>
        </#if>
        <#if principal??>
            <span>Привет, ${principal.getName()}!</span>
            <a href="/auth/logout">Выйти</a>
        <#else>
            <a href="/auth/login">Войти</a>
            <a href="/auth/register">Регистрация</a>
        </#if>
    </nav>
</#macro>
</body>
</html>
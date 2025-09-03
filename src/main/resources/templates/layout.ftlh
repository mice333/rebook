<!doctype html>
<html lang="en">
<head>
    <title>Мое приложение</title>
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
        //
        // // Пример использования
        // async function loadUserData() {
        //     try {
        //         const response = await authFetch('/api/user/profile.ftlh');
        //         if (response.ok) {
        //             const data = await response.json();
        //             console.log('User data:', data);
        //         }
        //     } catch (error) {
        //         console.error('Error:', error);
        //     }
        // }
    </script>
</head>
<body>
<script>
    // Автоматически добавляем токен ко всем AJAX запросам
    const originalFetch = window.fetch;
    window.fetch = function(url, options) {
        const token = getAuthToken();
        if (token && typeof url === 'string' && url.startsWith('/api/')) {
            options = options || {};
            options.headers = {
                ...options.headers,
                'Authorization': 'Bearer ' + token
            };
        }
        return originalFetch.call(this, url, options);
    };
</script>
</body>
</html>
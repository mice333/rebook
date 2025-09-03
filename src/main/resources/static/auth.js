// auth.js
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

// Переопределяем fetch для автоматической подстановки токена
const originalFetch = window.fetch;
window.fetch = function(url, options) {
    const token = getAuthToken();
    if (token && typeof url === 'string' && url.startsWith('/')) {
        options = options || {};
        options.headers = {
            ...options.headers,
            'Authorization': 'Bearer ' + token
        };
    }
    return originalFetch.call(this, url, options);
};
<#import "base.ftlh" as base/>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Hello ${name}!</title>
    <link href="/style.css" rel="stylesheet">
</head>
<body>
<@base.nav id="1"/>
<h2 class="hello-title">Hello ${name}!</h2>

<script>

    function getAuthHeaders() {
        const token = localStorage.getItem('authToken');
        return {
            'Authorization': 'Bearer ' + token,
            'Content-Type': 'application/json'
        };
    }
</script>
</body>
</html>
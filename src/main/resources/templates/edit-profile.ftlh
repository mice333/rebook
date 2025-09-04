<#import "base.ftlh" as base/>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Document</title>
</head>
<body>
<@base.nav id="1"/>
<div class="container">
    <h1>Book Review</h1>
    <form method="post" action="/user/${id}/settings/info">
        <div class="form-header">
            <div class="right">
                <label for="title">Username</label><br>
                <input type="text" name="username" autocomplete="off" value="${user.username}"><br>
            </div>
        </div>
        <button type="submit">Применить</button>
    </form>
</div>
</body>
</html>
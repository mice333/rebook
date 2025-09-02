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
    <#list reviews>
        <ul>
            <#items as review>
                <li>${review.title} | ${review.rating}</li>
            </#items>
        </ul>
        <#else>
            <p>Ваши обзоры не найдены</p>
    </#list>
</body>
</html>
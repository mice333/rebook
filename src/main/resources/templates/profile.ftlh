<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <link rel="stylesheet" href="/style.css">
    <link rel="stylesheet" href="/review.css">
    <link rel="icon" type="image/x-icon" href="/images/favicon.png">
    <title>Профиль пользователя ${user.username}</title>
</head>
<body>
    <div class="container">
        <div class="profile-header">
            <div class="profile-info">
                <img src="${user.avatar}" alt="" width="64px">
                <h3>${user.username}</h3>
            </div>
            <#if isOwner>
                <div>
                    <a href="/user/${id}/settings/info">
                        <button>Настроить</button>
                    </a>
                </div>
            </#if>
        </div>
        <hr>
        <div class="profile-reviews">
            <#if user.reviews?? && user.reviews?size gt 0>
                <ul>
                    <#list user.reviews as review>
                        <li>
                            <div class="profile-review">
                                <div class="profile-review-title">
                                    <#if review.imageUrl??>
                                        <img src="${review.imageUrl}" alt="Обложка книги" style="max-width: 75px;">
                                    </#if>
                                    <div>
                                        <h3>${review.title!""}</h3><br>
                                        <q>${review.quote}</q>
                                    </div>
                                </div>
                                <div class="profile-review-rating">
                                    <p>Оценка: ${review.rating!0}</p>
                                </div>
                                <div class="profile-review-settings">
                                    <button><b>...</b></button>
                                </div>
                            </div>
                        </li>
                    </#list>
                </ul>
            <#else>
                <p>У вас пока нет обзоров. <a href="/reviews/new">Создайте первый!</a></p>
            </#if>
        </div>

    </div>

</body>
</html>
<#import "base.ftlh" as base/>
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
    <title>Rebook</title>
</head>
<body>
<@base.nav id="1"/>
    <div class="container">
        <h1>Book Review</h1>
        <form method="post" action="/reviews/new" enctype="multipart/form-data">
            <div class="form-header">
                <div class="left">
                    <img class="hidden" id="blah" src="#" alt="your image" width="150px" />
                    <input accept="image/*" type='file' id="imgInp" name="image" />
                </div>
                <div class="right">
                    <label for="title">Title</label><br>
                    <input type="text" name="title" autocomplete="off"><br>
                    <label for="author">Author</label><br>
                    <input type="text" name="author" autocomplete="off"><br>
                    <label for="genre">Genre</label><br>
                    <input type="text" name="genre" autocomplete="off"><br>
                </div>
            </div>
            <div class="form-info">
                <div>
                    <label for="dateStarted">Date Started</label><br>
                    <input type="text" name="dateStarted" autocomplete="off"><br>
                    <label for="dateFinished">Date Finished</label><br>
                    <input type="text" name="dateFinished" autocomplete="off"><br>
                </div>
                <div>
                    <ul>
                        <li>
                            <label for="">Page book</label>
                            <input type="radio" name="bookType" value="pageBook" id="pageBook">
                        </li>
                        <li>
                            <label for="">E-book</label>
                            <input type="radio" name="bookType" value="eBook" id="eBook">
                        </li>
                        <li>
                            <label for="">Audience</label>
                            <input type="radio" name="bookType" value="audience" id="audience">
                        </li>
                    </ul>
                </div>
            </div>
            <div class="form-description">
                <label for="">Favourite Quote:</label><br>
                <textarea name="quote" id="" cols="70" rows="10"></textarea><br>
                <label for="">My Review:</label><br>
                <textarea name="review" id="" cols="70" rows="10"></textarea><br>
            </div>
            <div class="form-rating">
                <div class="rating-area">
                    <input type="radio" id="star-5" name="rating" value="5">
                    <label for="star-5" title="Оценка «5»"></label>
                    <input type="radio" id="star-4" name="rating" value="4">
                    <label for="star-4" title="Оценка «4»"></label>
                    <input type="radio" id="star-3" name="rating" value="3">
                    <label for="star-3" title="Оценка «3»"></label>
                    <input type="radio" id="star-2" name="rating" value="2">
                    <label for="star-2" title="Оценка «2»"></label>
                    <input type="radio" id="star-1" name="rating" value="1">
                    <label for="star-1" title="Оценка «1»"></label>
                </div>
            </div>
            <button type="submit">Создать</button>
        </form>
    </div>

    <script src="/script.js"></script>
</body>
</html>
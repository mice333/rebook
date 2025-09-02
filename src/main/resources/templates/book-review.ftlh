<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <link rel="stylesheet" href="/style.css">
    <title>Rebook</title>
</head>
<body>
    <div class="container">
        <h1>Book Review</h1>
        <form method="post" action="/reviews/new" enctype="multipart/form-data">
            <div class="form-header">
                <div class="left">
                    <input accept="image/*" type='file' id="imgInp" name="image" />
                    <img id="blah" src="#" alt="your image" width="150px" />
                </div>
                <div class="right">
                    <label for="title">Title</label><br>
                    <input type="text" name="title"><br>
                    <label for="author">Author</label><br>
                    <input type="text" name="author"><br>
                    <label for="genre">Genre</label><br>
                    <input type="text" name="genre"><br>
                </div>
            </div>
            <div class="form-info">
                <div>
                    <label for="dateStarted">Date Started</label><br>
                    <input type="text" name="dateStarted"><br>
                    <label for="dateFinished">Date Finished</label><br>
                    <input type="text" name="dateFinished"><br>
                </div>
                <div>
                            <label for="">Page book</label>
                            <input type="radio" name="bookType" value="pageBook" id="pageBook">
                            <label for="">E-book</label>
                            <input type="radio" name="bookType" value="eBook" id="eBook">
                            <label for="">Audience</label>
                            <input type="radio" name="bookType" value="audience" id="audience">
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

            <input type="submit" value="Submit">
        </form>
    </div>

    <script src="/script.js"></script>
</body>
</html>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Document</title>
</head>
<h1>Edit Books</h1>
<body>
<form action="/books/edit/${book.id}" method="post">
    <label for="id">Id</label>
    <input readonly id="id" name="id" value="${book.id}">
    <label type="text" for="title">Title</label>
    <input id="title" name="title" value="${book.title}">
    <label type="author" for="author">Author</label>
    <input id="author" name="author" value="${book.author}">
    <label type="price" for="price">Price</label>
    <input id="price" name="price" value="${book.price}">
    <input type="submit" value="Edit Book">
</form>
<a href="/books" class="btn">Return Home</a>
</body>
</html>
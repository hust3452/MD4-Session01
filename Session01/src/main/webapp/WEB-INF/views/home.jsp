<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="ie=edge">
    <title>Document</title>
</head>
<h1>Book Management</h1>
<body>
<form action="/books" method="get">
    <input type="text" name="search" value="${search}" placeholder="input book name">
    <input type="submit" value="search">
</form>
<table border="1">
    <thead>
    <tr>
        <th>Id</th>
        <th>Tile</th>
        <th>Author</th>
        <th>Price</th>
        <th>Action</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="book" items="${books}">
        <tr>
            <td>${book.id}</td>
            <td>${book.title}</td>
            <td>${book.author}</td>
            <td>${book.price}</td>
            <td>
                <a href="/books/delete/${book.id}" onclick="return confirm('Do you want to delete this book')">Delete</a>
                <a href="/books/edit/${book.id}">Edit</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>
<a href="/books/add" class="btn">Add New Book</a>

</body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Error page</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
    <div class="error">
        <h1>An error occurred</h1>
        <h3>${requestScope.errorMessage}</h3>
        <a href="${pageContext.request.contextPath}/gallery">Go back home</a>
    </div>
</body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gallery</title>
</head>
<body>
    <nav>
        <a href="${pageContext.request.contextPath}/gallery">Aléatoire</a>
        <a href="${pageContext.request.contextPath}/gallery?page=select">Personnalisé</a>
    </nav>

    <h1>Gallerie</h1>

    <div>
        <c:forEach var="image" items="${requestScope.images}">
            <img src="${pageContext.request.contextPath}/${image.path}" alt="${image.name}" height="150">
        </c:forEach>
    </div>
</body>
</html>
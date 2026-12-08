<%-- Vue : affiche la galerie d'images --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gallery</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
    <%@ include file="header.jsp" %>

    <h1>Gallerie</h1>

    <div class="gallery">
        <c:forEach var="image" items="${requestScope.images}">
            <img src="${pageContext.request.contextPath}/${image.path}" alt="${image.name}">
        </c:forEach>
    </div>
</body>
</html>
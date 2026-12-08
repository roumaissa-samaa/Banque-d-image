<%-- Vue : formulaire de la galerie personnalisée --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Personnalisé</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
    <%@ include file="header.jsp" %>

    <form action="${pageContext.request.contextPath}/gallery?page=custom" method="post">
        <fieldset>
            <legend>Choisissez une catégorie et le nombre d'images que vous souhaitez</legend>

            <label for="nbImages">Nombre d'images</label>
            <input id="nbImages" name="nbImages" type="number">
            <br>

            <label for="category">Choix de categorie</label>
            <select id="category" name="category">
                <c:forEach var="cat" items="${requestScope.categories}">
                    <option value="${cat}">${cat}</option>
                </c:forEach>
            </select>
            <br>

            <div class="submit">
                <input type="submit" value="Valider">
            </div>
        </fieldset>
    </form>
</body>
</html>
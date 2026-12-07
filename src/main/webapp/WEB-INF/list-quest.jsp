<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.javarush.zimina.util.Key" %>
<%@ include file="parts/header.jsp" %>

<h1>Выбери гримуар</h1>

<c:forEach var="quest" items="${requestScope.quests}">
    <c:set var="score" value="${requestScope.stats[quest.id]}"/>
    <article class="card">
        <h2><c:out value="${quest.name}"/></h2>
        <p><c:out value="${quest.description}"/></p>
        <p style="font-size: 14px; color: #B3AA98;">
            <c:choose>
                <c:when test="${score.total == 0}">
                    Эту книгу ещё никто не открывал.
                </c:when>
                <c:otherwise>
                    Книга победила: <span style="color: #E58A78;">${score.losses}</span>
                    · Читатели вырвались: <span style="color: #D4B26A;">${score.wins}</span>
                </c:otherwise>
            </c:choose>
        </p>
        <a class="btn" href="play-game?${Key.QUEST_ID}=${quest.id}">Начать</a>
        <c:if test="${not empty sessionScope.user and (sessionScope.user.role == 'ADMIN' or sessionScope.user.id == quest.authorId)}">
            <a class="btn btn-outline" href="edit-quest?${Key.QUEST_ID}=${quest.id}">Редактировать</a>
        </c:if>
    </article>
</c:forEach>

<%@ include file="parts/footer.jsp" %>
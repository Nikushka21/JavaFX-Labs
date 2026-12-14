<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="domain.StudentGroup,domain.Student,java.time.LocalDate" %>
<%
StudentGroup[] groups = {new StudentGroup(1L,"ИСТ-331","КТ и ИБ",3,"Очная"), new StudentGroup(2L,"ИСТ-231","КТ и ИБ",2,"Очная"), new StudentGroup(3L,"ИСТ-131","КТ и ИБ",1,"Очная"), new StudentGroup(4L,"ИСТ-431","КТ и ИБ",4,"Очная")};
pageContext.setAttribute("groups", groups);

%>
<!DOCTYPE html><html lang="ru"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Студенческие группы</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css"></head><body>
<div class="container-fluid"><jsp:include page="/views/header.jsp"/>
<div class="row g-0"><div class="col-lg-8 border bg-light p-3"><h3>Список студенческих групп</h3><div class="table-responsive"><table class="table"><thead><tr><th scope="col">Код</th><th scope="col">Название группы</th><th scope="col">Факультет</th><th scope="col">Курс</th><th scope="col">Форма обучения</th><th>Редактировать</th><th>Удалить</th></tr></thead><tbody><c:forEach var="item" items="${groups}"><tr><td><c:out value="${item.id}"/></td><td><c:out value="${item.groupName}"/></td><td><c:out value="${item.faculty}"/></td><td><c:out value="${item.course}"/></td><td><c:out value="${item.studyForm}"/></td><td><a href="#" class="btn btn-outline-primary btn-sm" aria-label="Редактировать" onclick="return false;"><img width="18" height="18" src="${pageContext.request.contextPath}/images/edit.svg" alt="Редактировать"></a></td><td><a href="#" class="btn btn-outline-primary btn-sm" aria-label="Удалить" onclick="return false;"><img width="18" height="18" src="${pageContext.request.contextPath}/images/delete.svg" alt="Удалить"></a></td></tr></c:forEach></tbody></table></div></div>
<div class="col-lg-4 border p-3"><form method="POST" action="${pageContext.request.contextPath}/studentGroup"><h3>Новая группа</h3><div class="mb-3"><label for="groupName" class="form-label">Название группы</label><input class="form-control" id="groupName" name="groupName" type="text" required></div>
<div class="mb-3"><label for="faculty" class="form-label">Факультет</label><input class="form-control" id="faculty" name="faculty" type="text" required></div>
<div class="mb-3"><label for="course" class="form-label">Курс</label><input class="form-control" id="course" name="course" type="number" required></div>
<div class="mb-3"><label for="studyForm" class="form-label">Форма обучения</label><input class="form-control" id="studyForm" name="studyForm" type="text" required></div>
<button class="btn btn-primary" type="submit">Добавить</button></form></div></div>
<jsp:include page="/views/footer.jsp"/></div><script src="${pageContext.request.contextPath}/js/jquery-3.6.0.min.js"></script><script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script></body></html>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page import="domain.StudentGroup,domain.Student,java.time.LocalDate" %>
<%
StudentGroup[] groups = {new StudentGroup(1L,"ИСТ-331","КТ и ИБ",3,"Очная"), new StudentGroup(2L,"ИСТ-231","КТ и ИБ",2,"Очная"), new StudentGroup(3L,"ИСТ-131","КТ и ИБ",1,"Очная"), new StudentGroup(4L,"ИСТ-431","КТ и ИБ",4,"Очная")};
pageContext.setAttribute("groups", groups);
Student[] students = {
new Student(1L,"Иванов","Иван","Иванович",LocalDate.of(2005,5,15),"+7 900 000-00-01","ivanov@example.com",1L,groups[0]),
new Student(2L,"Петрова","Анна","Сергеевна",LocalDate.of(2006,3,12),"+7 900 000-00-02","petrova@example.com",2L,groups[1]),
new Student(3L,"Смирнов","Алексей","Олегович",LocalDate.of(2007,8,21),"+7 900 000-00-03","smirnov@example.com",3L,groups[2]),
new Student(4L,"Соколова","Мария","Андреевна",LocalDate.of(2004,11,2),"+7 900 000-00-04","sokolova@example.com",4L,groups[3])};
pageContext.setAttribute("students", students);
%>
<!DOCTYPE html><html lang="ru"><head><meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
<title>Студенты</title><link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css"></head><body>
<div class="container-fluid"><jsp:include page="/views/header.jsp"/>
<div class="row g-0"><div class="col-lg-8 border bg-light p-3"><h3>Список студентов</h3><div class="table-responsive"><table class="table"><thead><tr><th scope="col">Код</th><th scope="col">Фамилия</th><th scope="col">Имя</th><th scope="col">Отчество</th><th scope="col">Дата рождения</th><th scope="col">Группа</th><th scope="col">Телефон</th><th scope="col">Эл. почта</th><th>Редактировать</th><th>Удалить</th></tr></thead><tbody><c:forEach var="item" items="${students}"><tr><td><c:out value="${item.id}"/></td><td><c:out value="${item.lastName}"/></td><td><c:out value="${item.firstName}"/></td><td><c:out value="${item.middleName}"/></td><td><c:out value="${item.birthDate}"/></td><td><c:out value="${item.groupName}"/></td><td><c:out value="${item.phone}"/></td><td><c:out value="${item.email}"/></td><td><a href="#" class="btn btn-outline-primary btn-sm" aria-label="Редактировать" onclick="return false;"><img width="18" height="18" src="${pageContext.request.contextPath}/images/edit.svg" alt="Редактировать"></a></td><td><a href="#" class="btn btn-outline-primary btn-sm" aria-label="Удалить" onclick="return false;"><img width="18" height="18" src="${pageContext.request.contextPath}/images/delete.svg" alt="Удалить"></a></td></tr></c:forEach></tbody></table></div></div>
<div class="col-lg-4 border p-3"><form method="POST" action="${pageContext.request.contextPath}/student"><h3>Новый студент</h3><div class="mb-3"><label for="lastName" class="form-label">Фамилия</label><input class="form-control" id="lastName" name="lastName" type="text" required></div>
<div class="mb-3"><label for="firstName" class="form-label">Имя</label><input class="form-control" id="firstName" name="firstName" type="text" required></div>
<div class="mb-3"><label for="middleName" class="form-label">Отчество</label><input class="form-control" id="middleName" name="middleName" type="text" required></div>
<div class="mb-3"><label for="birthDate" class="form-label">Дата рождения</label><input class="form-control" id="birthDate" name="birthDate" type="date" required></div>
<div class="mb-3"><label for="groupName" class="form-label">Группа</label><select name="idGroup" id="groupName" class="form-control" required><option value="">Выберите группу</option><c:forEach var="group" items="${groups}"><option value="${group.id}"><c:out value="${group.groupName}"/></option></c:forEach></select></div>
<div class="mb-3"><label for="phone" class="form-label">Телефон</label><input class="form-control" id="phone" name="phone" type="tel" required></div>
<div class="mb-3"><label for="email" class="form-label">Эл. почта</label><input class="form-control" id="email" name="email" type="email" required></div>
<button class="btn btn-primary" type="submit">Добавить</button></form></div></div>
<jsp:include page="/views/footer.jsp"/></div><script src="${pageContext.request.contextPath}/js/jquery-3.6.0.min.js"></script><script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script></body></html>
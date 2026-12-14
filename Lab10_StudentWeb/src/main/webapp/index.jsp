
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Студенческая группа и студент</title>
    <link rel="stylesheet" href="css/bootstrap.min.css">
</head>
<body>

<div class="container-fluid">

    <jsp:include page="/views/header.jsp" />

    <main class="container py-5">
        <div class="list-group text-center py-3 px-3">
            <h2 class="mb-4">Функции системы</h2>

            <ul class="list-group list-group-flush">
                <li class="list-group-item list-group-item-primary">
                    <a href="${pageContext.request.contextPath}/HelloStudentGroupServlet">Студенческие группы</a>
                </li>

                <li class="list-group-item list-group-item-info">
                    <a href="${pageContext.request.contextPath}/HelloStudentServlet">Студенты</a>
                </li>
            </ul>

            <div class="mt-4">
                <button type="button"
                        class="btn btn-primary"
                        data-bs-toggle="modal"
                        data-bs-target="#testModal">
                    Проверка Bootstrap
                </button>
            </div>
        </div>
    </main>

    <jsp:include page="/views/footer.jsp" />

</div>

<div class="modal fade" id="testModal" tabindex="-1">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">Проверка Bootstrap</h5>
                <button type="button" class="btn-close"
                        data-bs-dismiss="modal"></button>
            </div>
            <div class="modal-body">
                Bootstrap успешно подключён и работает!
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-primary"
                        data-bs-dismiss="modal">
                    Закрыть
                </button>
            </div>
        </div>
    </div>
</div>

<script src="js/jquery-3.6.0.min.js"></script>
<script src="js/bootstrap.bundle.min.js"></script>

</body>
</html>

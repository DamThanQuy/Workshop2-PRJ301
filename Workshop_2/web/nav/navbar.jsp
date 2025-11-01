<%@ page pageEncoding="UTF-8" %>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
<nav class="navbar navbar-expand-lg navbar-light bg-light">
    <button type="button" class="" onclick="location.href='${pageContext.request.contextPath}/${sessionScope.user.role == 0 ? "HomeController" : "DashboardController"}'">MyApp</button>
    <div class="collapse navbar-collapse">
        <ul class="navbar-nav ml-auto">
            <li class="nav-item">
                <form action="${pageContext.request.contextPath}/MainController" method="post">
                    <input type="hidden" name="action" value="logout"/>
                    <button type="submit" class="btn btn-link nav-link" >Đăng xuất</button>
                </form>
            </li>
        </ul>
    </div>
</nav>

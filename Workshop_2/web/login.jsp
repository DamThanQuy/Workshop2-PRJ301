<%-- 
    Document   : login
    Created on : Oct 24, 2025, 4:03:59 AM
    Author     : QUYDAM
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Login</title>
    </head>
    <body>
        <h2>Login</h2>
        <form action="MainController" method="post">
            username: <input type="text" name="username"/><br/>
            password: <input type="password" name="password"/><br/>
            <input type="submit" name="action" value="Login"/>
        </form>
        <c:if test="${not empty error}">
            <p style="color:red;">${error}</p>
        </c:if>
    </body>
</html>

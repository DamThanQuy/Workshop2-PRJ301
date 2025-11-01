<%-- 
    Document   : home
    Created on : Oct 26, 2025, 12:20:48 AM
    Author     : QUYDAM
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ include file="/nav/navbar.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Home - Danh sách sản phẩm</title>
        <style>
            table { border-collapse: collapse; width: 100%; }
            th, td { border: 1px solid #ddd; padding: 8px; }
            th { background-color: #f2f2f2; }
        </style>
    </head>
    <body>
        <h1>Danh sách sản phẩm đang bán</h1>
        <c:if test="${empty mobiles}">
            <p>Không có sản phẩm nào.</p>
        </c:if>
        <c:if test="${not empty mobiles}">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Mô tả</th>
                        <th>Giá</th>
                        <th>Tên</th>
                        <th>Năm sản xuất</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="m" items="${mobiles}">
                        <tr>
                            <td>${m.mobileId}</td>
                            <td>${m.description}</td>
                            <td>${m.price}</td>
                            <td>${m.mobileName}</td>
                            <td>${m.yearOfProduction}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>
    </body>
</html>

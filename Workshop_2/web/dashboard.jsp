<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="nav/navbar.jsp" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard - Danh sách sản phẩm</title>
    <style>
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
        .message { padding: 10px; margin: 10px 0; border-radius: 4px; }
        .message-success { background-color: #d4edda; color: #155724; border: 1px solid #c3e6cb; }
        .message-error { background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; }
        .btn-delete { background-color: #dc3545; color: white; padding: 5px 10px; border: none; border-radius: 4px; cursor: pointer; text-decoration: none; display: inline-block; }
        .btn-delete:hover { background-color: #c82333; }
    </style>
</head>
<body>
    <h1>Dashboard - Danh sách sản phẩm</h1>
    <c:if test="${not empty message}">
        <div class="message message-success">${message}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="message message-error">${error}</div>
    </c:if>
    <form action="DeviceSearchController" method="GET">
      <input type="text" name="keyword" placeholder="Nhập ID hoặc tên sản phẩm...">
      <button type="submit">Tìm kiếm</button>
    </form>
    <c:choose>
        <c:when test="${not empty devices}">
            <h3>Kết quả tìm kiếm</h3>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Mô tả</th>
                        <th>Giá</th>
                        <th>Tên</th>
                        <th>Năm sản xuất</th>
                        <th>Số lượng</th>
                        <th>Không bán</th>
                        <th>Thao tác</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="m" items="${devices}">
                        <tr>
                            <td>${m.mobileId}</td>
                            <td>${m.description}</td>
                            <td>${m.price}</td>
                            <td>${m.mobileName}</td>
                            <td>${m.yearOfProduction}</td>
                            <td>${m.quantity}</td>
                            <td>${m.notSale}</td>
                            <td>
                                <form action="MainController" method="GET" style="display: inline;" onsubmit="return confirm('Bạn có chắc muốn xóa sản phẩm này?')">
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="mobileId" value="${m.mobileId}">
                                    <button type="submit" class="btn-delete">Xóa</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:when>
        <c:otherwise>
            <c:if test="${empty allMobiles}">
                <p>Không có sản phẩm nào.</p>
            </c:if>
            <c:if test="${not empty allMobiles}">
                <table>
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Mô tả</th>
                            <th>Giá</th>
                            <th>Tên</th>
                            <th>Năm sản xuất</th>
                            <th>Số lượng</th>
                            <th>Không bán</th>
                            <th>Thao tác</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="m" items="${allMobiles}">
                            <tr>
                                <td>${m.mobileId}</td>
                                <td>${m.description}</td>
                                <td>${m.price}</td>
                                <td>${m.mobileName}</td>
                                <td>${m.yearOfProduction}</td>
                                <td>${m.quantity}</td>
                                <td>${m.notSale}</td>
                                <td>
                                    <form action="MainController" method="GET" style="display: inline;" onsubmit="return confirm('Bạn có chắc muốn xóa sản phẩm này?')">
                                        <input type="hidden" name="action" value="delete">
                                        <input type="hidden" name="mobileId" value="${m.mobileId}">
                                        <button type="submit" class="btn-delete">Xóa</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:if>
        </c:otherwise>
    </c:choose>
</body>
</html>

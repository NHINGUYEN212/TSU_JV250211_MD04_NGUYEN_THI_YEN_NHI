<%--
  Created by IntelliJ IDEA.
  User: nguyenthiyennhi
  Date: 4/10/25
  Time: 13:14
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Danh sach chuyen bay</title>
</head>
<body>
<h1>DANH SACH CAC CHUYEN BAY</h1>

<c:if test="${not empty message}">
  <div>${message}</div>
</c:if>

<c:if test="${not empty error}">
  <div>${error}</div>
</c:if>
<p>
  <c:url var="addUrl" value="/flights/new"/>
  <a href="${addUrl}">Them moi</a>
</p>
  <div>
    <p>Tim kiem</p>
    <form action="<c:url value='/flights'/>" method="get">
      <label>Tìm theo ten tuong doi:</label>
      <input type="text" name="searchName" placeholder="Nhap ten chuyen bay...">
      <button type="submit">Tìm</button>
    </form>

    <form action="<c:url value='/flights'/>" method="get">
      <label>Tìm theo điểm xuất phát và điểm đến</label>
      <input type="text" name="searchStart" placeholder="Diem xuat phat...">
      <input type="text" name="searchEnd" placeholder="Diem den...">
      <button type="submit">Tìm</button>
    </form>
</div>

<table border="1">
    <thead>
        <tr>
            <th>No</th>
            <th>ID</th>
            <th>Ten chuyen bay</th>
          <th>Anh</th>
          <th>Diem xuat phat</th>
          <th>Diem den</th>
          <th>Ngay khoi hanh</th>
          <th>Thoi gian bay</th>
          <th>Trang thai</th>
          <th>Hanh dong</th>

        </tr>
    </thead>
    <tbody>
        <c:forEach items="${flights}" var="flight" varStatus="loop">
            <tr>
                <td>${loop.index + 1}</td>
              <td>${flight.id}</td>
              <td>${flight.flightName}</td>
              <td>
                <img src="${flight.travelImage}" alt=" " width="100px"/>
              </td>
              <td>${flight.startingPoint}</td>
              <td>${flight.destination}</td>
              <td>${flight.departureDate}</td>
              <td>${flight.travelTime}</td>
              <td>${flight.status}</td>
              <td>
                <c:url var="editUrl" value="/flights/${flight.id}/edit"/>
                <a href="${editUrl}">Sua</a><br>

                <c:if test="${flight.status != 'COMPLETED'}">
                  <%-- SỬA LẠI ACTION CỦA FORM --%>
                  <c:url var="statusUrl" value="/flights/${flight.id}/status"/>
                  <form action="${statusUrl}" method="post" style="margin-top: 5px;">
                    <select name="status">
                      <option value="0" ${flight.status == 'CANCELLED' ? 'selected' : ''}>Huy</option>
                      <option value="1" ${flight.status == 'IN_PROGRESS' ? 'selected' : ''}>Dang thuc hien</option>
                      <option value="2" ${flight.status == 'COMPLETED' ? 'selected' : ''}>Hoan thanh</option>
                    </select>
                    <button type="submit">Doi trang thai</button>
                  </form>
                </c:if>

                <c:if test="${flight.status == 'COMPLETED'}">
                  <span>Da hoan thanh</span>
                </c:if>

              </td>



            </tr>
        </c:forEach>
    </tbody>
</table>

</body>
</html>


<%--
  Created by IntelliJ IDEA.
  User: nguyenthiyennhi
  Date: 4/10/25
  Time: 14:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head>
  <title>Them moi chuyen bay</title>
  <style>
    body { font-family: sans-serif; padding: 20px; }
    .form-group { margin-bottom: 15px; }
    .error { color: red; display: block; }
    input[type=text], input[type=number], input[type=date] { width: 300px; padding: 5px; }
  </style>
</head>
<body>
<h1>Them moi chuyen bay</h1>

<form:form modelAttribute="flightDTO" action="/flights" method="post" enctype="multipart/form-data">
  <div class="form-group">
    <form:label path="flightName">Ten chuyen bay:</form:label><br>
    <form:input path="flightName"/><br>
    <form:errors path="flightName" cssClass="error"/>
  </div>
  <div class="form-group">
    <form:label path="startingPoint">Diem xuat phat:</form:label><br>
    <form:input path="startingPoint"/><br>
    <form:errors path="startingPoint" cssClass="error"/>
  </div>
  <div class="form-group">
    <form:label path="destination">Diem den:</form:label><br>
    <form:input path="destination"/><br>
    <form:errors path="destination" cssClass="error"/>
  </div>
  <div class="form-group">
    <form:label path="departureDate">Ngay khoi hanh:</form:label><br>
    <form:input type="date" path="departureDate"/><br>
    <form:errors path="departureDate" cssClass="error"/>
  </div>
  <div class="form-group">
    <form:label path="travelTime">Thoi gian bay:</form:label><br>
    <form:input type="number" path="travelTime"/><br>
    <form:errors path="travelTime" cssClass="error"/>
  </div>
  <div class="form-group">
    <form:label path="timeUnit">Don vi thoi gian:</form:label><br>
    <form:input path="timeUnit"/><br>
    <form:errors path="timeUnit" cssClass="error"/>
  </div>
  <div class="form-group">
    <form:label path="travelImageFile">Anh chuyen bay:</form:label><br>
    <input type="file" name="travelImageFile"/><br>
    <form:errors path="travelImageFile" cssClass="error"/>
    <small style="color: #888;">Luu y: Neu co loi xay ra, ban can chon lai file anh.</small>
  </div>

  <button type="submit">Them moi</button>
  <a href="/flights">Huy</a>
</form:form>
</body>
</html>

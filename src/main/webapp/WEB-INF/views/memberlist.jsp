<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원 정보</title>
</head>
<body>
	<h2>회원 리스트</h2>
	<hr>
	<table border="1" cellspacing="0" cellpadding="0">
		<tr>
			<td>아이디<td>
			<td>이 름<td>
			<td>나 이<td>
		</tr>
		<c:forEach items="memberDtos" var="memberDto">
		<tr>
			<td>${memberDto.memberid}<td>
			<td>${memberDto.membername}<td>
			<td>${memberDto.memberage}<td>
		</tr>
		</c:forEach>
	</table>
</body>
</html>
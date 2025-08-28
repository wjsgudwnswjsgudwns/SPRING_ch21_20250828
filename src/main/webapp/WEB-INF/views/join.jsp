<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>회원가입</title>
</head>
<body>
	<h2>회원가입</h2>
	<hr>
	<form action="joinOk">
		아이디 : <input type="text" name="memberid"><br>
		비밀번호 : <input type="password" name="memberpw"><br>
		이 름 : <input type="text" name="membername"><br>
		나 이 : <input type="text" name="memberage"><br>
		<input type="submit" value="회원가입">
	</form>
</body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form method="post" action="./pass.do">
		<input type="hidden" name="idx" value="${param.idx}">
		<input type="hidden" name="mode" value="${mode}">
		<table border="1" width="100%">
			<tr>
				<td>비밀번호</td>
				<td><input type="password" name="pass"></td>
			</tr>
			<tr>
				<td colspan="2" align="center">
					<button type="submit">검증하기</button>
					<button type="reset">Reset</button>
					<button type="button" onclick="location.href='./list.do'">목록바로가기</button>
				</td>
			</tr>
		</table>
	</form>
</body>
</html>
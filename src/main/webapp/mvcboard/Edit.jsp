<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>파일첨부형 게시판 : 글수정</h2>
	<form name="writeFrm" method="post" action="./edit.do" enctype="multipart/form-data">
		<input type="hidden" name="idx" value="${dto.idx }">
		<input type="hidden" name="prevOfile" value="${dto.ofile }">
		<input type="hidden" name="prevSfile" value="${dto.sfile }">
		<table>
			<tr>
				<td>작성자</td>
				<td><input type="text" name="name" readonly value="${dto.name }"></td>
			</tr>
			<tr>
				<td>제목</td>
				<td><input type="text" name="title" value="${dto.title}"></td>
			</tr>
			<tr>
				<td>내용</td>
				<td><textarea style="width:100%; height:200px" name="content">${dto.content}</textarea></td>
			</tr>
			<tr>
				<td>첨부파일</td>
				<td><input type="file" name="ofile">${dto.ofile}</td>
			</tr>
			<!-- <tr>
				<td>비밀번호</td>
				<td><input type="password" name="pass"></td>
			</tr> -->
			<tr>
				<td colspan="2">
					<button type="submit">수정완료</button>
					<button type="reset">Reset</button>
					<button type="button" onclick="location.href='/mvcBoard/list.do'">목록 바로가기</button>
				</td>
			</tr>
		</table>
	</form>
</body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>파일첨부형 게시판 : 상세보기</h2>
	<table border="1" width="100%">
		<tr>
			<td>번호</td>
			<td>${dto.idx}</td>
		</tr>
		<tr>
			<td>작성자</td>
			<td>${dto.name}</td>
		</tr>
		<tr>
			<td>작성일</td>
			<td>${dto.postdate}</td>
		</tr>
		<tr>
			<td>조회수</td>
			<td>${dto.visitcount}</td>
		</tr>
		<tr>
			<td>제목</td>
			<td>${dto.title}</td>
		</tr>
		<tr>
			<td>내용</td>
			<td>
				${dto.content}
				<c:if test="${not empty dto.ofile and isImage eq true}">
					<br><img src="./Uploads/${dto.sfile }" style="max-width:200px;">
				</c:if>
			</td>
		</tr>
		<tr>
			<td>첨부파일</td>
			<td>
			<c:if test="${not empty dto.ofile}">
				${dto.ofile}
				<a href="./download.do?ofile=${dto.ofile}&sfile=${dto.sfile}&idx=${dto.idx}">
					[Down]
				</a>
			</c:if>
			</td>
		</tr>
		<tr>
			<td>다운로드수</td>
			<td>${dto.downcount}</td>
		</tr>
		
		<tr>
			<td colspan="2" align="center">
				<button type="button" onclick="location.href='./pass.do?idx=${dto.idx}&mode=edit'">수정하기</button>
				<button type="button" onclick="location.href='./pass.do?idx=${dto.idx}&mode=delete'">삭제하기</button>
				<button type="button" onclick="location.href='/mvcBoard/list.do'">목록보기</button>
			</td>
		</tr>
	</table>
</body>
</html>
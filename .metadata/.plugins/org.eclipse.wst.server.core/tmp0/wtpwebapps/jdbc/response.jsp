<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<%
		String capital = request.getParameter("rdb_captial");
	
		out.print("The Capital of india is:-"+capital);
	
	%>


</body>
</html>
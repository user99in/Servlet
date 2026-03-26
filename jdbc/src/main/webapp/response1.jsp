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
		String[] values = request.getParameterValues("check");
	String name = request.getParameter("texts");
	
		out.print("The sates of india is:-");
		
		for(String value:values   ){
			out.print(value+",");
		}
 out.print(name);
		
		
	
	%>




</body>
</html>
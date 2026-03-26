<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<font color="red">


<%
    String val = request.getParameter("value");

    if (val != null && !val.trim().isEmpty()) {
        out.print("🔥  " + val.toUpperCase() + " 🔥");
    } else {
        out.print("✨ Start typing something magical...");
    }
%>
</font>

</body>
</html>
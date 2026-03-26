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
    String msg = request.getParameter("value");

    if(msg != null){
        msg = msg.toLowerCase();

        if(msg.contains("hello") || msg.contains("hi")){
            out.print("👋 Hello! How can I help you?");
        }
        else if(msg.contains("name")){
            out.print("🤖 I am your AI assistant!");
        }
        else if(msg.contains("java")){
            out.print("☕ Java is powerful! You're doing great!");
        }
        else if(msg.contains("bye")){
            out.print("👋 Goodbye! See you soon!");
        }
        else{
            out.print("😄 Interesting... tell me more!");
        }
    }
%>

</body>
</html>
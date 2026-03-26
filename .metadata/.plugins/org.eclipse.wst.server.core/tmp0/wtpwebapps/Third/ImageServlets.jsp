<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

 	

<form action="ImageServlet" method="post" enctype="multipart/form-data">

Name: <input type="text" name="txt_name"><br><br>

Select Image: <input type="file" name="file_upload"><br><br>

<input type="submit" value="Upload">

</form>


</body>
</html>
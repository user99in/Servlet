<!DOCTYPE html>
<html>
<head>
    <title>Upload Image</title>
</head>
<body>

<h2>Upload Image</h2>

<form action="upload" method="post" enctype="multipart/form-data">
    Name: <input type="text" name="txt_name" required><br><br>
    Select Image: <input type="file" name="file_upload" required><br><br>
    <input type="submit" value="Upload">
</form>

<br>
<a href="view">View Images</a>

</body>
</html>
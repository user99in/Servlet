<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%
String username = request.getParameter("username");
String password = request.getParameter("password");

if(username != null && password != null){
    if("admin".equals(username) && "1234".equals(password)){
        session.setAttribute("user", username);
    } else {
        response.sendRedirect("login.jsp");
        return;
    }
}

if(session.getAttribute("user") == null){
    response.sendRedirect("login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<title>Dashboard</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<style>
*{margin:0;padding:0;box-sizing:border-box;font-family:'Segoe UI',sans-serif;}
body{background:#f4f6f9;padding:20px;}
.container{max-width:1000px;margin:auto;}
.header{
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin-bottom:20px;
}
.header h2{color:#333;}
.logout{
    text-decoration:none;
    background:#764ba2;
    color:white;
    padding:8px 15px;
    border-radius:6px;
}
.card{
    background:white;
    padding:25px;
    border-radius:12px;
    box-shadow:0 8px 20px rgba(0,0,0,0.08);
    margin-bottom:20px;
}
.form-grid{
    display:grid;
    grid-template-columns:1fr 1fr 1fr auto;
    gap:10px;
}
input,select{
    padding:10px;
    border:1px solid #ddd;
    border-radius:6px;
}
button{
    padding:10px;
    background:#667eea;
    color:white;
    border:none;
    border-radius:6px;
    cursor:pointer;
}
button:hover{background:#5563c1;}
.table-card{
    overflow-x:auto;
}
table{
    width:100%;
    border-collapse:collapse;
}
thead{
    background:linear-gradient(135deg,#667eea,#764ba2);
    color:white;
}
th, td{
    padding:14px;
    text-align:center;
}
tbody tr:nth-child(even){
    background:#f8f9ff;
}
tbody tr:hover{
    background:#eef1ff;
}
.delete-btn{
    background:#ff4d4d;
    border:none;
    padding:6px 12px;
    color:white;
    border-radius:6px;
    cursor:pointer;
}
.delete-btn:hover{
    background:#e60000;
}
@media(max-width:768px){
    .form-grid{
        grid-template-columns:1fr;
    }
}
</style>
</head>
<body>

<div class="container">

<div class="header">
<h2>Hello <%= session.getAttribute("user") %> 👋</h2>
<a class="logout" href="logout.jsp">Logout</a>
</div>

<div class="card">
<div class="form-grid">
<input type="text" id="name" placeholder="Name">
<input type="text" id="phone" placeholder="Phone">
<select id="type">
    <option>Personal</option>
    <option>Office</option>
    <option>Other</option>
</select>
<button onclick="addEntry()">Add</button>
</div>
</div>

<div class="card table-card">
<table>
<thead>
<tr>
<th>Name</th>
<th>Phone</th>
<th>Type</th>
<th>Action</th>
</tr>
</thead>
<tbody id="dataTable">
<tr>
<td colspan="4" style="color:#888;">No entries added yet</td>
</tr>
</tbody>
</table>
</div>

</div>

<script>
function loadData(){
    let data = JSON.parse(localStorage.getItem("workData")) || [];
    let table = document.getElementById("dataTable");
    table.innerHTML="";

    if(data.length === 0){
        table.innerHTML = `<tr>
            <td colspan="4" style="color:#888;">No entries added yet</td>
        </tr>`;
        return;
    }

    data.forEach((item,index)=>{
        table.innerHTML += `
        <tr>
            <td>${item.name}</td>
            <td>${item.phone}</td>
            <td>${item.type}</td>
            <td><button class="delete-btn" onclick="deleteEntry(${index})">Delete</button></td>
        </tr>`;
    });
}

function addEntry(){
    let name=document.getElementById("name").value;
    let phone=document.getElementById("phone").value;
    let type=document.getElementById("type").value;

    if(name==""||phone==""){alert("Fill all fields");return;}

    let data=JSON.parse(localStorage.getItem("workData"))||[];
    data.push({name,phone,type});
    localStorage.setItem("workData",JSON.stringify(data));

    document.getElementById("name").value="";
    document.getElementById("phone").value="";
    loadData();
}

function deleteEntry(index){
    let data=JSON.parse(localStorage.getItem("workData"))||[];
    data.splice(index,1);
    localStorage.setItem("workData",JSON.stringify(data));
    loadData();
}

window.onload=loadData;
</script>

</body>
</html>
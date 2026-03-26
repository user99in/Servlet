<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>AI Chat UI</title>

<style>
body {
    background: #0f172a;
    font-family: Arial;
    color: white;
    display: flex;
    justify-content: center;
    align-items: center;
    height: 100vh;
}

/* Chat container */
.chat-box {
    width: 400px;
    height: 500px;
    background: #1e293b;
    border-radius: 15px;
    box-shadow: 0 0 25px cyan;
    display: flex;
    flex-direction: column;
}

/* Messages */
.messages {
    flex: 1;
    padding: 15px;
    overflow-y: auto;
}

/* User message */
.user {
    text-align: right;
    margin: 10px;
}

.user span {
    background: cyan;
    color: black;
    padding: 10px;
    border-radius: 10px;
}

/* Bot message */
.bot {
    text-align: left;
    margin: 10px;
}

.bot span {
    background: #334155;
    padding: 10px;
    border-radius: 10px;
    box-shadow: 0 0 10px #00ffcc;
}

/* Input area */
.input-area {
    display: flex;
    border-top: 1px solid #444;
}

input {
    flex: 1;
    padding: 10px;
    border: none;
    outline: none;
}

button {
    background: cyan;
    border: none;
    padding: 10px 15px;
    cursor: pointer;
}
</style>

<script>
function sendMessage() {
    var input = document.getElementById("msg");
    var message = input.value;

    if(message.trim() === "") return;

    // Add user message
    var chat = document.getElementById("chat");
    chat.innerHTML += "<div class='user'><span>" + message + "</span></div>";

    var xhr = new XMLHttpRequest();
    xhr.open("GET", "output.jsp?value=" + message, true);

    xhr.onreadystatechange = function () {
        if (xhr.readyState === 4 && xhr.status === 200) {
            chat.innerHTML += "<div class='bot'><span>" + xhr.responseText + "</span></div>";
            chat.scrollTop = chat.scrollHeight;
        }
    };

    xhr.send();

    input.value = "";
}
</script>

</head>
<body>

<div class="chat-box">
    <div id="chat" class="messages"></div>

    <div class="input-area">
        <input type="text" id="msg" placeholder="Ask something...">
        <button onclick="sendMessage()">Send</button>
    </div>
</div>

</body>
</html>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>영화관 좌석 예매 - 회원가입</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/style.css">
</head>
<body class="auth">
<main class="auth-panel">
    <h1>회원가입</h1>
    <% if (request.getAttribute("error") != null) { %>
    <div class="error"><%= request.getAttribute("error") %></div>
    <% } %>
    <form method="post" action="<%= request.getContextPath() %>/signup">
        <label>아이디</label>
        <input name="username" required>
        <label>비밀번호</label>
        <input type="password" name="password" required>
        <label>이름</label>
        <input name="displayName" required>
        <button type="submit">가입하기</button>
    </form>
    <a href="<%= request.getContextPath() %>/login">로그인으로 돌아가기</a>
</main>
</body>
</html>

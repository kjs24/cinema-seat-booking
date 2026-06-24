<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>영화관 좌석 예매 - 로그인</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/style.css">
</head>
<body class="auth">
<main class="auth-panel">
    <h1>영화관 좌석 예매</h1>
    <p>로그인 후 좌석을 예매할 수 있습니다.</p>
    <% if (request.getParameter("joined") != null) { %>
    <div class="notice">회원가입이 완료되었습니다. 로그인하세요.</div>
    <% } %>
    <% if (request.getAttribute("error") != null) { %>
    <div class="error"><%= request.getAttribute("error") %></div>
    <% } %>
    <form method="post" action="<%= request.getContextPath() %>/login">
        <label>아이디</label>
        <input name="username" required>
        <label>비밀번호</label>
        <input type="password" name="password" required>
        <button type="submit">로그인</button>
    </form>
    <a href="<%= request.getContextPath() %>/signup">회원가입</a>
    <p class="hint">테스트 계정: demo / demo1234</p>
</main>
</body>
</html>

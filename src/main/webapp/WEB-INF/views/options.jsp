<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.example.cinema.model.Movie" %>
<!doctype html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>인원 선택</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/style.css">
</head>
<body>
<% Movie movie = (Movie) request.getAttribute("movie"); %>
<header class="topbar">
    <div>
        <h1>인원 선택</h1>
        <p><%= movie.getTitle() %> / <%= movie.getShowTime() %></p>
    </div>
    <nav><a href="<%= request.getContextPath() %>/movies">영화 목록</a></nav>
</header>
<main class="page narrow">
    <% if (request.getAttribute("error") != null) { %>
    <div class="error"><%= request.getAttribute("error") %></div>
    <% } %>
    <form class="option-form" method="post" action="<%= request.getContextPath() %>/booking/options">
        <input type="hidden" name="movieId" value="<%= movie.getId() %>">
        <label>어린이 <span><%= movie.getChildPrice() %>원</span></label>
        <select name="childCount">
            <option value="0">0명</option><option value="1">1명</option><option value="2">2명</option><option value="3">3명</option>
        </select>
        <label>청소년 <span><%= movie.getTeenPrice() %>원</span></label>
        <select name="teenCount">
            <option value="0">0명</option><option value="1">1명</option><option value="2">2명</option><option value="3">3명</option>
        </select>
        <label>성인 <span><%= movie.getAdultPrice() %>원</span></label>
        <select name="adultCount">
            <option value="0">0명</option><option value="1">1명</option><option value="2">2명</option><option value="3">3명</option><option value="4">4명</option>
        </select>
        <button type="submit">좌석 선택으로 이동</button>
    </form>
</main>
</body>
</html>

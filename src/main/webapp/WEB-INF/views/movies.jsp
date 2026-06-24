<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.example.cinema.model.Movie" %>
<%@ page import="com.example.cinema.model.User" %>
<%@ page import="java.util.List" %>
<!doctype html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>영화 선택</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/style.css">
</head>
<body>
<%
    User loginUser = (User) session.getAttribute("loginUser");
    List<Movie> movies = (List<Movie>) request.getAttribute("movies");
%>
<header class="topbar">
    <div>
        <h1>영화관 예매 홈</h1>
        <p>영화를 선택하고 예매를 진행하세요.</p>
    </div>
    <nav>
        <a href="<%= request.getContextPath() %>/mypage">마이페이지</a>
        <form method="post" action="<%= request.getContextPath() %>/logout">
            <span><%= loginUser.getDisplayName() %>님</span>
            <button type="submit">로그아웃</button>
        </form>
    </nav>
</header>
<main class="page">
    <section class="movie-grid">
        <% for (Movie movie : movies) { %>
        <article class="movie-card">
            <img class="poster" src="<%= request.getContextPath() %>/<%= movie.getPosterPath() %>" alt="<%= movie.getTitle() %> 포스터">
            <h2><%= movie.getTitle() %></h2>
            <p><%= movie.getRating() %></p>
            <p>상영 시간: <%= movie.getShowTime() %></p>
            <p>어린이 <%= movie.getChildPrice() %>원 / 청소년 <%= movie.getTeenPrice() %>원 / 성인 <%= movie.getAdultPrice() %>원</p>
            <a class="primary-link" href="<%= request.getContextPath() %>/booking/options?movieId=<%= movie.getId() %>">예매하기</a>
        </article>
        <% } %>
    </section>
</main>
</body>
</html>

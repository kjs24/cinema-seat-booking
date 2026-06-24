<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.example.cinema.model.BookingSummary" %>
<%@ page import="com.example.cinema.model.User" %>
<%@ page import="java.util.List" %>
<!doctype html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>마이페이지</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/style.css">
</head>
<body>
<%
    User loginUser = (User) session.getAttribute("loginUser");
    List<BookingSummary> bookings = (List<BookingSummary>) request.getAttribute("bookings");
%>
<header class="topbar">
    <div>
        <h1>마이페이지</h1>
        <p><%= loginUser.getDisplayName() %>님의 예매 현황</p>
    </div>
    <nav><a href="<%= request.getContextPath() %>/movies">영화 목록</a></nav>
</header>
<main class="page">
    <% if (bookings.isEmpty()) { %>
    <div class="empty">현재 예매 내역이 없습니다.</div>
    <% } %>
    <section class="booking-list">
        <% for (BookingSummary booking : bookings) { %>
        <article class="booking-card">
            <h2><%= booking.getMovieTitle() %></h2>
            <p>상영 시간: <%= booking.getShowTime() %></p>
            <p>좌석: <%= booking.getSeatCodes() %></p>
            <p>인원: 어린이 <%= booking.getChildCount() %>, 청소년 <%= booking.getTeenCount() %>, 성인 <%= booking.getAdultCount() %></p>
            <p>금액: <%= booking.getTotalPrice() %>원 / 예매일: <%= booking.getCreatedAt() %></p>
            <form method="post" action="<%= request.getContextPath() %>/booking/cancel">
                <input type="hidden" name="bookingId" value="<%= booking.getId() %>">
                <button type="submit">예매 취소</button>
            </form>
        </article>
        <% } %>
    </section>
</main>
</body>
</html>

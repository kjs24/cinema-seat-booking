<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.example.cinema.model.Seat" %>
<%@ page import="com.example.cinema.model.Movie" %>
<%@ page import="com.example.cinema.model.BookingRequest" %>
<%@ page import="java.util.List" %>
<!doctype html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>좌석 선택</title>
    <link rel="stylesheet" href="<%= request.getContextPath() %>/style.css">
</head>
<body>
<%
    Movie movie = (Movie) request.getAttribute("movie");
    BookingRequest booking = (BookingRequest) request.getAttribute("booking");
    List<Seat> seats = (List<Seat>) request.getAttribute("seats");
    Object seatError = session.getAttribute("seatError");
    session.removeAttribute("seatError");
%>
<header class="topbar">
    <div>
        <h1>좌석 선택</h1>
        <p><%= movie.getTitle() %> / 총 <%= booking.getTotalCount() %>명</p>
    </div>
    <nav><a href="<%= request.getContextPath() %>/movies">처음부터 다시</a></nav>
</header>
<main class="booking">
    <% if (seatError != null) { %>
    <div class="error"><%= seatError %></div>
    <% } %>
    <section class="screen">SCREEN</section>
    <form method="post" action="<%= request.getContextPath() %>/booking/create">
        <section class="seat-grid">
            <% for (Seat seat : seats) {
                String css = seat.isReserved() ? "seat reserved" : "seat available";
            %>
            <label class="<%= css %>">
                <strong><%= seat.getSeatCode() %></strong>
                <% if (seat.isReserved()) { %>
                <span>예매 완료</span>
                <% } else { %>
                <input type="checkbox" name="seatId" value="<%= seat.getId() %>">
                <% } %>
            </label>
            <% } %>
        </section>
        <button class="wide-button" type="submit">선택한 좌석 예매</button>
    </form>
    <p class="hint">선택해야 하는 좌석 수: <%= booking.getTotalCount() %>석</p>
</main>
</body>
</html>

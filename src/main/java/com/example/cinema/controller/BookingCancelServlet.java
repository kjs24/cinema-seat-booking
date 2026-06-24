package com.example.cinema.controller;

import com.example.cinema.dao.DaoFactory;
import com.example.cinema.model.User;
import com.example.cinema.service.BookingService;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/booking/cancel")
public class BookingCancelServlet extends HttpServlet {
    private final BookingService bookingService = new BookingService(DaoFactory.seatDao(), DaoFactory.bookingDao());

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        int bookingId = Integer.parseInt(request.getParameter("bookingId"));
        bookingService.cancelBooking(bookingId, user.getId());
        response.sendRedirect(request.getContextPath() + "/mypage");
    }
}

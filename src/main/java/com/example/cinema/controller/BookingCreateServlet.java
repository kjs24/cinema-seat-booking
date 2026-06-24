package com.example.cinema.controller;

import com.example.cinema.dao.DaoFactory;
import com.example.cinema.model.BookingRequest;
import com.example.cinema.model.User;
import com.example.cinema.service.BookingService;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/booking/create")
public class BookingCreateServlet extends HttpServlet {
    private final BookingService bookingService = new BookingService(DaoFactory.seatDao(), DaoFactory.bookingDao());

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("loginUser");
        BookingRequest pending = (BookingRequest) request.getSession().getAttribute("pendingBooking");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        if (pending == null) {
            response.sendRedirect(request.getContextPath() + "/movies");
            return;
        }
        String[] values = request.getParameterValues("seatId");
        int[] seatIds = new int[values == null ? 0 : values.length];
        for (int i = 0; i < seatIds.length; i++) {
            seatIds[i] = Integer.parseInt(values[i]);
        }
        try {
            bookingService.createBooking(user.getId(), pending, seatIds);
            request.getSession().removeAttribute("pendingBooking");
            response.sendRedirect(request.getContextPath() + "/mypage");
        } catch (IllegalArgumentException e) {
            request.getSession().setAttribute("seatError", e.getMessage());
            response.sendRedirect(request.getContextPath() + "/booking/seats");
        }
    }
}

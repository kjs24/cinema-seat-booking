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

@WebServlet("/mypage")
public class MyPageServlet extends HttpServlet {
    private final BookingService bookingService = new BookingService(DaoFactory.seatDao(), DaoFactory.bookingDao());

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        request.setAttribute("bookings", bookingService.getMyBookings(user.getId()));
        request.getRequestDispatcher("/WEB-INF/views/mypage.jsp").forward(request, response);
    }
}

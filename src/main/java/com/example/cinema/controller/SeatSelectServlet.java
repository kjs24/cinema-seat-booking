package com.example.cinema.controller;

import com.example.cinema.dao.DaoFactory;
import com.example.cinema.model.BookingRequest;
import com.example.cinema.model.User;
import com.example.cinema.service.BookingService;
import com.example.cinema.service.MovieService;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/booking/seats")
public class SeatSelectServlet extends HttpServlet {
    private final BookingService bookingService = new BookingService(DaoFactory.seatDao(), DaoFactory.bookingDao());
    private final MovieService movieService = new MovieService(DaoFactory.movieDao());

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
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
        request.setAttribute("movie", movieService.getMovie(pending.getMovieId()));
        request.setAttribute("booking", pending);
        request.setAttribute("seats", bookingService.getSeats(pending.getMovieId(), user.getId()));
        request.getRequestDispatcher("/WEB-INF/views/seats.jsp").forward(request, response);
    }
}

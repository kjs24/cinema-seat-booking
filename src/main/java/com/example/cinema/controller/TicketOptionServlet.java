package com.example.cinema.controller;

import com.example.cinema.dao.DaoFactory;
import com.example.cinema.model.BookingRequest;
import com.example.cinema.model.Movie;
import com.example.cinema.model.User;
import com.example.cinema.service.MovieService;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/booking/options")
public class TicketOptionServlet extends HttpServlet {
    private final MovieService movieService = new MovieService(DaoFactory.movieDao());

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        int movieId = Integer.parseInt(request.getParameter("movieId"));
        request.setAttribute("movie", movieService.getMovie(movieId));
        request.getRequestDispatcher("/WEB-INF/views/options.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int movieId = Integer.parseInt(request.getParameter("movieId"));
        int childCount = parseCount(request.getParameter("childCount"));
        int teenCount = parseCount(request.getParameter("teenCount"));
        int adultCount = parseCount(request.getParameter("adultCount"));
        BookingRequest bookingRequest = new BookingRequest(movieId, childCount, teenCount, adultCount);
        if (bookingRequest.getTotalCount() <= 0) {
            Movie movie = movieService.getMovie(movieId);
            request.setAttribute("movie", movie);
            request.setAttribute("error", "예매 인원을 1명 이상 선택하세요.");
            request.getRequestDispatcher("/WEB-INF/views/options.jsp").forward(request, response);
            return;
        }
        request.getSession().setAttribute("pendingBooking", bookingRequest);
        response.sendRedirect(request.getContextPath() + "/booking/seats");
    }

    private int parseCount(String value) {
        return value == null || value.isBlank() ? 0 : Integer.parseInt(value);
    }
}

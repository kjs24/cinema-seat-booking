package com.example.cinema.controller;

import com.example.cinema.dao.DaoFactory;
import com.example.cinema.model.User;
import com.example.cinema.service.MovieService;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/movies")
public class MovieListServlet extends HttpServlet {
    private final MovieService movieService = new MovieService(DaoFactory.movieDao());

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("loginUser");
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }
        request.setAttribute("movies", movieService.getMovies());
        request.setAttribute("daoMode", System.getenv().getOrDefault("DAO_MODE", "db"));
        request.getRequestDispatcher("/WEB-INF/views/movies.jsp").forward(request, response);
    }
}

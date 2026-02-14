package com.dat.controller;

import com.dat.dao.MatBangDAO;
import com.dat.model.MatBang;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/matbang")
public class MatBangServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        MatBangDAO dao = new MatBangDAO();
        List<MatBang> list = dao.getAll();

        request.setAttribute("list", list);

        request.getRequestDispatcher("matbang.jsp")
                .forward(request, response);
    }
}

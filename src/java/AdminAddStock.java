/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.awt.Dialog;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Hares
 */
public class AdminAddStock extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PrintWriter pw = response.getWriter();

        String consumer = request.getParameter("conselect");
        String cat = request.getParameter("category");
        String item = request.getParameter("item");
        String qty = request.getParameter("quantity");
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/storedb", "root", "mirza197");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("insert into main_stock(consumer,category,items,quantity) values('" + consumer + "','" + cat + "','" + item + "','" + qty + "')");
            response.sendRedirect("stocks.html");

        } catch (Exception ex) {
            System.out.println(ex);
        }
    }
}

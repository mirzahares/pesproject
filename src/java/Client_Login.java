/*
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
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Hares
 */
public class Client_Login extends HttpServlet {

   
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        PrintWriter pw = response.getWriter();
        String user = request.getParameter("user");
        String pass = request.getParameter("pass");
        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/storedb", "root", "mirza197");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from userlogin where username ='" + user + "'");
            String username = null;
            String password = null;
            while (rs.next()) {
                username = rs.getString(2);
                password = rs.getString(3);
            }
            if (username.equals(user) && password.equals(pass)) {
                System.out.println("successfully");

                HttpSession session = request.getSession();
                session.setAttribute("usernameclient", user);
                System.out.println(user);
                response.sendRedirect("client_dashboard.jsp");

            } else {
                System.out.println("try again");
                response.sendRedirect("client_index.jsp");
            }
        } catch (Exception ex) {
            System.out.println(ex);
        }

    }
}

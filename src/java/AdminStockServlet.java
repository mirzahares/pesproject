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
public class AdminStockServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("html/Text");
        PrintWriter pw = response.getWriter();
        pw.println("<html>");
        pw.println("<form action=\"./admin_stocks.html\" method=\"post\">");

        pw.print("<table border=4 ><tr> <th>ID</th> <th>USERNAME</th> <th>PASSWORD</th> </tr>");

        try {
            Class.forName("com.mysql.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/storedb", "root", "mirza197");
            //String s = "select password from admilogin where username ='" + u + "'";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("select * from adminlogin");
            while (rs.next()) {
                pw.print("<tr><td>");
                pw.print(rs.getInt(1));
                pw.print("</td>");

                pw.print("<td>");
                pw.print(rs.getString(2));
                pw.print("</td>");

                pw.print("<td>");
                pw.print(rs.getString(3));
                pw.print("</td>");

                pw.print("</tr>");

            }
        } catch (Exception ex) {
            System.out.println(ex);
        }
        pw.print("</table> ");

        /* String u = request.getParameter("user");
         String p = request.getParameter("pass");
         try {
         Class.forName("com.mysql.jdbc.Driver");
         Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/storedb", "root", "mirza197");
         Statement st = con.createStatement();
         ResultSet rs = st.executeQuery("select * from adminlogin where username ='" + u + "'");
         String username = null;
         String password = null;
         while (rs.next()) {
         username = rs.getString(2);
         password = rs.getString(3);
         }
         if (username.equals(u) && password.equals(p)) {
         System.out.println("successfully");
         response.sendRedirect("admin_home.html");
         } else {
         System.out.println("try again");
         response.sendRedirect("index.html");
         }
         } catch (Exception ex) {
         System.out.println(ex);
         }
         */
    }
}

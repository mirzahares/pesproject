/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Connection;

/**
 *
 * @author Hares
 */
public class ClientProfile extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String driver = "com.mysql.jdbc.Driver";
        String connectionUrl = "jdbc:mysql://localhost:3306/";
        String database = "storedb";
        String userid = "root";
        String password = "mirza197";
        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

    //   String u = (String) request.getAttribute("usernameid");
        //   System.out.println(u);
        String username = request.getParameter("textuser");
        String name = request.getParameter("textname");
        String depart = request.getParameter("textdepart");
        String mob = request.getParameter("textmob");
        String phone = request.getParameter("textphone");
        String email = request.getParameter("textemail");
        String pass = request.getParameter("textpass");
        String rpass = request.getParameter("repass");
        String acc = "16-3-2019";
        String btnaction = null;

        // UPDATE DATA;
        btnaction = request.getParameter("action");
        if (("Update".equals(btnaction))) {
            String oldpass = null;
            try {
                connection = DriverManager.getConnection(connectionUrl + database, userid, password);
                statement = connection.createStatement();
                if (pass.equals(rpass)) {

                    statement = connection.createStatement();
                    int i = statement.executeUpdate("update user_profile set name='" + name + "' ,department='" + depart + "',mobile='" + mob + "',phone='" + phone + "',gmail='" + email + "',ppassword='" + rpass + "' where username='hodcse'");
                    response.sendRedirect("client_dashboard.jsp");
                    System.out.println("Updated");
                } else {
                    System.out.println("Password not matched");
                }

            } catch (Exception e) {
                System.out.print(e);
                e.printStackTrace();

            }
        } else if (("Cancel".equals(btnaction))) {
        }

        if (request.getParameter("submit") != null && request.getParameter("submit").equals("Submit")) {

        } else {

        }
        
    }
}

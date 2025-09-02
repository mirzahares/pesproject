/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import static java.lang.System.out;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

/**
 *
 * @author Hares
 */
public class FileHandler extends HttpServlet {

    private final String UPLOAD_DIRECTORY = "E:/Uploads";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        out.println("ss");
        if (ServletFileUpload.isMultipartContent(request)) {
            try {
                List<FileItem> multiparts = new ServletFileUpload(
                        new DiskFileItemFactory()).parseRequest(request);

                for (FileItem item : multiparts) {
                    if (!item.isFormField()) {
                        String name = new File(item.getName()).getName();
                        if (item.getSize() > 0) {
                            String ext = name.substring(name.lastIndexOf(".") + 1);
                            String filename = item.getFieldName() + "." + ext;
                            File file = new File(UPLOAD_DIRECTORY + File.separator + filename);
                            try {
                                if (file.exists()) {
                                    file.delete();
                                }
                            } catch (Exception e) {
                            }
                            item.write(file);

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

                            try {
                                connection = DriverManager.getConnection(connectionUrl + database, userid, password);
                                statement = connection.createStatement();
                                int i = statement.executeUpdate("update documents set path = '" + filename + "' where filename like '" + item.getFieldName() + "'");
                                System.out.println("Inserted");
                                response.sendRedirect("documentsview.jsp");
                            } catch (Exception e) {
                                System.out.print(e);
                                e.printStackTrace();
                            }
                        }

                    }
                }

                //File uploaded successfully
                System.out.println("Uploaded");
                request.setAttribute("message", "File Uploaded Successfully");
            } catch (Exception ex) {
                request.setAttribute("message", "File Upload Failed due to " + ex);
            }

        } else {
            request.setAttribute("message",
                    "Sorry this Servlet only handles file upload request");
        }

    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}

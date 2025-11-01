/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author QUYDAM
 */
public class MainController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        // Determine action
        String action = request.getParameter("action");
        if (action == null) {
            action = "";
        }
        switch (action.toLowerCase()) {
            case "login":
                // Forward to LoginController for login handling
                request.getRequestDispatcher("/LoginController").forward(request, response);
                return;
            case "logout":
                // Forward to LogoutController for logout handling
                request.getRequestDispatcher("/LogoutController").forward(request, response);
                return;
            case "search":
                // Forward to DeviceSearchController for search handling
                request.getRequestDispatcher("/DeviceSearchController").forward(request, response);
                return;
            case "delete":
                // Forward to DeleteDeviceController for delete handling
                request.getRequestDispatcher("/DeleteDeviceController").forward(request, response);
                return;
            default:
                // Default handling (no specific action)
                try ( PrintWriter out = response.getWriter()) {
                    out.println("<h2>Welcome to the application</h2>");
                }
                break;
        }
    }

    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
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
        processRequest(request, response);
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

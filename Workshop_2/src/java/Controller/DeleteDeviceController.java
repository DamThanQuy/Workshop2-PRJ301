/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.MobileDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author QUYDAM
 */
public class DeleteDeviceController extends HttpServlet {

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
        // Lấy tham số mobileId từ request
        String mobileIdParam = request.getParameter("mobileId");
        
        // Validate mobileId
        if (mobileIdParam == null || mobileIdParam.trim().isEmpty()) {
            request.setAttribute("error", "ID sản phẩm không hợp lệ");
            request.getRequestDispatcher("/DashboardController").forward(request, response);
            return;
        }
        
        try {
            // Chuyển đổi sang int
            int mobileId = Integer.parseInt(mobileIdParam);
            
            // Gọi DAO để xóa thiết bị (set notSale = 1)
            MobileDAO mobileDAO = new MobileDAO();
            boolean deleted = mobileDAO.deleteDevice(mobileId);
            
            // Kiểm tra kết quả và đặt message
            if (deleted) {
                request.setAttribute("message", "Đã xóa sản phẩm thành công");
            } else {
                request.setAttribute("error", "Không tìm thấy sản phẩm để xóa");
            }
        } catch (NumberFormatException e) {
            // Nếu mobileId không phải là số
            request.setAttribute("error", "ID sản phẩm không hợp lệ");
        }
        
        // Forward về DashboardController để hiển thị lại danh sách
        request.getRequestDispatcher("/DashboardController").forward(request, response);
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
        return "Delete device controller";
    }

}

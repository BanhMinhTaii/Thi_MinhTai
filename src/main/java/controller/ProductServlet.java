package controller;

import dao.SanPhamDAO;
import dao.TheLoaiDAO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.SanPham;
import model.TheLoai;

@WebServlet(name = "ProductServlet", urlPatterns = {"/san-pham"})
public class ProductServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String maLoai = request.getParameter("maloai");
        
        TheLoaiDAO theLoaiDAO = new TheLoaiDAO();
        SanPhamDAO sanPhamDAO = new SanPhamDAO();
        
        // Nếu không chọn thể loại, mặc định hiển thị "Tập luyện"
        if (maLoai == null || maLoai.isEmpty()) {
            TheLoai defaultTheLoai = theLoaiDAO.getTheLoaiByTen("Tập luyện");
            if (defaultTheLoai != null) {
                maLoai = defaultTheLoai.getMaLoai();
            }
        }
        
        // Lấy danh sách thể loại
        List<TheLoai> listTheLoai = theLoaiDAO.getAllTheLoai();
        
        // Lấy thể loại được chọn
        TheLoai selectedTheLoai = theLoaiDAO.getTheLoaiById(maLoai);
        
        // Lấy danh sách sản phẩm theo thể loại
        List<SanPham> listSanPham = sanPhamDAO.getSanPhamByMaLoai(maLoai);
        
        // Đếm số lượng sản phẩm
        int count = sanPhamDAO.countSanPhamByMaLoai(maLoai);
        
        request.setAttribute("listTheLoai", listTheLoai);
        request.setAttribute("selectedTheLoai", selectedTheLoai);
        request.setAttribute("listSanPham", listSanPham);
        request.setAttribute("count", count);
        request.setAttribute("maLoai", maLoai);
        
        request.getRequestDispatcher("product.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}


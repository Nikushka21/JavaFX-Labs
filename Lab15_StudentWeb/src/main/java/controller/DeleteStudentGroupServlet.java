package controller;
import dao.StudentDao;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
@WebServlet("/deletestudentGroup")
public class DeleteStudentGroupServlet extends HttpServlet {
    private final StudentDao dao = new StudentDao();
    @Override protected void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
        try {
            dao.deleteStudentGroup(Long.parseLong(request.getParameter("id")));
            response.sendRedirect(request.getContextPath()+"/studentGroup?deleted=1");
        } catch(IllegalArgumentException e) { response.sendError(400); }
        catch(SQLException e) { log("Delete failed",e); response.sendRedirect(request.getContextPath()+"/studentGroup?deleteError=1"); }
    }
}

package controller;
import dao.StudentDao;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
@WebServlet("/deletestudent")
public class DeleteStudentServlet extends HttpServlet {
    private final StudentDao dao = new StudentDao();
    @Override protected void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
        try {
            dao.deleteStudent(Long.parseLong(request.getParameter("id")));
            response.sendRedirect(request.getContextPath()+"/student?deleted=1");
        } catch(IllegalArgumentException e) { response.sendError(400); }
        catch(SQLException e) { log("Delete failed",e); response.sendRedirect(request.getContextPath()+"/student?deleteError=1"); }
    }
}

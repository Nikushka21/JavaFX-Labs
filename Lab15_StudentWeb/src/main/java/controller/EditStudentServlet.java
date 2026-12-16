package controller;
import dao.StudentDao;
import domain.Student;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
@WebServlet("/editstudent")
public class EditStudentServlet extends HttpServlet {
    private final StudentDao dao = new StudentDao();
    private String required(HttpServletRequest r, String key) {
        String value=r.getParameter(key);
        if(value==null || value.trim().isEmpty()) throw new IllegalArgumentException(key);
        return value.trim();
    }
    private void show(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
        long id=Long.parseLong(required(request,"id"));
        request.setAttribute("groups", dao.groups());
        request.setAttribute("students", dao.students());
        for (Student item : dao.students()) {
            if(item.getId().equals(id)) {
                request.setAttribute("editing", item);
                request.getRequestDispatcher("/views/editstudent.jsp").forward(request,response);
                return;
            }
        }
        response.sendError(404);
    }
    @Override protected void doGet(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException {
        try { show(request,response); } catch(IllegalArgumentException e) { response.sendError(400); } catch(SQLException e) { throw new ServletException(e); }
    }
    @Override protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            dao.updateStudent(required(request,"lastName"), required(request,"firstName"), required(request,"middleName"), java.sql.Date.valueOf(required(request,"birthDate")), Long.parseLong(required(request,"idGroup")), required(request,"phone"), required(request,"email"), Long.parseLong(required(request,"id")));
            response.sendRedirect(request.getContextPath()+"/student?updated=1");
        } catch(IllegalArgumentException | SQLException e) {
            log("Update failed",e);
            request.setAttribute("error","Не удалось сохранить изменения. Проверьте данные.");
            doGet(request,response);
        }
    }
}

package controller;
import dao.StudentDao;
import domain.StudentGroup;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
@WebServlet("/editstudentGroup")
public class EditStudentGroupServlet extends HttpServlet {
    private final StudentDao dao = new StudentDao();
    private String required(HttpServletRequest r, String key) {
        String value=r.getParameter(key);
        if(value==null || value.trim().isEmpty()) throw new IllegalArgumentException(key);
        return value.trim();
    }
    private void show(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
        long id=Long.parseLong(required(request,"id"));
        request.setAttribute("groups", dao.groups());
        for (StudentGroup item : dao.groups()) {
            if(item.getId().equals(id)) {
                request.setAttribute("editing", item);
                request.getRequestDispatcher("/views/editstudentGroup.jsp").forward(request,response);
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
            dao.updateStudentGroup(required(request,"groupName"), required(request,"faculty"), Integer.parseInt(required(request,"course")), required(request,"studyForm"), Long.parseLong(required(request,"id")));
            response.sendRedirect(request.getContextPath()+"/studentGroup?updated=1");
        } catch(IllegalArgumentException | SQLException e) {
            log("Update failed",e);
            request.setAttribute("error","Не удалось сохранить изменения. Проверьте данные.");
            doGet(request,response);
        }
    }
}

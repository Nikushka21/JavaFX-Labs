package controller;
import dao.StudentDao;
import domain.StudentGroup;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
@WebServlet("/studentGroup")
public class StudentGroupServlet extends HttpServlet {
    private final StudentDao dao = new StudentDao();
    @Override protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            request.setAttribute("groups", dao.groups());
            String edit = request.getParameter("edit");
            if(edit != null) for(StudentGroup item : dao.groups()) if(item.getId().equals(Long.valueOf(edit))) request.setAttribute("editing", item);
            request.getRequestDispatcher("/views/studentGroup.jsp").forward(request,response);
        } catch(SQLException e) { log("Database read failed", e); response.setStatus(500); response.setContentType("text/plain;charset=UTF-8"); response.getWriter().write("28P01".equals(e.getSQLState()) ? "Ошибка авторизации PostgreSQL. Проверьте пароль в database.properties и заново разверните приложение." : "Ошибка подключения или чтения PostgreSQL. Проверьте настройки базы данных. SQLState: " + e.getSQLState()); }
        catch(IllegalArgumentException e) { response.sendError(400); }
    }
    private String required(HttpServletRequest r,String key) {
        String value=r.getParameter(key); if(value==null || value.trim().isEmpty()) throw new IllegalArgumentException(key); return value.trim();
    }
    @Override protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            String action=request.getParameter("action");
            if("delete".equals(action)) {
                dao.execute("DELETE FROM student_groups WHERE id=?",Long.valueOf(required(request,"id")));
            } else if("update".equals(action)) {
                dao.execute("UPDATE student_groups SET group_name=?,faculty=?,course=?,study_form=? WHERE id=?",required(request,"groupName"), required(request,"faculty"), Integer.valueOf(required(request,"course")), required(request,"studyForm"),Long.valueOf(required(request,"id")));
            } else if("add".equals(action)) {
                dao.addGroup(required(request,"groupName"), required(request,"faculty"), Integer.valueOf(required(request,"course")), required(request,"studyForm"));
            } else { response.sendError(400); return; }
            response.sendRedirect(request.getContextPath()+"/studentGroup" + ("add".equals(action) ? "?added=1" : ""));
        } catch(IllegalArgumentException e) { request.setAttribute("error","Проверьте заполнение полей."); doGet(request,response); }
        catch(SQLException e) { log("Database write failed",e); request.setAttribute("error","Не удалось сохранить изменения. Проверьте данные и связи между таблицами."); doGet(request,response); }
    }
}

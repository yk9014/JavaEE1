package jdbcservlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;

public class InputSqlServlet extends HttpServlet {
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");

		String sql = req.getParameter("name");


		res.setContentType("text/plain");
		res.setCharacterEncoding("UTF-8");
		res.getWriter().println(sql);
		
		List<?> queryResultList = SendQuery.getQueryResultList(sql);
		for(int i = 0; i<queryResultList.size();i++){
			List<?> record = (List<?>)queryResultList.get(i);
			for(int j = 0; j < record.size();j++){
				res.getWriter().print(record.get(j)+"\t");
			}
			res.getWriter().println();
		}
	}
}

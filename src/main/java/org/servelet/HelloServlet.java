package org.servelet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class HelloServlet extends HttpServlet {
    public  void service(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        System.out.println("in service");
        resp.getWriter().println("Hello servlet is working");
    }


}

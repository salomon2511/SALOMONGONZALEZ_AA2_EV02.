package servlet;

import dao.CarroDAO;
import modelo.Carro;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/carro")
public class CarroServlet extends HttpServlet {

    private CarroDAO dao = new CarroDAO();

    // GET → listar
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Carro> lista = dao.listar();
        request.setAttribute("carros", lista);

        request.getRequestDispatcher("listar.jsp").forward(request, response);
    }

    // POST → insertar
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String placa = request.getParameter("placa");
        String marca = request.getParameter("marca");
        String modelo = request.getParameter("modelo");

        Carro c = new Carro();
        c.setPlaca(placa);
        c.setMarca(marca);
        c.setModelo(modelo);

        dao.insertar(c);

        response.sendRedirect("carro");
    }
}
``
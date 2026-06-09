package controllers;
import clases.TrabajadorDescuento;
import clases.TrabajadorPorcentaje;
import clases.TrabajadorDetalle;
import daos.TrabajadorDao;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;

public class TrabajadorController extends HttpServlet {
    private final TrabajadorDao tdao = new TrabajadorDao();
    private final String viewDetalle ="/views/trabajadores/index.jsp";
    private final String viewDetallesSueldo ="/views/trabajadores/DetallesSueldo.jsp";
    
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");
        switch(action){
            case "descuentos":
                descuentos(request,response);
                break;
            case "descuentosGastos":
                descuentosGastos(request,response);
                break;
            case "detalles":
                detalle(request,response);
                break;
            case "DetallesSueldo":
                DetallesSueldo(request,response);
                break;
            default:
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Accion no encontrada");
                break;
        }
    }
    
    protected void descuentos (HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String run1 = "16.532.759-7";
        String run2 = "17.553.697-5";
        String run3 = "12.594.552-5";
        
        ArrayList<TrabajadorDescuento> datos = tdao.descuentosLegales(run1, run2, run3);
        System.out.println(datos.get(0).toString());

}
    
    protected void descuentosGastos (HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
       
        
        ArrayList<TrabajadorPorcentaje> datos = tdao.DescuentosGastos();
        for (int i = 0; i < datos.size(); i++) {
            System.out.println(datos.get(i).toString());
        }

        
}
     protected void detalle (HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        ArrayList<TrabajadorDetalle> datos = tdao.detalles();
         request.setAttribute("trabajadores",datos);
         request.getRequestDispatcher(viewDetalle).forward(request, response);
        
    }
     
     protected void DetallesSueldo (HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String idUrl = request.getParameter("id");
        int id = Integer.parseInt(idUrl);
                
        ArrayList<TrabajadorDescuento> datos = tdao.itemSueldoDao(id);
         request.setAttribute("DetallesSueldo",datos);
         request.getRequestDispatcher(viewDetallesSueldo).forward(request, response);
        
    }
     

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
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
        return "Short description";
    }// </editor-fold>

}

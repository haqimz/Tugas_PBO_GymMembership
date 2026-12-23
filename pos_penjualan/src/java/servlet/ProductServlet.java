
package servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import models.Product;
import models.Supplement;
import models.Merchandise;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private List<Product> products(HttpServletRequest r) {
        return (List<Product>) r.getServletContext()
                .getAttribute("products");
    }

    @Override
    protected void doGet(HttpServletRequest r, HttpServletResponse s)
            throws ServletException, IOException {

        r.setAttribute("products", products(r));

        r.getRequestDispatcher("/WEB-INF/views/product/list.jsp")
                .forward(r, s);
    }

    @Override
    protected void doPost(HttpServletRequest r, HttpServletResponse s)
            throws ServletException, IOException {

        try {
            String action = r.getParameter("action");
            String id = r.getParameter("id");

            Product p = find(products(r), id);

            if ("stock".equals(action)) {

                if (p == null) {
                    throw new Exception("Produk tidak ditemukan");
                }

                p.updateStock(Integer.parseInt(r.getParameter("qty")));

            } else if ("add".equals(action)) {

                String type = r.getParameter("type");
                String name = r.getParameter("name");

                double price = Double.parseDouble(r.getParameter("price"));
                int stock = Integer.parseInt(r.getParameter("stock"));

                if ("Supplement".equals(type)) {

                    products(r).add(new Supplement(
                            "SUP-" + (products(r).size() + 1),
                            name,
                            price,
                            stock,
                            r.getParameter("flavor"),
                            r.getParameter("serving"),
                            r.getParameter("weight")
                    ));

                } else {

                    products(r).add(new Merchandise(
                            "MER-" + (products(r).size() + 1),
                            name,
                            price,
                            stock,
                            r.getParameter("size"),
                            r.getParameter("material"),
                            r.getParameter("color")
                    ));
                }
            }

            r.getSession().setAttribute("notice", "Perubahan berhasil.");

        } catch (Exception e) {

            r.getSession().setAttribute("errorMessage", e.getMessage());
        }

        s.sendRedirect(r.getContextPath() + "/products");
    }

    private Product find(List<Product> list, String id) {

        for (Product p : list) {
            if (p.getProductId().equals(id)) {
                return p;
            }
        }

        return null;
    }
}

package com.wipro.inventory.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import com.wipro.inventory.bean.InventoryBean;
import com.wipro.inventory.service.Administrator;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;
    Administrator admin = new Administrator();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        doPost(req, res);   // forward GET → POST
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String op = req.getParameter("operation");

        if ("newRecord".equals(op)) {
            String result = addRecord(req);
            if ("FAIL".equals(result) || result.contains("INVALID") || result.contains("ALREADY"))
                res.sendRedirect("error.html");
            else
                res.sendRedirect("success.html");
        }

        else if ("viewRecord".equals(op)) {
            InventoryBean b = viewRecord(req);
            if (b == null)
                req.setAttribute("msg", "No matching records exists! Please try again!");
            else
                req.setAttribute("bean", b);

            req.getRequestDispatcher("displayInventory.jsp").forward(req, res);
        }

        else if ("viewAllRecords".equals(op)) {
            List<InventoryBean> list = viewAllRecords();
            req.setAttribute("list", list);
            req.getRequestDispatcher("displayAllInventories.jsp").forward(req, res);
        }
    }

    private String addRecord(HttpServletRequest req) {
        try {
            InventoryBean b = new InventoryBean();
            b.setItemName(req.getParameter("itemName"));
            b.setSupplierName(req.getParameter("supplierName"));

            Date d = new SimpleDateFormat("yyyy-MM-dd")
                    .parse(req.getParameter("purchaseDate"));

            b.setPurchaseDate(d);
            b.setQuantity(Integer.parseInt(req.getParameter("quantity")));
            b.setPrice(Integer.parseInt(req.getParameter("price")));
            b.setRemarks(req.getParameter("remarks"));

            return admin.addRecord(b);
        } catch (Exception e) {
            return "FAIL";
        }
    }

    private InventoryBean viewRecord(HttpServletRequest req) {
        try {
            String item = req.getParameter("itemName");
            Date d = new SimpleDateFormat("yyyy-MM-dd")
                    .parse(req.getParameter("purchaseDate"));
            return admin.viewRecord(item, d);
        } catch (Exception e) {
            return null;
        }
    }

    private List<InventoryBean> viewAllRecords() {
        return admin.viewAllRecords();
    }
}

package com.wipro.inventory.service;

import java.util.Date;
import java.util.List;

import com.wipro.inventory.bean.InventoryBean;
import com.wipro.inventory.dao.InventoryDAO;

public class Administrator {

    public String addRecord(InventoryBean bean) {

        try {
            if (bean == null ||
                bean.getItemName() == null ||
                bean.getItemName().trim().isEmpty() ||
                bean.getPurchaseDate() == null) {

                return "INVALID INPUT";
            }

            if (bean.getItemName().length() < 2)
                return "INVALID ITEM NAME";

            InventoryDAO dao = new InventoryDAO();

            if (dao.recordExists(bean.getItemName(), bean.getPurchaseDate()))
                return "ALREADY EXISTS";

            String id = dao.generateRecordID(bean.getItemName(), bean.getPurchaseDate());

            if (id == null || id.isEmpty())
                return "FAIL";

            bean.setRecordId(id);

            return dao.createRecord(bean);

        } catch (Exception e) {
            e.printStackTrace();
            return "FAIL";
        }
    }

    public InventoryBean viewRecord(String itemName, Date purchaseDate) {
        InventoryDAO dao = new InventoryDAO();
        return dao.fetchRecord(itemName, purchaseDate);
    }

    public List<InventoryBean> viewAllRecords() {
        InventoryDAO dao = new InventoryDAO();
        return dao.fetchAllRecords();
    }
}

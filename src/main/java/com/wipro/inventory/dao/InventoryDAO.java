package com.wipro.inventory.dao;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Date;

import com.wipro.inventory.bean.InventoryBean;
import com.wipro.inventory.util.DBUtil;

public class InventoryDAO {

    public String createRecord(InventoryBean bean) {

        String result = "FAIL";

        String sql = "INSERT INTO INVENTORY_TB " +
                "(RECORDID, ITEMNAME, SUPPLIERNAME, PURCHASE_DATE, QUANTITY, PRICE, REMARKS) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, bean.getRecordId());
            ps.setString(2, bean.getItemName());
            ps.setString(3, bean.getSupplierName());
            ps.setDate(4, new java.sql.Date(bean.getPurchaseDate().getTime()));
            ps.setInt(5, bean.getQuantity());
            ps.setInt(6, bean.getPrice());
            ps.setString(7, bean.getRemarks());

            if (ps.executeUpdate() > 0) result = bean.getRecordId();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    public String generateRecordID(String itemName, Date date) {

        String recordId = "";

        try (Connection con = DBUtil.getDBConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT INVENTORY_SEQ.NEXTVAL FROM DUAL")) {

            if (rs.next()) {
                SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd");
                String datePart = format.format(date);
                String itemPart = itemName.substring(0, 2).toUpperCase();
                int seq = rs.getInt(1);
                recordId = datePart + itemPart + String.format("%02d", seq);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return recordId;
    }

    public boolean recordExists(String itemName, Date purchaseDate) {

        String sql = "SELECT 1 FROM INVENTORY_TB WHERE ITEMNAME=? AND PURCHASE_DATE=?";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, itemName);
            ps.setDate(2, new java.sql.Date(purchaseDate.getTime()));
            return ps.executeQuery().next();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public InventoryBean fetchRecord(String itemName, Date purchaseDate) {

        String sql = "SELECT * FROM INVENTORY_TB WHERE ITEMNAME=? AND PURCHASE_DATE=?";

        try (Connection con = DBUtil.getDBConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, itemName);
            ps.setDate(2, new java.sql.Date(purchaseDate.getTime()));
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                InventoryBean bean = new InventoryBean();
                bean.setRecordId(rs.getString("RECORDID"));
                bean.setItemName(rs.getString("ITEMNAME"));
                bean.setSupplierName(rs.getString("SUPPLIERNAME"));
                bean.setPurchaseDate(rs.getDate("PURCHASE_DATE"));
                bean.setQuantity(rs.getInt("QUANTITY"));
                bean.setPrice(rs.getInt("PRICE"));
                bean.setRemarks(rs.getString("REMARKS"));
                return bean;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<InventoryBean> fetchAllRecords() {

        List<InventoryBean> list = new ArrayList<>();
        String sql = "SELECT * FROM INVENTORY_TB ORDER BY PURCHASE_DATE DESC";

        try (Connection con = DBUtil.getDBConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                InventoryBean bean = new InventoryBean();
                bean.setRecordId(rs.getString("RECORDID"));
                bean.setItemName(rs.getString("ITEMNAME"));
                bean.setSupplierName(rs.getString("SUPPLIERNAME"));
                bean.setPurchaseDate(rs.getDate("PURCHASE_DATE"));
                bean.setQuantity(rs.getInt("QUANTITY"));
                bean.setPrice(rs.getInt("PRICE"));
                bean.setRemarks(rs.getString("REMARKS"));
                list.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}

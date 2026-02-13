package com.wipro.inventory.bean;

import java.util.Date;

public class InventoryBean {

    private String recordId;
    private String itemName;
    private String supplierName;
    private Date purchaseDate;
    private int quantity;
    private int price;
    private String remarks;

    public String getRecordId() { 
    	return recordId; 
    	}
    public void setRecordId(String recordId) { 
    	this.recordId = recordId; 
    	}

    public String getItemName() { 
    	return itemName; 
    	}
    public void setItemName(String itemName) { 
    	this.itemName = itemName; 
    	}

    public String getSupplierName() { 
    	return supplierName; 
    	}
    public void setSupplierName(String supplierName) { 
    	this.supplierName = supplierName; 
    	}

    public Date getPurchaseDate() { 
    	return purchaseDate; 
    	}
    public void setPurchaseDate(Date purchaseDate) { 
    	this.purchaseDate = purchaseDate; 
    	}

    public int getQuantity() { 
    	return quantity; 
    	}
    public void setQuantity(int quantity) { 
    	this.quantity = quantity; 
    	}

    public int getPrice() { 
    	return price; 
    	}
    public void setPrice(int price) { 
    	this.price = price; 
    	}

    public String getRemarks() { 
    	return remarks; 
    	}
    public void setRemarks(String remarks) { 
    	this.remarks = remarks; 
    	}
}

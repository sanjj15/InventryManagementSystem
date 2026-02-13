<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.wipro.inventory.bean.InventoryBean" %>

<!DOCTYPE html>
<html>
<head>
    <title>Display Inventory</title>
</head>
<body>

<h2>Inventory Details</h2>

<%
InventoryBean bean = (InventoryBean) request.getAttribute("bean");

if(bean == null){
%>

<h3>No matching records exists! Please try again!</h3>

<%
} else {
%>

Record ID: <%= bean.getRecordId() %> <br><br>
Item Name: <%= bean.getItemName() %> <br><br>
Supplier Name: <%= bean.getSupplierName() %> <br><br>
Purchase Date: <%= bean.getPurchaseDate() %> <br><br>
Quantity: <%= bean.getQuantity() %> <br><br>
Price: <%= bean.getPrice() %> <br><br>
Remarks: <%= bean.getRemarks() %> <br><br>

<%
}
%>

<br>
<a href="menu.html">Back to Menu</a>

</body>
</html>

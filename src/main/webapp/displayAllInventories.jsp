<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.wipro.inventory.bean.InventoryBean" %>

<!DOCTYPE html>
<html>
<head>
<title>All Inventory Records</title>
</head>
<body>

<h2>All Inventory Records</h2>

<%
List<InventoryBean> list = (List<InventoryBean>) request.getAttribute("list");

if(list == null || list.isEmpty()){
%>

<h3>No records available!</h3>

<%
} else {
    for(InventoryBean bean : list){
%>

Record ID: <%= bean.getRecordId() %> <br>
Item Name: <%= bean.getItemName() %> <br>
Supplier Name: <%= bean.getSupplierName() %> <br>
Purchase Date: <%= bean.getPurchaseDate() %> <br>
Quantity: <%= bean.getQuantity() %> <br>
Price: <%= bean.getPrice() %> <br>
Remarks: <%= bean.getRemarks() %> <br>

<hr>

<%
    }
}
%>

<br>
<a href="menu.html">Back to Menu</a>

</body>
</html>

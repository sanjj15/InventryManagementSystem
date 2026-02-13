<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Add Inventory</title>
</head>
<body>
<h2>Add Inventory Record</h2>
<form action="MainServlet" method="post">
    <input type="hidden" name="operation" value="newRecord">
    Item Name:
    <input type="text" name="itemName" required><br><br>
    Supplier Name:
    <input type="text" name="supplierName" required><br><br>
    Purchase Date:
    <input type="date" name="purchaseDate" required><br><br>
    Quantity:
    <input type="number" name="quantity" required><br><br>
    Price:
    <input type="number" name="price" required><br><br>
    Remarks:
    <input type="text" name="remarks"><br><br>
    <input type="submit" value="Add Record">
</form>
</body>
</html>

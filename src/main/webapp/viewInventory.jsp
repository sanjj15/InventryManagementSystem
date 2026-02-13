<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>View Inventory</title>
</head>
<body>

<h2>View Inventory Record</h2>

<form action="MainServlet" method="post">

    <input type="hidden" name="operation" value="viewRecord">

    Item Name:
    <input type="text" name="itemName" required><br><br>

    Purchase Date:
    <input type="date" name="purchaseDate" required><br><br>

    <input type="submit" value="Search">

</form>

</body>
</html>

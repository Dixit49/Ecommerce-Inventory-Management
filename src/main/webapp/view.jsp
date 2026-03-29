<%@ page import="java.util.*, com.productdata.Product" %>
<html>
<head>
    <title>View Products</title>
    <link rel="stylesheet" href="view.css">
</head>
<body>

<div class="container">
    <h1>Product List</h1>

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Price</th>
            <th>Quantity</th>
        </tr>

        <%
            List<Product> list = (List<Product>) request.getAttribute("plist");
            if (list != null) {
                for (Product p : list) {
        %>
        <tr>
            <td><%= p.getId() %></td>
            <td><%= p.getName() %></td>
            <td><%= p.getPrice() %></td>
            <td><%= p.getQuantity() %></td>
        </tr>
        <%
                }
            }
        %>
    </table>

    <a href="choose.jsp" class="btn">Back</a>
</div>

</body>
</html>
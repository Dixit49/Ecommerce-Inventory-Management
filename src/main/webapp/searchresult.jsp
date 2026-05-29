<!DOCTYPE html>
<html>
<head>
  <title>Search Result</title>

  <link rel="stylesheet" href="searchresult.css">
</head>

<body>

<div class="container">

  <h1>Search Result</h1>

  <%
    com.productdata.Product p =
            (com.productdata.Product)
                    request.getAttribute("product");
  %>

  <%
    if(p != null){
  %>

  <h2>Product Found</h2>

  <p><b>ID :</b> <%= p.getId() %></p>

  <p><b>Name :</b> <%= p.getName() %></p>

  <p><b>Price :</b> <%= p.getPrice() %></p>

  <p><b>Quantity :</b> <%= p.getQuantity() %></p>

  <%
  }
  else{
  %>

  <h2>
    <%= request.getAttribute("msg") %>
  </h2>

  <%
    }
  %>

  <a href="choose.jsp">
    Go Back
  </a>

</div>

</body>
</html>
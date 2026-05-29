<!DOCTYPE html>
<html>
<head>
  <title>Place Order</title>

  <link rel="stylesheet" href="order.css">
</head>

<body>

<div class="container">

  <h2>Order Product</h2>

  <form action="order" method="post">

    <input type="number"
           name="id"
           placeholder="Enter Product ID">

    <input type="text"
           name="name"
           placeholder="Enter Product Name">

    <input type="number"
           name="quantity"
           placeholder="Enter Quantity"
           required>

    <input type="submit"
           value="Place Order">

  </form>

</div>

</body>
</html>
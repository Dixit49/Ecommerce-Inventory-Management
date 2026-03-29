
<html>
<head>
    <title>add</title>
    <link rel="stylesheet" href="add.css">
</head>
<body>
<div id="container">
    <form action="remove" method="post">
        <h1 class="heading">Enter the details of product to be remove</h1>
        <div id="box">
            <label> Product Id</label>
            <input type="number" name="id" placeholder="Enter the ID">
            <label>Product Name</label>
            <input type="text" name="name" placeholder="Enter the product name">

            <label>Product Quantity</label>
            <input type="number" name="quantity" placeholder="Enter the product quantity">
        </div>

        <button type="submit"> Remove </button>
    </form>
</div>
</body>
</html>

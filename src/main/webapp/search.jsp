<!DOCTYPE html>
<html>
<head>
    <title>Search Product</title>

    <link rel="stylesheet" href="add.css">
</head>

<body>

<div id="container">

    <form action="search" method="post">

        <h1 class="heading">
            Enter Product Details
        </h1>

        <div id="box">

            <label>Product ID</label>

            <input type="number"
                   name="id"
                   placeholder="Enter Product ID">

            <br><br>

            <label>Product Name</label>

            <input type="text"
                   name="name"
                   placeholder="Enter Product Name">

            <br><br>

            <button type="submit">
                Search
            </button>

        </div>

    </form>

</div>

</body>
</html>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Thêm món ăn</title>
</head>
<body>

<h2>Thêm món ăn</h2>

<p style="color:red">${error}</p>
<p style="color:green">${message}</p>

<form action="/food/add" method="post" enctype="multipart/form-data">
    Tên món: <input type="text" name="name"/><br><br>

    Danh mục:
    <select name="category">
        <option value="Khai vị">Khai vị</option>
        <option value="Món chính">Món chính</option>
        <option value="Đồ uống">Đồ uống</option>
    </select>
    <br><br>

    Giá: <input type="number" name="price"/><br><br>

    Ảnh: <input type="file" name="image"/><br><br>

    <button type="submit">Thêm</button>
</form>

</body>
</html>
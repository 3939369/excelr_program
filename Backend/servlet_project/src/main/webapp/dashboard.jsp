 <%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<%@ page import="java.util.List" %>
<%@ page import="servlet_project.dao.ToyCrud" %>
<%@ page import="servlet_project.dto.Toy" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Toys Data</title>

    <style>
        body {
            margin: 0;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background: linear-gradient(135deg, #e3f2fd, #fce4ec);
            font-family: "Segoe UI", Arial, sans-serif;
        }

        .container {
            background: white;
            padding: 30px 40px;
            border-radius: 12px;
            box-shadow: 0 10px 25px rgba(0, 0, 0, 0.15);
            text-align: center;
        } 

        h1 {
            margin-bottom: 25px;
            font-size: 32px;
            background: linear-gradient(90deg, #1976d2, #d81b60);
            -webkit-background-clip: text;
            -webkit-text-fill-color: transparent;
        }

        table {
            border-collapse: collapse;
            min-width: 500px;
        }

        th, td {
            border: 1px solid #ddd;
            padding: 12px 18px;
        }

        th {
            background-color: #1976d2;
            color: white;
            font-weight: 600;
        }

        tr:nth-child(even) {
            background-color: #f5f7fa;
        }

        tr:hover {
            background-color: #e3f2fd;
            transition: background-color 0.3s ease;
        }
    </style>
</head>

<body>

<div class="container">

    <h1>Toys Data</h1>

    <%
        ToyCrud crud = new ToyCrud();
        List<Toy> toys = crud.fetchToys();
    %>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>NAME</th>
                <th>PRICE</th>
                <th>QUANTITY</th>
            </tr>
        </thead>

        <tbody>
            <%
                for (Toy toy : toys) {
            %>
            <tr>
                <td><%= toy.getId() %></td>
                <td><%= toy.getName() %></td>
                <td><%= toy.getPrice() %></td>
                <td><%= toy.getQuantity() %></td>
            </tr>
            <%
                }
            %>
        </tbody>
    </table>

</div>

</body>
</html>
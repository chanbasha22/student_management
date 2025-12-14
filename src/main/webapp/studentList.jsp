<%@ page import="java.util.*, model.Student" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student List</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            padding: 30px;
        }

        h2 {
            text-align: center;
            margin-bottom: 20px;
        }

        table {
            margin: auto;
            border-collapse: collapse;
            width: 60%;
            background: white;
            box-shadow: 0 8px 20px rgba(0,0,0,0.15);
        }

        th, td {
            padding: 12px;
            text-align: center;
        }

        th {
            background: #007bff;
            color: white;
        }

        tr:nth-child(even) {
            background: #f2f2f2;
        }
    </style>
</head>

<body>

<h2>Student List</h2>

<table>
    <tr>
        <th>Name</th>
        <th>Age</th>
        <th>Gender</th>
    </tr>

    <%
        List<Student> list =
            (List<Student>) request.getAttribute("studentList");

        if (list != null) {
            for (Student s : list) {
    %>
    <tr>
        <td><%= s.getName() %></td>
        <td><%= s.getAge() %></td>
        <td><%= s.getGender() %></td>
    </tr>
    <%
            }
        }
    %>
</table>

</body>
</html>

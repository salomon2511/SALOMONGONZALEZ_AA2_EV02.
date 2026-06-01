<%@page import="java.util.List"%>
<%@page import="modelo.Carro"%>

<h2>Lista de Carros</h2>

<table border="1">
<tr>
    <th>Placa</th>
    <th>Marca</th>
    <th>Modelo</th>
</tr>

<%
List<Carro> lista = (List<Carro>) request.getAttribute("carros");

for (Carro c : lista) {
%>

<tr>
    <td><%= c.getPlaca() %></td>
    <td><%= c.getMarca() %></td>
    <td><%= c.getModelo() %></td>
</tr>

<%
}
%>

</table>
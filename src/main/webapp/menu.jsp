<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.MenuItem" %>
<%@ page import="model.Food" %>
<%
    List<MenuItem> listMenu = (List<MenuItem>) request.getAttribute("listMenu");
%>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Kasir Mu - Kelola Menu Kuliner</title>
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
    <style>
        body { background-color: #f8f9fa; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        .navbar-brand { font-weight: 700; color: #0d6efd !important; }
        .product-img { width: 50px; height: 50px; object-fit: cover; border-radius: 8px; }
        .card-table { border-radius: 12px; border: none; overflow: hidden; background: white; box-shadow: 0 4px 12px rgba(0,0,0,0.03); }
        .category-badge { font-size: 0.75rem; font-weight: 600; padding: 0.25rem 0.75rem; border-radius: 50px; }
        .badge-food { background-color: #ffe8cc; color: #d9730d; }
        .badge-drink { background-color: #e3fafc; color: #0b7285; }
    </style>
</head>
<body>

    <!-- Header Navbar -->
    <nav class="navbar navbar-expand-lg navbar-white bg-white border-bottom py-3">
        <div class="container">
            <a class="navbar-brand" href="<%= request.getContextPath() %>/dashboard"><i class="bi bi-activity"></i> Kasir Mu</a>
            <div class="navbar-nav ms-auto flex-row gap-3">
                <a class="nav-link fw-medium px-3" href="<%= request.getContextPath() %>/dashboard"><i class="bi bi-house"></i> Dashboard</a>
                <a class="nav-link fw-medium px-3" href="<%= request.getContextPath() %>/order"><i class="bi bi-cart"></i> Order</a>
                <a class="nav-link fw-medium px-3" href="<%= request.getContextPath() %>/report"><i class="bi bi-bar-chart"></i> Laporan</a>
                <a class="nav-link active fw-medium px-3 text-primary bg-light rounded" href="<%= request.getContextPath() %>/menu"><i class="bi bi-grid-3x3-gap"></i> Kelola Menu</a>
            </div>
        </div>
    </nav>

    <!-- Main Container -->
    <div class="container my-5">
        
        <!-- Flash messages -->
        <% if (request.getAttribute("errorMessage") != null) { %>
            <div class="alert alert-danger alert-dismissible fade show rounded-3 mb-4" role="alert">
                <i class="bi bi-x-circle me-2"></i> <%= request.getAttribute("errorMessage") %>
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
        <% } %>

        <div class="d-flex justify-content-between align-items-center mb-4 flex-wrap gap-2">
            <div>
                <h1 class="fw-bold text-dark m-0">Kelola Menu</h1>
                <p class="text-secondary small m-0">Mengurus penambahan, edit, dan penghapusan menu di sistem.</p>
            </div>
            <div>
                <a href="<%= request.getContextPath() %>/menu?action=new" class="btn btn-primary fw-bold px-3"><i class="bi bi-plus-lg"></i> Tambah Menu Baru</a>
            </div>
        </div>

        <div class="card card-table shadow-sm">
            <div class="table-responsive">
                <table class="table table-hover align-middle mb-0">
                    <thead class="table-light">
                        <tr>
                            <th scope="col" class="py-3 ps-4">ID</th>
                            <th scope="col" class="py-3">Gambar</th>
                            <th scope="col" class="py-3">Nama Menu</th>
                            <th scope="col" class="py-3">Kategori</th>
                            <th scope="col" class="py-3 text-end text-nowrap">Harga</th>
                            <th scope="col" class="py-3 text-center">Aksi</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                            if (listMenu != null && !listMenu.isEmpty()) {
                                for (MenuItem item : listMenu) {
                                    String catLabel = item instanceof Food ? "Makanan" : "Minuman";
                                    String catClass = item instanceof Food ? "badge-food" : "badge-drink";
                        %>
                            <tr>
                                <td class="py-3 ps-4 text-secondary small">#<%= item.getId() %></td>
                                <td>
                                    <img src="<%= item.getImage() %>" class="product-img" alt="<%= item.getName() %>">
                                </td>
                                <td><strong class="text-dark"><%= item.getName() %></strong></td>
                                <td><span class="category-badge <%= catClass %>"><%= catLabel %></span></td>
                                <td class="text-end fw-semibold text-dark">Rp <%= String.format("%,.0f", item.getPrice()) %></td>
                                <td class="text-center">
                                    <div class="btn-group gap-1">
                                        <a href="<%= request.getContextPath() %>/menu?action=edit&id=<%= item.getId() %>" class="btn btn-outline-secondary btn-sm"><i class="bi bi-pencil"></i></a>
                                        <a href="<%= request.getContextPath() %>/menu?action=delete&id=<%= item.getId() %>" class="btn btn-outline-danger btn-sm" onclick="return confirm('Apakah Anda yakin ingin menghapus menu ini?')"><i class="bi bi-trash"></i></a>
                                    </div>
                                </td>
                            </tr>
                        <%
                                }
                            } else {
                        %>
                            <tr>
                                <td colspan="6" class="text-center py-5 text-secondary">
                                    <i class="bi bi-egg-fried display-5 text-muted mb-3 d-block"></i>
                                    Format data kosong. Silakan tambahkan menu baru pertama Anda!
                                </td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </div>

    </div>

    <!-- Bootstrap 5 Bundle JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

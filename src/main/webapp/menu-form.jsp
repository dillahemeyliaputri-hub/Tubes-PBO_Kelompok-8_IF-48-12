<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.MenuItem" %>
<%@ page import="model.Food" %>
<%
    MenuItem item = (MenuItem) request.getAttribute("item");
    boolean isEdit = (item != null && item.getId() > 0);
%>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Kasir Mu - <%= isEdit ? "Edit Menu" : "Tambah Menu Baru" %></title>
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
    <style>
        body { background-color: #f8f9fa; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        .navbar-brand { font-weight: 700; color: #0d6efd !important; }
        .form-card { border-radius: 16px; border: none; box-shadow: 0 4px 16px rgba(0,0,0,0.03); background: white; }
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

    <!-- Content Container -->
    <div class="container my-5">
        
        <div class="row">
            <div class="col-lg-6 mx-auto">
                
                <div class="mb-4">
                    <a href="<%= request.getContextPath() %>/menu" class="btn btn-sm btn-link text-decoration-none text-secondary"><i class="bi bi-arrow-left"></i> Kembali ke List Menu</a>
                </div>

                <div class="card form-card p-4 shadow-sm">
                    <h3 class="fw-bold text-dark mb-4"><%= isEdit ? "Form Edit Menu" : "Form Tambah Menu Baru" %></h3>
                    
                    <form action="<%= request.getContextPath() %>/menu" method="post">
                        <!-- Kirim parameter update/insert action -->
                        <input type="hidden" name="action" value="<%= isEdit ? "update" : "insert" %>">
                        <% if (isEdit) { %>
                            <input type="hidden" name="id" value="<%= item.getId() %>">
                        <% } %>

                        <!-- Nama Menu -->
                        <div class="mb-3">
                            <label for="name" class="form-label text-secondary fw-semibold small">Nama Kuliner <span class="text-danger">*</span></label>
                            <input type="text" class="form-control" id="name" name="name" required value="<%= isEdit ? item.getName() : "" %>" placeholder="Contoh: Es Campur Premium">
                        </div>

                        <div class="row">
                            <!-- Kategori -->
                            <div class="col-md-6 mb-3">
                                <label for="category" class="form-label text-secondary fw-semibold small">Kategori <span class="text-danger">*</span></label>
                                <select class="form-select" id="category" name="category" required>
                                    <option value="FOOD" <%= isEdit && (item instanceof Food) ? "selected" : "" %>>Makanan (FOOD)</option>
                                    <option value="DRINK" <%= isEdit && !(item instanceof Food) ? "selected" : "" %>>Minuman (DRINK)</option>
                                </select>
                            </div>

                            <!-- Harga -->
                            <div class="col-md-6 mb-3">
                                <label for="price" class="form-label text-secondary fw-semibold small">Harga (Rupiah) <span class="text-danger">*</span></label>
                                <div class="input-group">
                                    <span class="input-group-text bg-light">Rp</span>
                                    <input type="number" class="form-control" id="price" name="price" required value="<%= isEdit ? String.format("%.0f", item.getPrice()) : "" %>" placeholder="15000">
                                </div>
                            </div>
                        </div>

                        <!-- URL Gambar -->
                        <div class="mb-4">
                            <label for="image" class="form-label text-secondary fw-semibold small">URL Gambar <span class="small text-muted">(Opsional, default ilustrasi)</span></label>
                            <input type="url" class="form-control" id="image" name="image" value="<%= isEdit ? item.getImage() : "" %>" placeholder="https://images.unsplash.com/...">
                        </div>

                        <div class="d-flex gap-2">
                            <button type="submit" class="btn btn-primary fw-bold py-2.5 px-4 flex-grow-1"><i class="bi bi-save"></i> Simpan Data Menu</button>
                            <a href="<%= request.getContextPath() %>/menu" class="btn btn-light border py-2.5 px-4 text-secondary">Batal</a>
                        </div>
                    </form>
                </div>

            </div>
        </div>

    </div>

    <!-- Bootstrap 5 Bundle JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.MenuItem" %>
<%@ page import="model.Order" %>
<%@ page import="model.OrderItem" %>
<%
    List<MenuItem> catalog = (List<MenuItem>) request.getAttribute("catalog");
    Order cart = (Order) session.getAttribute("cart");
    if (cart == null) {
        cart = new Order();
    }
%>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Kasir Mu - Kasir POS Order</title>
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
    <style>
        body { background-color: #f8f9fa; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        .navbar-brand { font-weight: 700; color: #0d6efd !important; }
        .menu-card { border: none; border-radius: 12px; transition: transform 0.2s, box-shadow 0.2s; background: white; }
        .menu-card:hover { transform: translateY(-2px); box-shadow: 0 6px 16px rgba(0,0,0,0.06); }
        .img-container { height: 140px; overflow: hidden; border-top-left-radius: 12px; border-top-right-radius: 12px; }
        .img-container img { object-fit: cover; width: 100%; height: 100%; }
        .cart-sidebar { background: white; border-radius: 16px; box-shadow: 0 4px 16px rgba(0,0,0,0.03); }
        .qty-selector { max-width: 100px; }
        .btn-category { border-radius: 8px; border: none; font-weight: 500; font-size: 0.9rem; transition: background 0.2s; }
    </style>
</head>
<body>

    <!-- Header Navbar -->
    <nav class="navbar navbar-expand-lg navbar-white bg-white border-bottom py-3">
        <div class="container">
            <a class="navbar-brand" href="<%= request.getContextPath() %>/dashboard"><i class="bi bi-activity"></i> Kasir Mu</a>
            <div class="navbar-nav ms-auto flex-row gap-3">
                <a class="nav-link fw-medium px-3" href="<%= request.getContextPath() %>/dashboard"><i class="bi bi-house"></i> Dashboard</a>
                <a class="nav-link active fw-medium px-3 text-primary bg-light rounded" href="<%= request.getContextPath() %>/order"><i class="bi bi-cart"></i> Order</a>
                <a class="nav-link fw-medium px-3" href="<%= request.getContextPath() %>/report"><i class="bi bi-bar-chart"></i> Laporan</a>
                <a class="nav-link fw-medium px-3" href="<%= request.getContextPath() %>/menu"><i class="bi bi-grid-3x3-gap"></i> Kelola Menu</a>
            </div>
        </div>
    </nav>

    <!-- Main Content -->
    <div class="container my-5">
        
        <!-- Error/Success Handling Message banners -->
        <% if (request.getAttribute("errorMessage") != null) { %>
            <div class="alert alert-danger alert-dismissible fade show rounded-3 mb-4" role="alert">
                <i class="bi bi-exclamation-triangle-fill me-2"></i> <%= request.getAttribute("errorMessage") %>
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
        <% } %>

        <div class="row g-4">
            
            <!-- Left Side: Catalog Menu Grid -->
            <div class="col-lg-8">
                <div class="d-flex justify-content-between align-items-center mb-4 flex-wrap gap-2">
                    <div>
                        <h2 class="fw-bold tracking-tight">Katalog Menu</h2>
                        <p class="text-secondary small m-0">Pilih item untuk ditambahkan ke pesanan pelanggan.</p>
                    </div>
                    <!-- Filters Categories -->
                    <div class="d-flex gap-2">
                        <button class="btn btn-primary btn-category" onclick="filterCategory('ALL')">Semua</button>
                        <button class="btn btn-outline-secondary btn-category" onclick="filterCategory('FOOD')">Makanan</button>
                        <button class="btn btn-outline-secondary btn-category" onclick="filterCategory('DRINK')">Minuman</button>
                    </div>
                </div>

                <div class="row row-cols-1 row-cols-md-3 g-3" id="menu-grid">
                    <%
                        if (catalog != null && !catalog.isEmpty()) {
                            for (MenuItem item : catalog) {
                    %>
                        <div class="col menu-item-col" data-category="<%= item instanceof model.Food ? "FOOD" : "DRINK" %>">
                            <div class="card menu-card shadow-sm h-100">
                                <div class="img-container">
                                    <img src="<%= item.getImage() %>" alt="<%= item.getName() %>">
                                </div>
                                <div class="card-body p-3 d-flex flex-column justify-content-between">
                                    <div>
                                        <h5 class="fw-bold text-dark fs-6 m-0"><%= item.getName() %></h5>
                                        <p class="text-primary fw-semibold fs-5 my-2">Rp <%= String.format("%,.0f", item.getPrice()) %></p>
                                    </div>
                                    <form action="<%= request.getContextPath() %>/order" method="get" class="mt-2">
                                        <input type="hidden" name="action" value="add">
                                        <input type="hidden" name="itemId" value="<%= item.getId() %>">
                                        <div class="d-flex gap-2 align-items-center">
                                            <!-- Qty selector simple widget -->
                                            <input type="number" name="quantity" value="1" min="1" class="form-control form-control-sm text-center qty-selector">
                                            <button type="submit" class="btn btn-sm btn-primary flex-grow-1"><i class="bi bi-plus-circle"></i> Tambah</button>
                                        </div>
                                    </form>
                                </div>
                            </div>
                        </div>
                    <%
                            }
                        } else {
                    %>
                        <div class="col-12 py-5 text-center text-secondary">
                            <i class="bi bi-inbox display-4"></i>
                            <p class="mt-2">Menu belum tersedia. Buka menu administrator kelola menu untuk mendaftarkan makanan baru!</p>
                        </div>
                    <% } %>
                </div>
            </div>

            <!-- Right Side: Live Shopping Cart Sidebar -->
            <div class="col-lg-4">
                <div class="cart-sidebar p-4 border border-light">
                    <h4 class="fw-bold d-flex justify-content-between align-items-center mb-4">
                        <span><i class="bi bi-cart3 text-primary"></i> Keranjang</span>
                        <span class="badge bg-primary rounded-pill text-xs px-2 py-1"><%= cart.getItems().size() %> Item</span>
                    </h4>

                    <!-- List items inside cart -->
                    <div class="cart-items-wrapper overflow-y-auto mb-4" style="max-height: 280px;">
                        <% if (!cart.getItems().isEmpty()) { %>
                            <ul class="list-group list-group-flush">
                                <% for (OrderItem oi : cart.getItems()) { %>
                                    <li class="list-group-item d-flex justify-content-between align-items-center px-0 py-2">
                                        <div class="me-2">
                                            <h6 class="m-0 text-dark fw-semibold small"><%= oi.getItem().getName() %></h6>
                                            <span class="text-secondary text-xs"><%= oi.getQuantity() %> x Rp <%= String.format("%,.0f", oi.getItem().getPrice()) %></span>
                                        </div>
                                        <div class="d-flex align-items-center">
                                            <span class="fw-bold text-dark small me-3">Rp <%= String.format("%,.0f", oi.getSubtotal()) %></span>
                                            <a href="<%= request.getContextPath() %>/order?action=remove&itemId=<%= oi.getItem().getId() %>" class="text-danger"><i class="bi bi-trash"></i></a>
                                        </div>
                                    </li>
                                <% } %>
                            </ul>
                        <% } else { %>
                            <div class="text-center py-5 text-secondary">
                                <i class="bi bi-cart shadow-none display-5 text-muted"></i>
                                <p class="mt-2 small">Keranjang Kosong<br>Pilih menu di sebelah kiri untuk memulai pesanan.</p>
                            </div>
                        <% } %>
                    </div>

                    <!-- Money and Checkout form -->
                    <form action="<%= request.getContextPath() %>/payment" method="post" id="checkout-form">
                        <hr class="text-muted">
                        <div class="d-flex justify-content-between my-2">
                            <span class="text-secondary">Subtotal</span>
                            <span class="text-dark fw-semibold" id="cart-subtotal">Rp <%= String.format("%,.0f", cart.getSubtotal()) %></span>
                        </div>
                        <%
                            double subtotal = cart.getSubtotal();
                            double discount = subtotal >= 100000 ? subtotal * 0.1 : 0;
                            double total = subtotal - discount;
                        %>
                        <% if (discount > 0) { %>
                            <div class="d-flex justify-content-between my-2 text-danger">
                                <span>Diskon (10% Belanja > 100rb)</span>
                                <span>- Rp <%= String.format("%,.0f", discount) %></span>
                            </div>
                        <% } %>
                        <div class="d-flex justify-content-between align-items-center my-3">
                            <span class="h5 fw-bold text-dark">TOTAL</span>
                            <span class="h4 fw-bold text-primary" id="cart-total" data-total="<%= total %>">Rp <%= String.format("%,.0f", total) %></span>
                        </div>

                        <!-- Cashier Payment Inputs -->
                        <div class="mb-3 mt-4">
                            <label for="paymentAmount" class="form-label text-uppercase text-secondary fw-semibold small"><i class="bi bi-wallet2"></i> Uang Pembeli (Tunai)</label>
                            <div class="input-group">
                                <span class="input-group-text bg-light text-secondary">Rp</span>
                                <input type="number" class="form-control" name="paymentAmount" id="paymentAmount" value="0" min="0" oninput="calculateChange()">
                            </div>
                        </div>

                        <div class="d-flex justify-content-between align-items-center mb-4">
                            <span class="text-secondary">Kembalian</span>
                            <strong class="text-dark h5 mb-0" id="change-display">Rp 0</strong>
                        </div>

                        <button type="submit" class="btn btn-primary w-full w-100 py-3 fw-bold rounded-3" <%= cart.getItems().isEmpty() ? "disabled" : "" %>>
                            <i class="bi bi-check2-circle"></i> KONFIRMASI ORDER
                        </button>
                    </form>
                </div>
            </div>

        </div>

    </div>

    <!-- Bootstrap 5 Bundle JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        // Filters category client-side
        function filterCategory(cat) {
            const items = document.querySelectorAll('.menu-item-col');
            items.forEach(item => {
                if (cat === 'ALL' || item.getAttribute('data-category') === cat) {
                    item.style.display = 'block';
                } else {
                    item.style.display = 'none';
                }
            });
            
            // Adjust active filter buttons class names
            const btns = document.querySelectorAll('.btn-category');
            btns.forEach(btn => btn.classList.replace('btn-primary', 'btn-outline-secondary'));
            event.target.classList.replace('btn-outline-secondary', 'btn-primary');
        }

        // Live Change Calculator client-side helper
        function calculateChange() {
            const total = parseFloat(document.getElementById('cart-total').getAttribute('data-total')) || 0;
            const buyerCash = parseFloat(document.getElementById('paymentAmount').value) || 0;
            const change = buyerCash - total;
            
            const display = document.getElementById('change-display');
            if (change < 0) {
                display.innerText = 'Uang kurang!';
                display.classList.add('text-danger');
            } else {
                display.innerText = 'Rp ' + change.toLocaleString('id-ID', { minimumFractionDigits: 0 });
                display.classList.remove('text-danger');
            }
        }
    </script>
</body>
</html>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="model.User" %>
<%
    // Simulasi Login Autentikasi Kasir
    User sessionUser = (User) session.getAttribute("loggedKasir");
    if (sessionUser == null) {
        // Demi kemudahan pengujian, kita instansiasi default Kasir jika kosong
        sessionUser = new model.Kasir(1, "Admin Kasir", "kasir1", "12345", "Pagi");
        session.setAttribute("loggedKasir", sessionUser);
    }
%>
<!DOCTYPE html>
<html lang="id">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Kasir Mu - Dashboard Utama</title>
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.5/font/bootstrap-icons.css">
    <style>
        body { background-color: #f8f9fa; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
        .navbar-brand { font-weight: 700; color: #0d6efd !important; }
        .card-perf { border: none; border-radius: 12px; box-shadow: 0 4px 12px rgba(0,0,0,0.03); transition: transform 0.2s; }
        .card-perf:hover { transform: translateY(-3px); }
        .quick-action-btn { border-radius: 12px; border: none; padding: 2.5rem; transition: all 0.3s; }
        .quick-action-btn:hover { filter: brightness(0.95); transform: scale(1.02); }
    </style>
</head>
<body>

    <!-- Header Navbar -->
    <nav class="navbar navbar-expand-lg navbar-white bg-white border-bottom py-3">
        <div class="container">
            <a class="navbar-brand" href="<%= request.getContextPath() %>/dashboard"><i class="bi bi-activity"></i> Kasir Mu</a>
            <div class="navbar-nav ms-auto flex-row gap-3">
                <a class="nav-link active fw-medium px-3 text-primary bg-light rounded" href="<%= request.getContextPath() %>/dashboard"><i class="bi bi-house"></i> Dashboard</a>
                <a class="nav-link fw-medium px-3" href="<%= request.getContextPath() %>/order"><i class="bi bi-cart"></i> Order</a>
                <a class="nav-link fw-medium px-3" href="<%= request.getContextPath() %>/report"><i class="bi bi-bar-chart"></i> Laporan</a>
                <a class="nav-link fw-medium px-3" href="<%= request.getContextPath() %>/menu"><i class="bi bi-grid-3x3-gap"></i> Kelola Menu</a>
            </div>
        </div>
    </nav>

    <!-- Main Container -->
    <div class="container my-5">
        
        <div class="row mb-5">
            <div class="col-12">
                <h1 class="fw-bold text-dark">Halo, <%= sessionUser.getName() %></h1>
                <p class="text-secondary">Siap melayani pelanggan hari ini? Berikut ringkasan performa toko Anda.</p>
            </div>
        </div>

        <!-- Performa Ringkasan Card -->
        <div class="row g-4 mb-5">
            <div class="col-md-6">
                <div class="card card-perf bg-white p-4 h-100">
                    <div class="d-flex justify-content-between align-items-center mb-3">
                        <span class="text-uppercase text-secondary fw-semibold small tracking-wider"><i class="bi bi-journal-text text-danger me-1"></i> Total Transaksi Hari Ini</span>
                        <div class="bg-light p-2 rounded-circle"><i class="bi bi-arrow-up-right text-dark"></i></div>
                    </div>
                    <h2 class="fw-bold text-dark display-5">
                        <%= request.getAttribute("totalTransaksiHariIni") != null ? request.getAttribute("totalTransaksiHariIni") : "42" %> Pesanan
                    </h2>
                </div>
            </div>
            <div class="col-md-6">
                <div class="card card-perf bg-primary text-white p-4 h-100" style="background-color: #e6f0ff !important; border: 1px solid #b3d1ff;">
                    <div class="d-flex justify-content-between align-items-center mb-3">
                        <span class="text-uppercase text-primary fw-semibold small tracking-wider"><i class="bi bi-graph-up-arrow me-1"></i> Total Pendapatan Hari Ini</span>
                        <div class="bg-white p-2 rounded-circle shadow-sm"><i class="bi bi-arrow-up-right text-primary"></i></div>
                    </div>
                    <h2 class="fw-bold text-primary display-5">
                        Rp <%= request.getAttribute("totalPendapatanHariIni") != null ? String.format("%,.0f", (Double)request.getAttribute("totalPendapatanHariIni")) : "2.450.000" %>
                    </h2>
                </div>
            </div>
        </div>

        <div class="text-center my-4 position-relative">
            <hr class="text-muted">
            <span class="bg-light px-3 text-uppercase text-secondary fw-semibold small position-absolute top-50 start-50 translate-middle">Aksi Cepat</span>
        </div>

        <!-- Quick Access Actions -->
        <div class="row g-4 mt-2">
            <div class="col-md-6">
                <a href="<%= request.getContextPath() %>/order" class="text-decoration-none">
                    <div class="quick-action-btn bg-primary text-white text-center h-100 shadow-sm">
                        <div class="display-4 mb-3"><i class="bi bi-cart3"></i></div>
                        <h4 class="fw-bold">Mulai Order</h4>
                        <p class="m-0 text-white-50 small">Proses transaksi pelanggan baru dengan cepat dan mudah.</p>
                    </div>
                </a>
            </div>
            <div class="col-md-6">
                <a href="<%= request.getContextPath() %>/report" class="text-decoration-none">
                    <div class="quick-action-btn bg-white border text-center h-100 shadow-sm text-dark">
                        <div class="display-4 mb-3 text-secondary"><i class="bi bi-bar-chart-line"></i></div>
                        <h4 class="fw-bold text-dark">Lihat Laporan</h4>
                        <p class="m-0 text-secondary small">Pantau detail penjualan harian dan total omzet Anda.</p>
                    </div>
                </a>
            </div>
        </div>

        <!-- Footer Operational Box -->
        <div class="row mt-5 pt-4">
            <div class="col-md-11 mx-auto">
                <div class="card p-3 border border-light-subtle bg-white text-secondary rounded shadow-sm">
                    <div class="d-flex align-items-center justify-content-between flex-wrap gap-2">
                        <div class="small"><i class="bi bi-file-earmark-text text-primary me-2"></i><strong>Update Terakhir</strong>: Baru saja</div>
                        <div class="small italic text-center fs-7">"Kualitas layanan yang baik meningkatkan loyalitas pelanggan."</div>
                    </div>
                </div>
            </div>
        </div>

    </div>

    <!-- Bootstrap 5 Bundle JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    // Redirect direct to Dashboard servlet pattern
    response.sendRedirect(request.getContextPath() + "/dashboard");
%>

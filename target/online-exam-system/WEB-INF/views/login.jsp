<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Login"/>
<%@ include file="header.jspf" %>
<div class="card shadow-sm auth-card">
  <div class="card-body p-4">
    <h4 class="mb-1">Welcome back</h4>
    <p class="text-muted">Log in as a student or administrator.</p>
    <form method="post" action="${ctx}/login">
      <div class="mb-3"><label class="form-label">Email</label>
        <input type="email" name="email" class="form-control" value="<c:out value='${email}'/>" required autofocus></div>
      <div class="mb-3"><label class="form-label">Password</label>
        <input type="password" name="password" class="form-control" required></div>
      <button class="btn btn-primary w-100">Login</button>
    </form>
    <p class="text-center mt-3 mb-0">New student? <a href="${ctx}/register">Create an account</a></p>
  </div>
</div>
<%@ include file="footer.jspf" %>

<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Student Registration"/>
<%@ include file="header.jspf" %>
<div class="card shadow-sm auth-card">
  <div class="card-body p-4">
    <h4 class="mb-3">Student registration</h4>
    <form method="post" action="${ctx}/register">
      <div class="mb-3"><label class="form-label">Full name</label>
        <input name="name" class="form-control" value="<c:out value='${name}'/>" required></div>
      <div class="mb-3"><label class="form-label">Email</label>
        <input type="email" name="email" class="form-control" value="<c:out value='${email}'/>" required></div>
      <div class="mb-3"><label class="form-label">Password</label>
        <input type="password" name="password" class="form-control" minlength="6" required></div>
      <div class="mb-3"><label class="form-label">Confirm password</label>
        <input type="password" name="confirm" class="form-control" minlength="6" required></div>
      <button class="btn btn-primary w-100">Register</button>
    </form>
    <p class="text-center mt-3 mb-0">Already registered? <a href="${ctx}/login">Login</a></p>
  </div>
</div>
<%@ include file="footer.jspf" %>

<%@ page contentType="text/html;charset=UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Error"/>
<%@ include file="header.jspf" %>
<div class="text-center py-5">
  <h2>Something went wrong</h2>
  <p class="text-muted">Please check that MySQL is running and the database is set up, then try again.</p>
  <a href="${ctx}/" class="btn btn-primary">Back to home</a>
</div>
<%@ include file="footer.jspf" %>

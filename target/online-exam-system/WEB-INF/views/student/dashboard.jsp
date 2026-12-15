<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<c:set var="pageTitle" value="Dashboard"/>
<%@ include file="../header.jspf" %>
<div class="card shadow-sm mb-4"><div class="card-body d-flex justify-content-between align-items-center flex-wrap gap-3">
  <div>
    <h4 class="mb-1">Hello, <c:out value="${sessionScope.user.name}"/></h4>
    <div class="text-muted">${questionCount} multiple-choice questions &middot; ${questionCount} minute(s) allowed</div>
  </div>
  <a href="${ctx}/student/exam" class="btn btn-primary btn-lg ${questionCount == 0 ? 'disabled' : ''}">Start exam</a>
</div></div>
<h5>Your previous attempts</h5>
<div class="card shadow-sm"><div class="table-responsive">
<table class="table align-middle mb-0">
  <thead class="table-light"><tr><th>Date</th><th>Score</th><th>Percent</th><th>Status</th><th></th></tr></thead>
  <tbody>
  <c:forEach var="r" items="${history}">
    <tr>
      <td><fmt:formatDate value="${r.takenAt}" pattern="dd MMM yyyy, hh:mm a"/></td>
      <td>${r.score} / ${r.total}</td>
      <td>${r.percent}%</td>
      <td><span class="badge ${r.passed ? 'bg-success' : 'bg-danger'}">${r.passed ? 'Passed' : 'Failed'}</span></td>
      <td class="text-end"><a class="btn btn-sm btn-outline-primary" href="${ctx}/student/result?id=${r.id}">View</a></td>
    </tr>
  </c:forEach>
  <c:if test="${empty history}"><tr><td colspan="5" class="text-center text-muted py-4">You haven't taken the exam yet.</td></tr></c:if>
  </tbody>
</table></div></div>
<%@ include file="../footer.jspf" %>

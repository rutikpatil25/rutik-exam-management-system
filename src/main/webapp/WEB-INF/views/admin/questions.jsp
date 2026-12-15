<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Manage Questions"/>
<%@ include file="../header.jspf" %>
<div class="d-flex justify-content-between align-items-center mb-3">
  <h3 class="mb-0">Manage questions <span class="badge bg-secondary">${questions.size()}</span></h3>
  <a href="${ctx}/admin/questions?action=new" class="btn btn-primary">+ Add question</a>
</div>
<div class="card shadow-sm"><div class="table-responsive">
<table class="table table-hover align-middle mb-0">
  <thead class="table-light"><tr><th>#</th><th>Question</th><th>Correct</th><th class="text-end">Actions</th></tr></thead>
  <tbody>
  <c:forEach var="q" items="${questions}" varStatus="s">
    <tr>
      <td>${s.count}</td>
      <td><c:out value="${q.questionText}"/></td>
      <td><span class="badge bg-success">${q.correctOption}</span></td>
      <td class="text-end">
        <a class="btn btn-sm btn-outline-primary" href="${ctx}/admin/questions?action=edit&id=${q.id}">Edit</a>
        <form method="post" action="${ctx}/admin/questions" class="d-inline" onsubmit="return confirm('Delete this question?');">
          <input type="hidden" name="action" value="delete"><input type="hidden" name="id" value="${q.id}">
          <button class="btn btn-sm btn-outline-danger">Delete</button>
        </form>
      </td>
    </tr>
  </c:forEach>
  <c:if test="${empty questions}"><tr><td colspan="4" class="text-center text-muted py-4">No questions yet.</td></tr></c:if>
  </tbody>
</table></div></div>
<%@ include file="../footer.jspf" %>

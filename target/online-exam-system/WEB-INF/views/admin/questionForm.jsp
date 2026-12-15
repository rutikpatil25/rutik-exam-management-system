<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="${empty question or question.id == 0 ? 'Add Question' : 'Edit Question'}"/>
<%@ include file="../header.jspf" %>
<div class="card shadow-sm mx-auto" style="max-width:720px"><div class="card-body p-4">
  <h4 class="mb-3"><c:out value="${pageTitle}"/></h4>
  <form method="post" action="${ctx}/admin/questions">
    <input type="hidden" name="action" value="save">
    <input type="hidden" name="id" value="${empty question ? 0 : question.id}">
    <div class="mb-3"><label class="form-label">Question</label>
      <textarea name="questionText" rows="3" class="form-control" required><c:out value="${question.questionText}"/></textarea></div>
    <div class="row g-3 mb-3">
      <div class="col-md-6"><label class="form-label">Option A</label><input name="optionA" class="form-control" value="<c:out value='${question.optionA}'/>" required></div>
      <div class="col-md-6"><label class="form-label">Option B</label><input name="optionB" class="form-control" value="<c:out value='${question.optionB}'/>" required></div>
      <div class="col-md-6"><label class="form-label">Option C</label><input name="optionC" class="form-control" value="<c:out value='${question.optionC}'/>" required></div>
      <div class="col-md-6"><label class="form-label">Option D</label><input name="optionD" class="form-control" value="<c:out value='${question.optionD}'/>" required></div>
    </div>
    <div class="mb-4"><label class="form-label">Correct option</label>
      <select name="correctOption" class="form-select" required>
        <option value="">Select...</option>
        <c:forEach var="o" items="A,B,C,D"><option value="${o}" ${question.correctOption == o ? 'selected' : ''}>${o}</option></c:forEach>
      </select></div>
    <button class="btn btn-primary">Save</button>
    <a href="${ctx}/admin/questions" class="btn btn-outline-secondary">Cancel</a>
  </form>
</div></div>
<%@ include file="../footer.jspf" %>

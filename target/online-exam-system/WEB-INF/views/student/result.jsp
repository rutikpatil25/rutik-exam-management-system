<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Result"/>
<%@ include file="../header.jspf" %>
<div class="card shadow-sm mb-4 text-center"><div class="card-body p-4">
  <h5 class="text-muted">Your score</h5>
  <div class="display-4 fw-bold">${result.score} / ${result.total}</div>
  <div class="progress my-3" style="height:18px">
    <div class="progress-bar ${result.passed ? 'bg-success' : 'bg-danger'}" style="width:${result.percent}%">${result.percent}%</div>
  </div>
  <span class="badge fs-6 ${result.passed ? 'bg-success' : 'bg-danger'}">${result.passed ? 'Passed' : 'Failed'}</span>
</div></div>
<h5 class="mb-3">Answer review</h5>
<c:forEach var="a" items="${review}" varStatus="s">
  <div class="card shadow-sm mb-3"><div class="card-body">
    <div class="d-flex justify-content-between">
      <h6>Q${s.count}. <c:out value="${a.question.questionText}"/></h6>
      <span class="badge ${a.correct ? 'bg-success' : 'bg-danger'}">${a.correct ? 'Correct' : (empty a.selected ? 'Unanswered' : 'Wrong')}</span>
    </div>
    <c:forEach var="o" items="A,B,C,D">
      <c:set var="cls" value=""/>
      <c:if test="${o == a.question.correctOption}"><c:set var="cls" value="opt-correct"/></c:if>
      <c:if test="${o == a.selected and not a.correct}"><c:set var="cls" value="opt-wrong"/></c:if>
      <div class="px-2 py-1 ${cls}">${o}. <c:out value="${a.question.optionText(o)}"/>
        <c:if test="${o == a.selected}"><small class="text-muted"> (your answer)</small></c:if>
        <c:if test="${o == a.question.correctOption}"><small class="text-success"> (correct answer)</small></c:if>
      </div>
    </c:forEach>
  </div></div>
</c:forEach>
<a href="${ctx}/student/dashboard" class="btn btn-primary">Back to dashboard</a>
<%@ include file="../footer.jspf" %>

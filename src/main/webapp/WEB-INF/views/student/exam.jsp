<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Exam"/>
<%@ include file="../header.jspf" %>
<div class="timer alert alert-warning d-flex justify-content-between align-items-center shadow-sm">
  <span>Answer all questions, then submit. The exam auto-submits when time runs out.</span>
  <strong>Time left: <span id="clock">--:--</span></strong>
</div>
<form id="examForm" method="post" action="${ctx}/student/submit">
  <c:forEach var="q" items="${questions}" varStatus="s">
    <div class="card question-card shadow-sm mb-3"><div class="card-body">
      <h6 class="mb-3">Q${s.count}. <c:out value="${q.questionText}"/></h6>
      <div class="form-check py-1"><input class="form-check-input" type="radio" name="q_${q.id}" id="q${q.id}a" value="A"><label class="form-check-label option-label" for="q${q.id}a">A. <c:out value="${q.optionA}"/></label></div>
      <div class="form-check py-1"><input class="form-check-input" type="radio" name="q_${q.id}" id="q${q.id}b" value="B"><label class="form-check-label option-label" for="q${q.id}b">B. <c:out value="${q.optionB}"/></label></div>
      <div class="form-check py-1"><input class="form-check-input" type="radio" name="q_${q.id}" id="q${q.id}c" value="C"><label class="form-check-label option-label" for="q${q.id}c">C. <c:out value="${q.optionC}"/></label></div>
      <div class="form-check py-1"><input class="form-check-input" type="radio" name="q_${q.id}" id="q${q.id}d" value="D"><label class="form-check-label option-label" for="q${q.id}d">D. <c:out value="${q.optionD}"/></label></div>
    </div></div>
  </c:forEach>
  <button type="submit" class="btn btn-success btn-lg" onclick="if (confirm('Submit your answers?')) { submitting = true; return true; } return false;">Submit exam</button>
</form>
<script>
  var remaining = ${seconds}, submitting = false;
  var clock = document.getElementById('clock'), form = document.getElementById('examForm');
  function render() {
    var m = Math.floor(remaining / 60), s = remaining % 60;
    clock.textContent = (m < 10 ? '0' : '') + m + ':' + (s < 10 ? '0' : '') + s;
  }
  render();
  var timer = setInterval(function () {
    remaining--; render();
    if (remaining <= 0) { clearInterval(timer); submitting = true; form.submit(); }
  }, 1000);
  window.addEventListener('beforeunload', function (e) { if (!submitting) { e.preventDefault(); e.returnValue = ''; } });
</script>
<%@ include file="../footer.jspf" %>

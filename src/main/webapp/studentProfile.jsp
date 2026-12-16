<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="My Profile" />

<%@ include file="header.jsp" %>
<%@ include file="nav.jsp" %>

<div class="container">

    <h1>Welcome, <c:out value="${student.displayName}" />!</h1>

    <!-- Student Info -->
    <div class="profile-info">
        <h2>My Info</h2>
        <p>Display Name: <c:out value="${student.displayName}" /></p>
        <p>Contact Email: <c:out value="${empty student.contactEmail ? 'Not provided' : student.contactEmail}" /></p>
        <p>Phone Number: <c:out value="${empty student.phoneNumber ? 'Not provided' : student.phoneNumber}" /></p>

        <form action="<c:url value='/registerStudent' />" method="get">
            <button type="submit">Update My Info</button>
        </form>
    </div>

    <!-- Enrolled Lessons -->
    <div class="enrolled-lessons">
        <h2>Enrolled Lessons</h2>

        <c:choose>
            <c:when test="${empty enrollments}">
                <p>You are not enrolled in any lessons yet.</p>
            </c:when>
            <c:otherwise>
                <c:forEach var="enrollment" items="${enrollments}">
                    <div class="lesson-card">
                        <h3><c:out value="${enrollment.lesson.title}" /></h3>
                        <p>Teacher: <c:out value="${enrollment.lesson.teacher.displayName}" /></p>
                        <p>Instrument: <c:out value="${enrollment.lesson.instrument.name}" /></p>
                        <p>Date and Time: <c:out value="${enrollment.lesson.startDatetime}" /></p>
                        <p>Duration: <c:out value="${enrollment.lesson.durationMinutes}" /> minutes</p>
                        <p>Price: $<c:out value="${enrollment.lesson.price}" /></p>
                        <p><c:out value="${enrollment.lesson.description}" /></p>

                        <form action="<c:url value='/withdraw' />" method="post">
                            <input type="hidden" name="enrollmentId" value="${enrollment.id}">
                            <button type="submit">Withdraw</button>
                        </form>
                    </div>
                </c:forEach>
            </c:otherwise>
        </c:choose>
    </div>

</div>

<%@ include file="footer.jsp" %>
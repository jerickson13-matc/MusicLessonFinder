<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="${teacher.displayName}" />

<%@ include file="header.jsp" %>
<%@ include file="nav.jsp" %>

<div class="container">

    <h1><c:out value="${teacher.displayName}" /></h1>

    <!-- Teacher Info -->
    <div class="profile-info">
        <c:if test="${not empty teacher.profilePictureUrl}">
            <img src="<c:out value='${teacher.profilePictureUrl}' />"
                 alt="Profile picture"
                 width="150">
        </c:if>

        <p>About: <c:out value="${empty teacher.aboutMe ? 'Not provided' : teacher.aboutMe}" /></p>
        <p>Years of Experience: <c:out value="${empty teacher.yearsExperience ? 'Not provided' : teacher.yearsExperience}" /></p>
        <p>Location: <c:out value="${teacher.city}" />, <c:out value="${teacher.state}" /></p>
    </div>

    <!-- Lessons -->
    <div class="teacher-lessons">
        <h2>Lessons</h2>

        <c:choose>
            <c:when test="${empty lessons}">
                <p>This teacher doesn't have any lessons available right now.</p>
            </c:when>
            <c:otherwise>
                <c:forEach var="lesson" items="${lessons}">
                    <div class="lesson-card">
                        <h3><c:out value="${lesson.title}" /></h3>
                        <p>Instrument: <c:out value="${lesson.instrument.name}" /></p>
                        <p>Date and Time: <c:out value="${lesson.startDatetime}" /></p>
                        <p>Duration: <c:out value="${lesson.durationMinutes}" /> minutes</p>
                        <p>Price: $<c:out value="${lesson.price}" /></p>
                        <p><c:out value="${lesson.description}" /></p>
                        <form action="<c:url value='/enroll' />" method="post">
                            <input type="hidden" name="lessonId" value="${lesson.id}">
                            <button type="submit">Sign Up</button>
                        </form>
                    </div>
                </c:forEach>
            </c:otherwise>
        </c:choose>
    </div>

</div>

<%@ include file="footer.jsp" %>
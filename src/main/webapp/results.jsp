<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Search Results" />

<%@ include file="header.jsp" %>
<%@ include file="nav.jsp" %>

<div class="container">

    <div class="page-heading">
        <h1>Search Results</h1>
        <p>Find music lessons near you.</p>
    </div>

    <%@ include file="search.jsp" %>

    <!-- Results Section -->
    <div class="results-section">

        <h2>Available Lessons</h2>

        <c:choose>
            <c:when test="${empty lessons}">
                <div class="no-results">
                    <p>No lessons found matching your search.</p>
                </div>
            </c:when>
            <c:otherwise>
                <p>
                    <c:out value="${lessons.size()}" />
                    lesson(s) found.
                </p>

                <div class="results-list">
                    <c:forEach var="lesson" items="${lessons}">
                        <div class="lesson-card">
                            <h3><c:out value="${lesson.title}" /></h3>
                            <p>Teacher: <c:out value="${lesson.teacher.displayName}" /></p>
                            <form action="<c:url value='/teacher' />" method="get">
                                <input type="hidden" name="id" value="${lesson.teacher.id}">
                                <button type="submit">View Teacher Profile</button>
                            </form>
                            <p>Instrument: <c:out value="${lesson.instrument.name}" /></p>
                            <p>Price: $<c:out value="${lesson.price}" /></p>
                            <p>Date and Time: <c:out value="${lesson.startDatetime}" /></p>
                            <p>Duration: <c:out value="${lesson.durationMinutes}" /> minutes</p>
                            <p><c:out value="${lesson.description}" /></p>
                            <form action="<c:url value='/enroll' />" method="post">
                                <input type="hidden" name="lessonId" value="${lesson.id}">
                                <button type="submit">Sign Up</button>
                            </form>
                        </div>
                    </c:forEach>
                </div>
            </c:otherwise>
        </c:choose>

    </div>

</div>

<%@ include file="footer.jsp" %>
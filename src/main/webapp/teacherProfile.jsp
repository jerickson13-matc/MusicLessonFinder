<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="My Profile" />

<%@ include file="header.jsp" %>
<%@ include file="nav.jsp" %>

<div class="container">

    <h1>Welcome, <c:out value="${teacher.displayName}" />!</h1>

    <!-- Teacher Info -->
    <div class="profile-info">
        <h2>My Info</h2>
        <p>Display Name: <c:out value="${teacher.displayName}" /></p>
        <p>About Me: <c:out value="${empty teacher.aboutMe ? 'Not provided' : teacher.aboutMe}" /></p>
        <p>Years of Experience: <c:out value="${empty teacher.yearsExperience ? 'Not provided' : teacher.yearsExperience}" /></p>
        <p>Location: <c:out value="${teacher.city}" />, <c:out value="${teacher.state}" /> <c:out value="${teacher.zipCode}" /></p>

        <form action="<c:url value='/registerTeacher' />" method="get">
            <button type="submit">Update My Info</button>
        </form>
    </div>

    <!-- Teacher's Lessons -->
    <div class="my-lessons">
        <h2>My Lessons</h2>

        <form action="<c:url value='/lessonForm' />" method="get">
            <button type="submit">Create Lesson</button>
        </form>

        <c:choose>
            <c:when test="${empty lessons}">
                <p>You haven't created any lessons yet.</p>
            </c:when>
            <c:otherwise>
                <c:forEach var="lesson" items="${lessons}">
                    <div class="lesson-card">
                        <h3><c:out value="${lesson.title}" /></h3>
                        <p>Instrument: <c:out value="${lesson.instrument.name}" /></p>
                        <p>Date and Time: <c:out value="${lesson.startDatetime}" /></p>
                        <p>Duration: <c:out value="${lesson.durationMinutes}" /> minutes</p>
                        <p>Price: $<c:out value="${lesson.price}" /></p>
                        <p>Max Students: <c:out value="${lesson.maxStudents}" /></p>
                        <p>Active: ${lesson.active ? 'Yes' : 'No'}</p>
                        <p><c:out value="${lesson.description}" /></p>
                        <form action="<c:url value='/lessonForm' />" method="get">
                            <input type="hidden" name="lessonId" value="${lesson.id}">
                            <button type="submit">Edit</button>
                        </form>

                        <form action="<c:url value='/lessonForm' />" method="post">
                            <input type="hidden" name="lessonId" value="${lesson.id}">
                            <input type="hidden" name="delete" value="true">
                            <button type="submit">Delete</button>
                        </form>
                    </div>
                </c:forEach>
            </c:otherwise>
        </c:choose>
    </div>

</div>

<%@ include file="footer.jsp" %>
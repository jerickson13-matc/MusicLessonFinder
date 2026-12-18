<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="${teacher.displayName}" scope="request" />

<c:import url="/header.jsp" />
<c:import url="/nav.jsp" />

<div class="container">

    <h1 class="text-center my-4"><c:out value="${teacher.displayName}" /></h1>

    <!-- Teacher Info -->
    <div class="card shadow-sm mx-auto mb-5" style="max-width: 600px;">
        <div class="card-body">
            <c:if test="${not empty teacher.profilePictureUrl}">
                <img src="<c:out value='${teacher.profilePictureUrl}' />"
                     alt="Profile picture"
                     class="rounded-circle mb-3"
                     width="120"
                     height="120"
                     style="object-fit: cover;">
            </c:if>

            <p class="mb-1">About: <c:out value="${empty teacher.aboutMe ? 'Not provided' : teacher.aboutMe}" /></p>
            <p class="mb-1">Years of Experience: <c:out value="${empty teacher.yearsExperience ? 'Not provided' : teacher.yearsExperience}" /></p>
            <p class="mb-0">Location: <c:out value="${teacher.city}" />, <c:out value="${teacher.state}" /></p>
        </div>
    </div>

    <!-- Lessons -->
    <div class="teacher-lessons">
        <h2 class="text-center mb-4">Lessons</h2>

        <c:choose>
            <c:when test="${empty lessons}">
                <p class="text-center text-muted">This teacher doesn't have any lessons available right now.</p>
            </c:when>
            <c:otherwise>
                <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4">
                    <c:forEach var="lesson" items="${lessons}">
                        <div class="col">
                            <div class="card h-100 shadow-sm">
                                <div class="card-body d-flex flex-column">
                                    <h3 class="card-title h5"><c:out value="${lesson.title}" /></h3>

                                    <p class="mb-1">Instrument: <c:out value="${lesson.instrument.name}" /></p>
                                    <p class="mb-1">Date and Time: <c:out value="${lesson.startDatetime}" /></p>
                                    <p class="mb-1">Duration: <c:out value="${lesson.durationMinutes}" /> minutes</p>
                                    <p class="mb-3">Price: $<c:out value="${lesson.price}" /></p>
                                    <p class="text-muted"><c:out value="${lesson.description}" /></p>

                                    <!-- Button stays at the bottom of the card -->
                                    <form action="<c:url value='/enroll' />" method="post" class="mt-auto">
                                        <input type="hidden" name="lessonId" value="${lesson.id}">
                                        <button type="submit" class="btn btn-dark btn-sm">Sign Up</button>
                                    </form>
                                </div>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </c:otherwise>
        </c:choose>
    </div>

</div>

<c:import url="/footer.jsp" />
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="My Profile" scope="request" />

<c:import url="/header.jsp" />
<c:import url="/nav.jsp" />

<div class="container">

    <h1 class="text-center my-4">Welcome, <c:out value="${student.displayName}" />!</h1>

    <!-- Student Info -->
    <div class="card shadow-sm mx-auto mb-5" style="max-width: 600px;">
        <div class="card-body">
            <h2 class="card-title h5 mb-3">My Info</h2>

            <c:if test="${not empty student.profilePictureUrl}">
                <img src="<c:out value='${student.profilePictureUrl}' />"
                     alt="Profile picture"
                     class="rounded-circle mb-3"
                     width="120"
                     height="120"
                     style="object-fit: cover;">
            </c:if>

            <p class="mb-1">Display Name: <c:out value="${student.displayName}" /></p>
            <p class="mb-1">Contact Email: <c:out value="${empty student.contactEmail ? 'Not provided' : student.contactEmail}" /></p>
            <p class="mb-3">Phone Number: <c:out value="${empty student.phoneNumber ? 'Not provided' : student.phoneNumber}" /></p>

            <form action="<c:url value='/registerStudent' />" method="get">
                <button type="submit" class="btn btn-outline-dark btn-sm">Update My Info</button>
            </form>
        </div>
    </div>

    <!-- Enrolled Lessons -->
    <div class="enrolled-lessons">
        <h2 class="text-center mb-4">Enrolled Lessons</h2>

        <c:choose>
            <c:when test="${empty enrollments}">
                <p class="text-center text-muted">You are not enrolled in any lessons yet.</p>
            </c:when>
            <c:otherwise>
                <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4">
                    <c:forEach var="enrollment" items="${enrollments}">
                        <div class="col">
                            <div class="card h-100 shadow-sm">
                                <div class="card-body d-flex flex-column">
                                    <h3 class="card-title h5"><c:out value="${enrollment.lesson.title}" /></h3>
                                    <p class="text-muted mb-3">
                                        with <c:out value="${enrollment.lesson.teacher.displayName}" />
                                    </p>

                                    <p class="mb-1">Instrument: <c:out value="${enrollment.lesson.instrument.name}" /></p>
                                    <p class="mb-1">Date and Time: <c:out value="${enrollment.lesson.startDatetime}" /></p>
                                    <p class="mb-1">Duration: <c:out value="${enrollment.lesson.durationMinutes}" /> minutes</p>
                                    <p class="mb-3">Price: $<c:out value="${enrollment.lesson.price}" /></p>
                                    <p class="text-muted"><c:out value="${enrollment.lesson.description}" /></p>

                                    <!-- Button stays at the bottom of the card -->
                                    <form action="<c:url value='/withdraw' />" method="post" class="mt-auto">
                                        <input type="hidden" name="enrollmentId" value="${enrollment.id}">
                                        <button type="submit" class="btn btn-outline-danger btn-sm">Withdraw</button>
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
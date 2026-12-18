<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="My Profile" scope="request" />

<c:import url="/header.jsp" />
<c:import url="/nav.jsp" />

<div class="container">

    <h1 class="text-center my-4">Welcome, <c:out value="${teacher.displayName}" />!</h1>

    <!-- Teacher Info -->
    <div class="card shadow-sm mx-auto mb-5" style="max-width: 600px;">
        <div class="card-body">
            <h2 class="card-title h5 mb-3">My Info</h2>

            <c:if test="${not empty teacher.profilePictureUrl}">
                <img src="<c:out value='${teacher.profilePictureUrl}' />"
                     alt="Profile picture"
                     class="rounded-circle mb-3"
                     width="120"
                     height="120"
                     style="object-fit: cover;">
            </c:if>

            <p class="mb-1">Display Name: <c:out value="${teacher.displayName}" /></p>
            <p class="mb-1">About Me: <c:out value="${empty teacher.aboutMe ? 'Not provided' : teacher.aboutMe}" /></p>
            <p class="mb-1">Years of Experience: <c:out value="${empty teacher.yearsExperience ? 'Not provided' : teacher.yearsExperience}" /></p>
            <p class="mb-3">Location: <c:out value="${teacher.city}" />, <c:out value="${teacher.state}" /> <c:out value="${teacher.zipCode}" /></p>

            <form action="<c:url value='/registerTeacher' />" method="get">
                <button type="submit" class="btn btn-outline-dark btn-sm">Update My Info</button>
            </form>
        </div>
    </div>

    <!-- Teacher's Lessons -->
    <div class="my-lessons">
        <h2 class="text-center mb-3">My Lessons</h2>

        <form action="<c:url value='/lessonForm' />" method="get" class="text-center mb-4">
            <button type="submit" class="btn btn-dark">Create Lesson</button>
        </form>

        <c:choose>
            <c:when test="${empty lessons}">
                <p class="text-center text-muted">You haven't created any lessons yet.</p>
            </c:when>
            <c:otherwise>
                <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4">
                    <c:forEach var="lesson" items="${lessons}">
                        <div class="col">
                            <div class="card h-100 shadow-sm">
                                <div class="card-body d-flex flex-column">
                                    <h3 class="card-title h5">
                                        <c:out value="${lesson.title}" />
                                        <span class="badge ${lesson.active ? 'bg-dark' : 'bg-secondary'} ms-1">
                                            ${lesson.active ? 'Active' : 'Inactive'}
                                        </span>
                                    </h3>

                                    <p class="mb-1">Instrument: <c:out value="${lesson.instrument.name}" /></p>
                                    <p class="mb-1">Date and Time: <c:out value="${lesson.startDatetime}" /></p>
                                    <p class="mb-1">Duration: <c:out value="${lesson.durationMinutes}" /> minutes</p>
                                    <p class="mb-1">Price: $<c:out value="${lesson.price}" /></p>
                                    <p class="mb-3">Max Students: <c:out value="${lesson.maxStudents}" /></p>
                                    <p class="text-muted"><c:out value="${lesson.description}" /></p>

                                    <!-- Buttons stay at the bottom of the card -->
                                    <div class="mt-auto d-flex gap-2">
                                        <form action="<c:url value='/lessonForm' />" method="get">
                                            <input type="hidden" name="lessonId" value="${lesson.id}">
                                            <button type="submit" class="btn btn-outline-dark btn-sm">Edit</button>
                                        </form>

                                        <form action="<c:url value='/lessonForm' />" method="post">
                                            <input type="hidden" name="lessonId" value="${lesson.id}">
                                            <input type="hidden" name="delete" value="true">
                                            <button type="submit" class="btn btn-outline-danger btn-sm">Delete</button>
                                        </form>
                                    </div>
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
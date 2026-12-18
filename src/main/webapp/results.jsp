<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Search Results" scope="request" />

<c:import url="/header.jsp" />
<c:import url="/nav.jsp" />

<div class="container">

    <div class="page-heading text-center mt-4">
        <h2>Search Results</h2>
        <p>Find music lessons near you.</p>
    </div>

    <c:import url="/search.jsp" />

    <!-- Results Section -->
    <div class="results-section">

        <h1>Available Lessons</h1>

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

                <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4">
                    <c:forEach var="lesson" items="${lessons}">
                        <div class="col">
                            <div class="card h-100 shadow-sm">
                                <div class="card-body d-flex flex-column">
                                    <h3 class="card-title h5"><c:out value="${lesson.title}" /></h3>
                                    <p class="text-muted mb-3">
                                        with <c:out value="${lesson.teacher.displayName}" />
                                    </p>

                                    <p class="mb-1">Instrument: <c:out value="${lesson.instrument.name}" /></p>
                                    <p class="mb-1">Price: $<c:out value="${lesson.price}" /></p>
                                    <p class="mb-1">Date and Time: <c:out value="${lesson.startDatetime}" /></p>
                                    <p class="mb-3">Duration: <c:out value="${lesson.durationMinutes}" /> minutes</p>
                                    <p class="text-muted"><c:out value="${lesson.description}" /></p>

                                    <!-- Buttons stay at the bottom of the card -->
                                    <div class="mt-auto d-flex gap-2">
                                        <form action="<c:url value='/teacher' />" method="get">
                                            <input type="hidden" name="id" value="${lesson.teacher.id}">
                                            <button type="submit" class="btn btn-outline-dark btn-sm">View Teacher</button>
                                        </form>
                                        <form action="<c:url value='/enroll' />" method="post">
                                            <input type="hidden" name="lessonId" value="${lesson.id}">
                                            <button type="submit" class="btn btn-dark btn-sm">Sign Up</button>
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
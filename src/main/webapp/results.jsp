<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Search Results - Music Lesson Finder</title>
</head>

<body>

    <!-- Navigation -->
    <div class="navbar">
        <a href="<c:url value='/' />">Music Lesson Finder</a>
    </div>

    <!-- Main Content -->
    <div class="container">

        <!-- Page Heading -->
        <div class="page-heading">
            <h1>Search Results</h1>
            <p>Find music lessons near you.</p>
        </div>

        <!-- Search Section -->
        <div class="search-section">

            <form action="<c:url value='/search' />" method="get">

                <div class="search-fields">

                    <!-- Instrument Filter -->
                    <div class="form-group">
                        <select id="instrument" name="instrument" required>
                            <option value="">Select an instrument</option>
                            <c:forEach var="item" items="${instruments}">
                                <option value="<c:out value='${item.name}' />">
                                    <c:out value="${item.name}" />
                            </option>
                            </c:forEach>
                        </select>
                    </div>

                    <!-- ZIP Code Filter -->
                    <div class="form-group">
                        <label for="zipCode">ZIP Code</label>

                        <input type="text"
                               id="zipCode"
                               name="zipCode"
                               value="<c:out value='${zipCode}' />"
                               maxlength="5"
                               pattern="[0-9]{5}"
                               required>
                    </div>

                    <!-- Distance Filter -->
                    <div class="form-group">
                        <label for="radius">Distance</label>

                        <select id="radius" name="radius" required>
                            <option value="5"
                                ${radius == 5 ? 'selected' : ''}>
                                5 miles
                            </option>
                            <option value="10"
                                ${radius == 10 ? 'selected' : ''}>
                                10 miles
                            </option>
                            <option value="25"
                                ${radius == 25 ? 'selected' : ''}>
                                25 miles
                            </option>
                            <option value="50"
                                ${radius == 50 ? 'selected' : ''}>
                                50 miles
                            </option>
                        </select>
                    </div>

                </div>

                <!-- Search Button -->
                <div class="search-button">
                    <button type="submit">Search Lessons</button>
                </div>

            </form>

        </div>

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

                                <h3>
                                    <c:out value="${lesson.title}" />
                                </h3>

                                <p>
                                    Teacher:
                                    <c:out value="${lesson.teacher.displayName}" />
                                </p>

                                <p>
                                    Instrument:
                                    <c:out value="${lesson.instrument.name}" />
                                </p>

                                <p>
                                    Price: $
                                    <c:out value="${lesson.price}" />
                                </p>

                                <p>
                                    Date and Time:
                                    <c:out value="${lesson.startDatetime}" />
                                </p>

                                <p>
                                    Duration:
                                    <c:out value="${lesson.durationMinutes}" />
                                    minutes
                                </p>

                                <p>
                                    <c:out value="${lesson.description}" />
                                </p>

                            </div>

                        </c:forEach>

                    </div>

                </c:otherwise>

            </c:choose>

        </div>

    </div>

</body>
</html>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Music Lesson Finder</title>
</head>
<body>

    <!-- Navigation -->
    <div class="navbar">
    </div>

    <!-- Main Content -->
    <div class="container">
    <c:choose>
        <c:when test="${empty userName}">
            <a href="<c:url value='/logIn' />">Log In</a>
        </c:when>
        <c:otherwise>
            <h3>Welcome ${userName}</h3>
        </c:otherwise>
    </c:choose>

        <!-- Page Heading -->
        <div class="page-heading">
            <h1>Find Music Lessons Near You</h1>

            <h2>Site is not fully built, use these filters for successful results</h2>
            <p>Use Guitar as the instrument for a successful result</p>
            <p>Use zipcode of 53703 for successful result</p>
            <p>Search for music lessons by instrument and location.</p>
        </div>

        <!-- Search Section -->
        <div class="search-section">

            <form action="<c:url value='/search' />" method="get">

                <div class="search-fields">

                    <!-- Instrument Filter -->
                    <div class="form-group">
                        <label for="instrument">Instrument</label>

                        <input type="text"
                               id="instrument"
                               name="instrument"
                               placeholder="Guitar, Piano, Drums..."
                               required>
                    </div>

                    <!-- ZIP Code Filter -->
                    <div class="form-group">
                        <label for="zipCode">ZIP Code</label>

                        <input type="text"
                               id="zipCode"
                               name="zipCode"
                               placeholder="53703"
                               maxlength="5"
                               pattern="[0-9]{5}"
                               required>
                    </div>

                    <!-- Distance Filter -->
                    <div class="form-group">
                        <label for="radius">Distance</label>

                        <select id="radius"
                                name="radius"
                                required>
                            <option value="5">5 miles</option>
                            <option value="10">10 miles</option>
                            <option value="25" selected>25 miles</option>
                            <option value="50">50 miles</option>
                        </select>
                    </div>

                </div>

                <!-- Search Button -->
                <div class="search-button">
                    <button type="submit">Search Lessons</button>
                </div>

            </form>

        </div>

    </div>

</body>
</html>

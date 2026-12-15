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
    <a href="<c:url value='/logIn' />">Log In / Sign Up</a>
    </div>

    <!-- Main Content -->
    <div class="container">

        <!-- Page Heading -->
        <div class="page-heading">
            <h1>Find Music Lessons Near You</h1>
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

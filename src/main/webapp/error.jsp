<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Error - Music Lesson Finder</title>
</head>
<body>
    <div class="navbar">
        <a href="<c:url value='/' />">Music Lesson Finder</a>
    </div>

    <div class="container">
        <h1>Something Went Wrong</h1>

        <p>
            <c:out value="${errorMessage}"
                   default="An unexpected error occurred. Please try again." />
        </p>

        <a href="<c:url value='/' />">Return to Home</a>
    </div>
</body>
</html>

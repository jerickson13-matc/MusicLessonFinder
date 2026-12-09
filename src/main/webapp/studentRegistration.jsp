<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Registration - Music Lesson Finder</title>
</head>
<body>
    <div class="navbar">
        <a href="<c:url value='/' />">Music Lesson Finder</a>
    </div>

    <div class="container">
        <h1>Student Registration</h1>
        <p>Complete your student profile to get started.</p>

        <form action="<c:url value='/registerStudent' />" method="post">

            <div class="form-group">
                <label for="displayName">Display Name:</label>
                <input type="text"
                       id="displayName"
                       name="displayName"
                       maxlength="100"
                       required>
            </div>

            <div class="form-group">
                <label for="contactEmail">Contact Email:</label>
                <input type="email"
                       id="contactEmail"
                       name="contactEmail"
                       maxlength="255">
            </div>

            <div class="form-group">
                <label for="phoneNumber">Phone Number:</label>
                <input type="tel"
                       id="phoneNumber"
                       name="phoneNumber"
                       maxlength="20">
            </div>

            <div class="form-group">
                <label for="profilePictureUrl">Profile Picture URL:</label>
                <input type="url"
                       id="profilePictureUrl"
                       name="profilePictureUrl"
                       maxlength="500">
            </div>

            <button type="submit">Complete Registration</button>

        </form>
    </div>
</body>
</html>

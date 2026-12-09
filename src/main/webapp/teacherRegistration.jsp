<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Teacher Registration - Music Lesson Finder</title>
</head>
<body>
    <div class="navbar">
            <a href="<c:url value='/' />">Music Lesson Finder</a>
        </div>

        <div class="container">
            <h1>Teacher Registration</h1>
            <p>Complete your teacher profile to get started.</p>

            <form action="<c:url value='/registerTeacher' />" method="post">

                <div class="form-group">
                    <label for="displayName">Display Name:</label>
                    <input type="text"
                           id="displayName"
                           name="displayName"
                           maxlength="100"
                           required>
                </div>

                <div class="form-group">
                    <label for="aboutMe">About Me:</label>
                    <textarea id="aboutMe"
                              name="aboutMe"
                              rows="4"></textarea>
                </div>

                <div class="form-group">
                    <label for="yearsExperience">Years of Experience:</label>
                    <input type="number"
                           id="yearsExperience"
                           name="yearsExperience"
                           min="0">
                </div>

                <div class="form-group">
                    <label for="zipCode">ZIP Code:</label>
                    <input type="text"
                           id="zipCode"
                           name="zipCode"
                           maxlength="5"
                           pattern="[0-9]{5}"
                           required>
                </div>

                <div class="form-group">
                    <label for="city">City:</label>
                    <input type="text"
                           id="city"
                           name="city"
                           maxlength="100"
                           required>
                </div>

                <div class="form-group">
                    <label for="state">State (2-letter abbreviation):</label>
                    <input type="text"
                           id="state"
                           name="state"
                           maxlength="2"
                           required>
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

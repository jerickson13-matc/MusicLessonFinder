<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang = "en">
<head>
    <meta charset="UTF-8">
    <title>Choose Account Type - Music Lesson Finder</title>
</head>
<body>
    <div class="navbar">
        <a href="<c:url value='/' />">Music Lesson Finder</a>
    </div>

    <div class="container">
        <h1>Choose Your Account Type</h1>
        <p>Are you registering as a Student or Teacher?</p>

        <div class="account-options">

            <h2>Student</h2>
            <p>Find and enroll in music lessons.</p>
            <a href="<c:url value='/register?type=student' />">
                Continue as Student
            </a>

            <h2>Teacher</h2>
            <p>Create and manage music lessons.</p>
            <a href="<c:url value='/register?type=teacher' />">
                Continue as Teacher
            </a>

        </div>
    </div>
</body>
</html>

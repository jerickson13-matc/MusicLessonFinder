<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="${empty student ? 'Student Registration' : 'Edit Profile'}" />

<%@ include file="header.jsp" %>
<%@ include file="nav.jsp" %>

    <div class="container">
        <h1><c:out value="${pageTitle}" /></h1>

        <c:if test="${empty student}">
            <p>Complete your student profile to get started.</p>
        </c:if>

        <form action="<c:url value='/registerStudent' />" method="post">

            <div class="form-group">
                <label for="displayName">Display Name:</label>
                <input type="text"
                       id="displayName"
                       name="displayName"
                       value="<c:out value='${student.displayName}' />"
                       maxlength="100"
                       required>
            </div>

            <div class="form-group">
                <label for="contactEmail">Contact Email:</label>
                <input type="email"
                       id="contactEmail"
                       name="contactEmail"
                       value="<c:out value='${student.contactEmail}' />"
                       maxlength="255">
            </div>

            <div class="form-group">
                <label for="phoneNumber">Phone Number:</label>
                <input type="tel"
                       id="phoneNumber"
                       name="phoneNumber"
                       value="<c:out value='${student.phoneNumber}' />"
                       maxlength="20">
            </div>

            <div class="form-group">
                <label for="profilePictureUrl">Profile Picture URL:</label>
                <input type="url"
                       id="profilePictureUrl"
                       name="profilePictureUrl"
                       value="<c:out value='${student.profilePictureUrl}' />"
                       maxlength="500">
            </div>

            <button type="submit">${empty student ? 'Complete Registration' : 'Save Changes'}</button>

        </form>
    </div>
<%@ include file="footer.jsp" %>

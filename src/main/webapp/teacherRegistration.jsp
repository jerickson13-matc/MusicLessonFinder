<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="${empty teacher ? 'Teacher Registration' : 'Edit Profile'}" />

<%@ include file="header.jsp" %>
<%@ include file="nav.jsp" %>

        <div class="container">
            <h1><c:out value="${pageTitle}" /></h1>

            <c:if test="${empty teacher}">
                <p>Complete your teacher profile to get started.</p>
            </c:if>

            <form action="<c:url value='/registerTeacher' />" method="post">

                <div class="form-group">
                    <label for="displayName">Display Name:</label>
                    <input type="text"
                           id="displayName"
                           name="displayName"
                           value="<c:out value='${teacher.displayName}' />"
                           maxlength="100"
                           required>
                </div>

                <div class="form-group">
                    <label for="aboutMe">About Me:</label>
                    <textarea id="aboutMe"
                              name="aboutMe"
                              rows="4"><c:out value="${teacher.aboutMe}" /></textarea>
                </div>

                <div class="form-group">
                    <label for="yearsExperience">Years of Experience:</label>
                    <input type="number"
                           id="yearsExperience"
                           name="yearsExperience"
                           value="${teacher.yearsExperience}"
                           min="0">
                </div>

                <div class="form-group">
                    <label for="zipCode">ZIP Code:</label>
                    <input type="text"
                           id="zipCode"
                           name="zipCode"
                           value="<c:out value='${teacher.zipCode}' />"
                           maxlength="5"
                           pattern="[0-9]{5}"
                           required>
                </div>

                <div class="form-group">
                    <label for="city">City:</label>
                    <input type="text"
                           id="city"
                           name="city"
                           value="<c:out value='${teacher.city}' />"
                           maxlength="100"
                           required>
                </div>

                <div class="form-group">
                    <label for="state">State (2-letter abbreviation):</label>
                    <input type="text"
                           id="state"
                           name="state"
                           value="<c:out value='${teacher.state}' />"
                           maxlength="2"
                           required>
                </div>

                <div class="form-group">
                    <label for="profilePictureUrl">Profile Picture URL:</label>
                    <input type="url"
                           id="profilePictureUrl"
                           name="profilePictureUrl"
                           value="<c:out value='${teacher.profilePictureUrl}' />"
                           maxlength="500">
                </div>

                <button type="submit">${empty teacher ? 'Complete Registration' : 'Save Changes'}</button>

            </form>
        </div>
<%@ include file="footer.jsp" %>
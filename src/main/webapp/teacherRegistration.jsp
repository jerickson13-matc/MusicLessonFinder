<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="${empty teacher ? 'Teacher Registration' : 'Edit Profile'}" scope="request" />

<c:import url="/header.jsp" />
<c:import url="/nav.jsp" />

        <div class="container my-4" style="max-width: 600px;">
            <h1 class="text-center mb-3"><c:out value="${pageTitle}" /></h1>

            <c:if test="${empty teacher}">
                <p class="text-center text-muted">Complete your teacher profile to get started.</p>
            </c:if>

            <form action="<c:url value='/registerTeacher' />" method="post" class="card card-body shadow-sm">

                <div class="mb-3">
                    <label class="form-label" for="displayName">Display Name:</label>
                    <input class="form-control" type="text"
                           id="displayName"
                           name="displayName"
                           value="<c:out value='${teacher.displayName}' />"
                           maxlength="100"
                           required>
                </div>

                <div class="mb-3">
                    <label class="form-label" for="aboutMe">About Me:</label>
                    <textarea class="form-control" id="aboutMe"
                              name="aboutMe"
                              rows="4"><c:out value="${teacher.aboutMe}" /></textarea>
                </div>

                <div class="mb-3">
                    <label class="form-label" for="yearsExperience">Years of Experience:</label>
                    <input class="form-control" type="number"
                           id="yearsExperience"
                           name="yearsExperience"
                           value="${teacher.yearsExperience}"
                           min="0">
                </div>

                <div class="mb-3">
                    <label class="form-label" for="zipCode">ZIP Code:</label>
                    <input class="form-control" type="text"
                           id="zipCode"
                           name="zipCode"
                           value="<c:out value='${teacher.zipCode}' />"
                           maxlength="5"
                           pattern="[0-9]{5}"
                           required>
                </div>

                <div class="mb-3">
                    <label class="form-label" for="city">City:</label>
                    <input class="form-control" type="text"
                           id="city"
                           name="city"
                           value="<c:out value='${teacher.city}' />"
                           maxlength="100"
                           required>
                </div>

                <div class="mb-3">
                    <label class="form-label" for="state">State (2-letter abbreviation):</label>
                    <input class="form-control" type="text"
                           id="state"
                           name="state"
                           value="<c:out value='${teacher.state}' />"
                           maxlength="2"
                           required>
                </div>

                <div class="mb-3">
                    <label class="form-label" for="profilePictureUrl">Profile Picture URL:</label>
                    <input class="form-control" type="url"
                           id="profilePictureUrl"
                           name="profilePictureUrl"
                           value="<c:out value='${teacher.profilePictureUrl}' />"
                           maxlength="500">
                </div>

                <button type="submit" class="btn btn-dark w-100">${empty teacher ? 'Complete Registration' : 'Save Changes'}</button>

            </form>
        </div>
<c:import url="/footer.jsp" />
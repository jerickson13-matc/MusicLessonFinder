<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="${empty student ? 'Student Registration' : 'Edit Profile'}" scope="request" />

<c:import url="/header.jsp" />
<c:import url="/nav.jsp" />

    <div class="container my-4" style="max-width: 600px;">
        <h1 class="text-center mb-3"><c:out value="${pageTitle}" /></h1>

        <c:if test="${empty student}">
            <p class="text-center text-muted">Complete your student profile to get started.</p>
        </c:if>

        <form action="<c:url value='/registerStudent' />" method="post" class="card card-body shadow-sm">

            <div class="mb-3">
                <label class="form-label" for="displayName">Display Name:</label>
                <input class="form-control" type="text"
                        id="displayName"
                        name="displayName"
                        value="<c:out value='${student.displayName}' />"
                        maxlength="100"
                        required>
            </div>

            <div class="mb-3">
                <label class="form-label" for="contactEmail">Contact Email:</label>
                <input class="form-control" type="email"
                       id="contactEmail"
                       name="contactEmail"
                       value="<c:out value='${student.contactEmail}' />"
                       maxlength="255">
            </div>

            <div class="mb-3">
                <label class="form-label" for="phoneNumber">Phone Number:</label>
                <input class="form-control" type="tel"
                       id="phoneNumber"
                       name="phoneNumber"
                       value="<c:out value='${student.phoneNumber}' />"
                       maxlength="20">
            </div>

            <div class="mb-3">
                <label class="form-label" for="profilePictureUrl">Profile Picture URL:</label>
                <input class="form-control" type="url"
                       id="profilePictureUrl"
                       name="profilePictureUrl"
                       value="<c:out value='${student.profilePictureUrl}' />"
                       maxlength="500">
            </div>

            <button type="submit" class="btn btn-dark w-100">${empty student ? 'Complete Registration' : 'Save Changes'}</button>

        </form>
    </div>
<c:import url="/footer.jsp" />

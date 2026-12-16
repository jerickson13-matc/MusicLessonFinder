<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="navbar">
    <a href="<c:url value='/' />">Music Lesson Finder</a>

    <c:choose>
        <c:when test="${sessionScope.accountType == 'student'}">
            <a href="<c:url value='/studentProfile.jsp' />">My Profile</a>
        </c:when>
        <c:when test="${sessionScope.accountType == 'teacher'}">
            <a href="<c:url value='/teacherProfile.jsp' />">My Profile</a>
        </c:when>
        <c:when test="${not empty sessionScope.userId}">
            <a href="<c:url value='/chooseAccountType.jsp' />">Finish Registration</a>
        </c:when>
        <c:otherwise>
            <a href="<c:url value='/logIn' />">Log In / Sign Up</a>
        </c:otherwise>
    </c:choose>
</div>
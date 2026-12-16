<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<nav class="navbar bg-dark border-bottom border-secondary">
    <div class="container justify-content-end">
        <c:choose>
            <c:when test="${sessionScope.accountType == 'student'}">
                <a class="btn btn-outline-light btn-sm" href="<c:url value='/studentProfile' />">My Profile</a>
            </c:when>
            <c:when test="${sessionScope.accountType == 'teacher'}">
                <a class="btn btn-outline-light btn-sm" href="<c:url value='/teacherProfile' />">My Profile</a>
            </c:when>
            <c:when test="${not empty sessionScope.userId}">
                <a class="btn btn-outline-light btn-sm" href="<c:url value='/chooseAccountType.jsp' />">Finish Registration</a>
            </c:when>
            <c:otherwise>
                <a class="btn btn-outline-light btn-sm" href="<c:url value='/logIn' />">Log In / Sign Up</a>
            </c:otherwise>
        </c:choose>
    </div>
</nav>
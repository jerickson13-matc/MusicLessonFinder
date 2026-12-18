<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Error" scope="request" />

<c:import url="/header.jsp" />
<c:import url="/nav.jsp" />

    <div class="container my-5 text-center" style="max-width: 600px;">
        <h1 class="mb-3">Something Went Wrong</h1>

        <p class="text-muted mb-4">
            <c:out value="${errorMessage}"
            default="An unexpected error occurred. Please try again." />
        </p>

        <a class="btn btn-dark" href="<c:url value='/' />">Return to Home</a>
    </div>
<c:import url="/footer.jsp" />
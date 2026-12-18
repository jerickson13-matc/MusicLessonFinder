<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Find Lessons" scope="request" />

<c:import url="/header.jsp" />
<c:import url="/nav.jsp" />

<div class="container">

    <div class="page-heading text-center mt-4">
        <h1>Find Music Lessons Near You</h1>
    </div>

    <c:import url="/search.jsp" />

</div>

<c:import url="/footer.jsp" />
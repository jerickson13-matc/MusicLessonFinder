<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="Find Lessons" />

<%@ include file="header.jsp" %>
<%@ include file="nav.jsp" %>

<div class="container">

    <div class="page-heading text-center mt-4">
        <h1>Find Music Lessons Near You</h1>
    </div>

    <%@ include file="search.jsp" %>

</div>

<%@ include file="footer.jsp" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<c:set var="pageTitle" value="Choose Account Type" scope="request" />

<c:import url="/header.jsp" />
<c:import url="/nav.jsp" />

    <div class="container my-5" style="max-width: 800px;">
        <h1 class="text-center mb-2">Choose Your Account Type</h1>
        <p class="text-center text-muted mb-4">Are you registering as a Student or Teacher?</p>

        <div class="row row-cols-1 row-cols-md-2 g-4">

            <!-- Student -->
            <div class="col">
                <div class="card h-100 shadow-sm text-center">
                    <div class="card-body d-flex flex-column">
                        <h2 class="card-title h4">Student</h2>
                        <p class="text-muted">Find and enroll in music lessons.</p>
                        <a class="btn btn-dark mt-auto" href="<c:url value='/register?type=student' />">
                            Continue as Student
                        </a>
                    </div>
                </div>
            </div>

            <!-- Teacher -->
            <div class="col">
                <div class="card h-100 shadow-sm text-center">
                    <div class="card-body d-flex flex-column">
                        <h2 class="card-title h4">Teacher</h2>
                        <p class="text-muted">Create and manage music lessons.</p>
                        <a class="btn btn-dark mt-auto" href="<c:url value='/register?type=teacher' />">
                            Continue as Teacher
                        </a>
                    </div>
                </div>
            </div>

        </div>
    </div>
<c:import url="/footer.jsp" />

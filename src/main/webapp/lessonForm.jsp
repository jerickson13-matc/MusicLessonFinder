<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="${empty lesson ? 'Create Lesson' : 'Edit Lesson'}" scope="request" />

<c:import url="/header.jsp" />
<c:import url="/nav.jsp" />

<div class="container my-4" style="max-width: 600px;">

    <h1 class="text-center mb-3"><c:out value="${pageTitle}" /></h1>

    <form action="<c:url value='/lessonForm' />" method="post" class="card card-body shadow-sm">

        <c:if test="${not empty lesson}">
            <input type="hidden" name="lessonId" value="${lesson.id}">
        </c:if>

        <div class="mb-3">
            <label class="form-label" for="title">Title:</label>
            <input class="form-control" type="text"
                   id="title"
                   name="title"
                   value="<c:out value='${lesson.title}' />"
                   maxlength="150"
                   required>
        </div>

        <div class="mb-3">
            <label class="form-label" for="description">Description:</label>
            <textarea class="form-control" id="description"
                      name="description"
                      rows="4"><c:out value="${lesson.description}" /></textarea>
        </div>

        <div class="mb-3">
            <label class="form-label" for="instrumentId">Instrument:</label>
            <select class="form-select" id="instrumentId" name="instrumentId" required>
                <option value="">Select an instrument</option>
                <c:forEach var="item" items="${instruments}">
                    <option value="${item.id}" ${item.id == lesson.instrument.id ? 'selected' : ''}>
                        <c:out value="${item.name}" />
                    </option>
                </c:forEach>
            </select>
        </div>

        <div class="mb-3">
            <label class="form-label" for="price">Price ($):</label>
            <input class="form-control" type="number"
                   id="price"
                   name="price"
                   value="${lesson.price}"
                   min="0"
                   max="999999.99"
                   step="0.01"
                   required>
        </div>

        <div class="mb-3">
            <label class="form-label" for="startDatetime">Date and Time:</label>
            <input class="form-control" type="datetime-local"
                   id="startDatetime"
                   name="startDatetime"
                   value="${lesson.startDatetime}"
                   required>
        </div>

        <div class="mb-3">
            <label class="form-label" for="durationMinutes">Duration (minutes):</label>
            <input class="form-control" type="number"
                   id="durationMinutes"
                   name="durationMinutes"
                   value="${lesson.durationMinutes}"
                   min="1"
                   required>
        </div>

        <div class="mb-3">
            <label class="form-label" for="maxStudents">Max Students:</label>
            <input class="form-control" type="number"
                   id="maxStudents"
                   name="maxStudents"
                   value="${empty lesson ? 1 : lesson.maxStudents}"
                   min="1"
                   required>
        </div>

        <div class="mb-3 form-check">
            <input class="form-check-input"
                   type="checkbox"
                   id="active"
                   name="active"
                   ${empty lesson || lesson.active ? 'checked' : ''}>
            <label class="form-check-label" for="active">Active (shown in search results)</label>
        </div>

        <button type="submit" class="btn btn-dark w-100">${empty lesson ? 'Create Lesson' : 'Save Changes'}</button>

    </form>

</div>

<c:import url="/footer.jsp" />
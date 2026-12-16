<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="pageTitle" value="${empty lesson ? 'Create Lesson' : 'Edit Lesson'}" />

<%@ include file="header.jsp" %>
<%@ include file="nav.jsp" %>

<div class="container">

    <h1><c:out value="${pageTitle}" /></h1>

    <form action="<c:url value='/lessonForm' />" method="post">

        <c:if test="${not empty lesson}">
            <input type="hidden" name="lessonId" value="${lesson.id}">
        </c:if>

        <div class="form-group">
            <label for="title">Title:</label>
            <input type="text"
                   id="title"
                   name="title"
                   value="<c:out value='${lesson.title}' />"
                   maxlength="150"
                   required>
        </div>

        <div class="form-group">
            <label for="description">Description:</label>
            <textarea id="description"
                      name="description"
                      rows="4"><c:out value="${lesson.description}" /></textarea>
        </div>

        <div class="form-group">
            <label for="instrumentId">Instrument:</label>
            <select id="instrumentId" name="instrumentId" required>
                <option value="">Select an instrument</option>
                <c:forEach var="item" items="${instruments}">
                    <option value="${item.id}" ${item.id == lesson.instrument.id ? 'selected' : ''}>
                        <c:out value="${item.name}" />
                    </option>
                </c:forEach>
            </select>
        </div>

        <div class="form-group">
            <label for="price">Price ($):</label>
            <input type="number"
                   id="price"
                   name="price"
                   value="${lesson.price}"
                   min="0"
                   max="999999.99"
                   step="0.01"
                   required>
        </div>

        <div class="form-group">
            <label for="startDatetime">Date and Time:</label>
            <input type="datetime-local"
                   id="startDatetime"
                   name="startDatetime"
                   value="${lesson.startDatetime}"
                   required>
        </div>

        <div class="form-group">
            <label for="durationMinutes">Duration (minutes):</label>
            <input type="number"
                   id="durationMinutes"
                   name="durationMinutes"
                   value="${lesson.durationMinutes}"
                   min="1"
                   required>
        </div>

        <div class="form-group">
            <label for="maxStudents">Max Students:</label>
            <input type="number"
                   id="maxStudents"
                   name="maxStudents"
                   value="${empty lesson ? 1 : lesson.maxStudents}"
                   min="1"
                   required>
        </div>

        <div class="form-group">
            <input type="checkbox"
                   id="active"
                   name="active"
                   ${empty lesson || lesson.active ? 'checked' : ''}>
            <label for="active">Active (shown in search results)</label>
        </div>

        <button type="submit">${empty lesson ? 'Create Lesson' : 'Save Changes'}</button>

    </form>

</div>

<%@ include file="footer.jsp" %>
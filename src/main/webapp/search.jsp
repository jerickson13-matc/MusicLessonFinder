<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="search-section my-4">
    <form action="<c:url value='/search' />" method="get"
          class="row g-3 justify-content-center align-items-end">

        <!-- Instrument Filter -->
        <div class="col-12 col-sm-6 col-md-auto">
            <label for="instrument" class="form-label">Instrument</label>
            <select id="instrument" name="instrument" class="form-select" required>
                <option value="">Select an instrument</option>
                <c:forEach var="item" items="${instruments}">
                    <option value="<c:out value='${item.name}' />"
                        ${item.name == instrument ? 'selected' : ''}>
                        <c:out value="${item.name}" />
                    </option>
                </c:forEach>
            </select>
        </div>

        <!-- ZIP Code Filter -->
        <div class="col-12 col-sm-6 col-md-auto">
            <label for="zipCode" class="form-label">ZIP Code</label>
            <input type="text"
                   id="zipCode"
                   name="zipCode"
                   class="form-control"
                   value="<c:out value='${zipCode}' />"
                   placeholder="53703"
                   maxlength="5"
                   pattern="[0-9]{5}"
                   required>
        </div>

        <!-- Distance Filter -->
        <div class="col-12 col-sm-6 col-md-auto">
            <label for="radius" class="form-label">Distance</label>
            <select id="radius" name="radius" class="form-select" required>
                <option value="5" ${radius == 5 ? 'selected' : ''}>5 miles</option>
                <option value="10" ${radius == 10 ? 'selected' : ''}>10 miles</option>
                <option value="25" ${radius == 25 || empty radius ? 'selected' : ''}>25 miles</option>
                <option value="50" ${radius == 50 ? 'selected' : ''}>50 miles</option>
            </select>
        </div>

        <!-- Sort -->
        <div class="col-12 col-sm-6 col-md-auto">
            <label for="sort" class="form-label">Sort By</label>
            <select id="sort" name="sort" class="form-select">
                <option value="distance" ${sort == 'price' ? '' : 'selected'}>Distance</option>
                <option value="price" ${sort == 'price' ? 'selected' : ''}>Price (low to high)</option>
            </select>
        </div>

        <!-- Search Button -->
        <div class="col-12 col-md-auto">
            <button type="submit" class="btn btn-dark w-100">Search Lessons</button>
        </div>
    </form>
</div>
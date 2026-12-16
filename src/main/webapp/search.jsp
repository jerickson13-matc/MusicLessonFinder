<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div class="search-section">
    <form action="<c:url value='/search' />" method="get">

        <div class="search-fields">

            <!-- Instrument Filter -->
            <div class="form-group">
                <label for="instrument">Instrument</label>
                <select id="instrument" name="instrument" required>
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
            <div class="form-group">
                <label for="zipCode">ZIP Code</label>
                <input type="text"
                       id="zipCode"
                       name="zipCode"
                       value="<c:out value='${zipCode}' />"
                       placeholder="53703"
                       maxlength="5"
                       pattern="[0-9]{5}"
                       required>
            </div>

            <!-- Distance Filter -->
            <div class="form-group">
                <label for="radius">Distance</label>
                <select id="radius" name="radius" required>
                    <option value="5" ${radius == 5 ? 'selected' : ''}>5 miles</option>
                    <option value="10" ${radius == 10 ? 'selected' : ''}>10 miles</option>
                    <option value="25" ${radius == 25 || empty radius ? 'selected' : ''}>25 miles</option>
                    <option value="50" ${radius == 50 ? 'selected' : ''}>50 miles</option>
                </select>
            </div>

             <!-- Sort -->
             <div class="form-group">
                <label for="sort">Sort By</label>
                <select id="sort" name="sort">
                    <option value="distance" ${sort == 'price' ? '' : 'selected'}>Distance</option>
                    <option value="price" ${sort == 'price' ? 'selected' : ''}>Price (low to high)</option>
                </select>
             </div>

        </div>

        <!-- Search Button -->
        <div class="search-button">
            <button type="submit">Search Lessons</button>
        </div>

    </form>
</div>
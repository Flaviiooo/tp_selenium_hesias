<%@ page contentType="text/html;charset=UTF-8" %>
<%@ include file="../tag.jsp" %>
<c:set var="title" scope="request" value="Avis"/>
<jsp:include flush="true" page="${contextPath}/WEB-INF/jsp/base.jsp"/>

<div class="container mt-5">
    <nav aria-label="breadcrumb">
        <ol class="breadcrumb">
            <li class="breadcrumb-item"><a class="btn-link" href="${contextPath}/">Accueil</a></li>
            <li class="breadcrumb-item active" aria-current="page">Les jeux</li>
        </ol>
    </nav>

    <h1>
        Les jeux
        <c:if test="${not empty selectedGenre}">
            <span class="selected-genre">: ${fn:escapeXml(selectedGenre.name)}</span>
            <a href="${fn:escapeXml(jspUtils.generateFilterUrl(currentUrl, currentQuery, 'genre', ''))}" class="btn-link fs-6 ms-2" title="Retirer ce filtre">
                <i class="fa fa-xmark"></i> Tous les genres
            </a>
        </c:if>
        <c:if test="${not empty selectedPublisher}">
            <span class="selected-publisher">: ${fn:escapeXml(selectedPublisher.name)}</span>
            <a href="${fn:escapeXml(jspUtils.generateFilterUrl(currentUrl, currentQuery, 'editeur', ''))}" class="btn-link fs-6 ms-2" title="Retirer ce filtre">
                <i class="fa fa-xmark"></i> Tous les éditeurs
            </a>
        </c:if>
        <c:if test="${not empty selectedPlatform}">
            <span class="selected-platform">: ${fn:escapeXml(selectedPlatform.name)}</span>
            <a href="${fn:escapeXml(jspUtils.generateFilterUrl(currentUrl, currentQuery, 'plateforme', ''))}" class="btn-link fs-6 ms-2" title="Retirer ce filtre">
                <i class="fa fa-xmark"></i> Toutes les plateformes
            </a>
        </c:if>
        <security:authorize access="hasRole('MODERATOR')">
            <a href="${UrlRoute.URL_GAME_NEW}" class="ms-2" title="Ajouter un jeu">
                <i class="fa fa-circle-plus link-green"></i>
            </a>
        </security:authorize>
    </h1>

    <div class="d-flex justify-content-between">
        <div class="d-flex">
            <!-- Label à afficher -->
            <c:set var="label" scope="request" value="Date"/>
            <!-- Sur quelle propriété de l'objet on souhaite trier -->
            <c:set var="sortable" value="publishedAt"/>
            <%@ include file="../component/sortable.jsp" %>

            <c:set var="label" scope="request" value="Name"/>
            <c:set var="sortable" value="name"/>
            <%@ include file="../component/sortable.jsp" %>

            <c:set var="label" scope="request" value="Genre"/>
            <c:set var="sortable" value="genre.name"/>
            <%@ include file="../component/sortable.jsp" %>

            <c:set var="label" scope="request" value="Editeur"/>
            <c:set var="sortable" value="publisher.name"/>
            <%@ include file="../component/sortable.jsp" %>

            <div class="sort-filter mt-4 me-3">
                <select class="form-select sortable-select" aria-label="Filtrer par classification">
                    <option value="all"
                            data-filter-url="${fn:escapeXml(jspUtils.generateFilterUrl(currentUrl, currentQuery, 'classification', ''))}"
                    >
                        Toutes les classifications
                    </option>
                    <c:forEach items="${classifications}" var="filterOption">
                        <option value="classification=${fn:escapeXml(filterOption.slug)}"
                                data-filter-url="${fn:escapeXml(jspUtils.generateFilterUrl(currentUrl, currentQuery, 'classification', filterOption.slug))}"
                                ${selectedClassification.slug == filterOption.slug ? 'selected' : ''}
                        >
                            ${fn:escapeXml(filterOption.name)}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="sort-filter mt-4 me-3">
                <select class="form-select sortable-select" aria-label="Filtrer par modèle économique">
                    <option value="all"
                            data-filter-url="${fn:escapeXml(jspUtils.generateFilterUrl(currentUrl, currentQuery, 'modele-economique', ''))}"
                    >
                        Tous les modèles économiques
                    </option>
                    <c:forEach items="${businessModels}" var="filterOption">
                        <option value="modele-economique=${fn:escapeXml(filterOption.slug)}"
                                data-filter-url="${fn:escapeXml(jspUtils.generateFilterUrl(currentUrl, currentQuery, 'modele-economique', filterOption.slug))}"
                                ${selectedBusinessModel.slug == filterOption.slug ? 'selected' : ''}
                        >
                            ${fn:escapeXml(filterOption.name)}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <%@ include file="../component/filter-reset.jsp" %>
        </div>

        <c:set var="page" scope="request" value="${pageGames}"/>
        <%@ include file="../component/pagination-number.jsp" %>
    </div>
    <c:choose>
        <c:when test="${pageGames.content.size() > 0}">
            <div class="row mt-3">
                <c:forEach items="${pageGames.content}" var="game">
                    <%@ include file="../component/entity/game-card.jsp" %>
                </c:forEach>
            </div>
            <%@ include file="../component/pagination.jsp" %>
        </c:when>
        <c:otherwise>
            <%-- Les filtres restent affichés au-dessus pour pouvoir les modifier --%>
            <p class="no-game mt-4">
                Aucun jeu ne correspond à ces critères.
                <a href="${fn:escapeXml(currentUrl)}" class="btn-link">Voir tous les jeux</a>
            </p>
        </c:otherwise>
    </c:choose>
</div>

<%@ include file="../footer.jsp" %>

<%@ page contentType="text/html;charset=UTF-8" %>

<a class="col-md-4 mt-3 main-game-card" href="${UrlRoute.URL_GAME}/${fn:escapeXml(game.slug)}">
    <div class="game-card">
        <div class="d-flex justify-content-between">
            <p>${fn:escapeXml(game.name)}</p>
            <p>${fn:escapeXml(game.publisher.name)}</p>
        </div>
        <div class="game-card-img">
            <img alt="${fn:escapeXml(game.name)}" src="${fn:escapeXml(game.image)}">
        </div>
        <div class="d-flex justify-content-between">
            <p>${dateUtils.getDateFormat(game.publishedAt, "dd/MM/yyyy")}</p>
            <p>${fn:escapeXml(game.genre.name)}</p>
        </div>
    </div>
</a>
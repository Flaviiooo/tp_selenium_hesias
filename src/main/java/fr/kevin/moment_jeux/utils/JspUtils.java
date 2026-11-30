package fr.kevin.moment_jeux.utils;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;

@Service
@AllArgsConstructor
public class JspUtils {

    /**
     * Extrait en texte brut d'un contenu HTML (ex. la description d'un avis).
     * Les balises sont retirées AVANT de couper : couper du HTML peut laisser une balise
     * ouverte ou tronquée (ex. "</str...") qui casse la mise en page de toute la suite de la page.
     * Le résultat est du texte : il doit être affiché échappé (c:out par défaut).
     */
    public String excerpt(String html, int size) {
        if (html == null) {
            return "";
        }
        String text = html
            .replaceAll("(?i)</?br\\s*/?>", " ") // sauts de ligne -> espace
            .replaceAll("<[^>]*>", "")            // retire les autres balises
            .replaceAll("\\s+", " ")
            .trim();
        if (text.length() <= size) {
            return text;
        }
        int cut = text.lastIndexOf(' ', size); // coupe sur un mot entier
        return text.substring(0, cut > 0 ? cut : size) + "...";
    }

    public String getCssClas(float rating) {
        if (rating <= 5) return "rating-5";
        if (rating <= 10) return "rating-10";
        if (rating <= 15) return "rating-15";
        if (rating < 20) return "rating-19";
        return "rating-20";
    }

    public String getStringRating(float rating) {
        return ("" + rating).replace(".0", "");
    }

    /**
     * Génère une URL, à partir d'une URL contenant, possiblement, des query Param
     * et les nouveaux query params
     *
     * @param currentUrl, l'URL de la page courante (le path !)
     * @param addQueryParams, les paramètres de requêtes à ajouter
     * @return la requête formattée correctement avec les anciens et nouveaux query params
     */
    public String generateUrlFrom(
        String currentUrl,
        String... addQueryParams
    ) {
    // String... :  la méthode prend autant de paramètres de type String que voulu
    // Et les ajoute automatiquement dans une Liste
        UriComponentsBuilder url = UriComponentsBuilder.fromUriString(currentUrl);
        for (String queryParam : addQueryParams) {
            if (!queryParam.isEmpty()) {
                if (queryParam.contains("&")) { // existing old query param
                    String[] oldQueryParams = queryParam.split("&");
                    for (String oldQueryParamSplit : oldQueryParams) {
                        String[] parsed = oldQueryParamSplit.split("=");
                        url = addQueryParam(url, parsed[0], parsed[1]);
                    }
                } else {
                    String[] parsed = queryParam.split("=");
                    url = addQueryParam(url, parsed[0], parsed[1]);
                }
            }
        }
        String urlOut = url.toUriString();
        return urlOut;
    }

    /**
     * Génère l'URL d'un filtre de liste en conservant les autres query params (tri, autres filtres).
     * La pagination est retirée : le nombre de résultats change, on repart de la première page.
     *
     * @param currentUrl,   l'URL de la page courante (le path !)
     * @param currentQuery, les query params actuels (ex. genre=fps&sort=name,asc)
     * @param filterName,   le nom du filtre (ex. classification)
     * @param filterValue,  sa valeur ; vide pour retirer le filtre
     */
    public String generateFilterUrl(
        String currentUrl,
        String currentQuery,
        String filterName,
        String filterValue
    ) {
        UriComponentsBuilder url = UriComponentsBuilder.fromUriString(currentUrl);
        if (currentQuery != null && !currentQuery.isEmpty()) {
            url.query(currentQuery);
        }
        if (filterValue == null || filterValue.isEmpty()) {
            url.replaceQueryParam(filterName);
        } else {
            url.replaceQueryParam(filterName, filterValue);
        }
        url.replaceQueryParam("page");
        return url.build().toUriString();
    }

    private UriComponentsBuilder addQueryParam(UriComponentsBuilder uri, String queryParamName, String queryParamValue) {
        if (queryParamName.equals("sort")) {
            String queryAttribute = queryParamValue.split(",")[0];
            if (uri.toUriString().contains(queryParamName + "=" + queryAttribute + ",")) {
                String replacement = "";
                if (!uri.toUriString().contains(queryParamName + "=" + queryParamValue)) {
                    replacement = "sort=" + queryAttribute + ",desc";
                    if (queryParamValue.contains("asc")) {
                        replacement = "sort=" + queryAttribute + ",asc";
                    }
                }
                uri = UriComponentsBuilder.fromUriString(
                        uri.toUriString()
                                .replaceAll("sort=" + queryAttribute + ",(asc|desc)", replacement));
                return uri;
            }
            return uri.queryParam(queryParamName, queryParamValue);
        }
        return uri.replaceQueryParam(queryParamName, queryParamValue);
    }

}

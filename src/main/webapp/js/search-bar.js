/**
 * Barre de recherche des jeux (en-tête de toutes les pages).
 *
 * - À partir de 2 caractères, et après 300 ms sans frappe, interroge /jeu/recherche?q=...
 * - Affiche au maximum 5 jeux (nom + genre) sous le champ, chacun étant un lien vers la fiche du jeu.
 * - Affiche "Aucun jeu trouvé" s'il n'y a pas de résultat.
 * - Vider le champ ou appuyer sur Échap ferme la liste.
 */
const SEARCH_MIN_LENGTH = 2;
const SEARCH_DELAY_MS = 300;

function initSearchBar() {
    const input = document.querySelector('[data-search-bar-games]');
    if (!input) {
        return;
    }
    const container = input.closest('.main-container').querySelector('.search-response-container');
    const searchUrl = input.getAttribute('data-search-url');
    const gameUrl = input.getAttribute('data-game-url');
    let timer = null;
    let controller = null;

    const clearResults = () => {
        container.innerHTML = '';
    };

    const renderResults = (games) => {
        clearResults();
        const list = document.createElement('ul');
        list.className = 'search-results list-group';
        if (games.length === 0) {
            const empty = document.createElement('li');
            empty.className = 'list-group-item search-no-result';
            empty.textContent = 'Aucun jeu trouvé';
            list.appendChild(empty);
        }
        games.forEach((game) => {
            const item = document.createElement('li');
            item.className = 'list-group-item search-result';
            const link = document.createElement('a');
            link.href = gameUrl + encodeURIComponent(game.slug);
            link.className = 'search-result-link';
            const name = document.createElement('span');
            name.className = 'search-result-name';
            name.textContent = game.name;
            const genre = document.createElement('small');
            genre.className = 'search-result-genre';
            genre.textContent = game.genre;
            link.append(name, genre);
            item.appendChild(link);
            list.appendChild(item);
        });
        container.appendChild(list);
    };

    const search = async (query) => {
        // Annule la requête précédente si l'utilisateur a continué à taper
        if (controller) {
            controller.abort();
        }
        controller = new AbortController();
        try {
            const response = await fetch(searchUrl + '?q=' + encodeURIComponent(query), {
                headers: { 'Accept': 'application/json' },
                signal: controller.signal
            });
            if (!response.ok) {
                return;
            }
            renderResults(await response.json());
        } catch (error) {
            if (error.name !== 'AbortError') {
                console.error('Recherche impossible', error);
            }
        }
    };

    input.addEventListener('input', () => {
        clearTimeout(timer);
        const query = input.value.trim();
        if (query.length < SEARCH_MIN_LENGTH) {
            if (controller) {
                controller.abort();
            }
            clearResults();
            return;
        }
        timer = setTimeout(() => search(query), SEARCH_DELAY_MS);
    });

    input.addEventListener('keydown', (event) => {
        if (event.key === 'Escape') {
            input.value = '';
            clearResults();
        }
    });
}

window.addEventListener('load', () => {
    initSearchBar();
});

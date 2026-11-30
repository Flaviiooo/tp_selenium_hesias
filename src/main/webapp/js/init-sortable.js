
function initSortable() {
    const sortableItems = document.querySelectorAll('[data-my-sortable]');
    for (const sortableItem of sortableItems) {
        if (window
            .location
            .search
            .includes(sortableItem.getAttribute('data-my-sortable'))
        ) {
            sortableItem.classList.toggle('invisible');
        }
    }
}

function initSortableSelect() {
    const selects = document.querySelectorAll('.sortable-select')
    selects.forEach((select) => {
        select.addEventListener('change', () => {
            const selectedOption = select.querySelector('option:checked');
            if (selectedOption) {
                window.location.href = selectedOption.getAttribute('data-filter-url');
            }
        });
        // Comparaison exacte du query param (évite que "pegi-1" corresponde à "pegi-18")
        const params = new URLSearchParams(window.location.search);
        const options = select.querySelectorAll('option');
        options.forEach((option) => {
            const [name, value] = option.value.split('=');
            if (value !== undefined && params.getAll(name).includes(value)) {
                option.setAttribute('selected', 'selected');
            }
        });
    });
}

window.addEventListener('load', () => {
   initSortable();
   initSortableSelect();
});
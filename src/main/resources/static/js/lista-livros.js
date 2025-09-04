const carousel = document.getElementById('bookCarousel');
const initialCarouselHTML = carousel.innerHTML;

const resultsDiv = document.getElementById('results');
const searchInput = document.getElementById('search');

function createCardHtml(livro) {
    const capaHtml = livro.capaUrl
        ? `<img src="${livro.capaUrl}" alt="Capa"/>`
        : `<div class="no-cover">Sem capa</div>`;
    return `
        <div class="book-card" data-id="${livro.id}">
            <div class="cover">${capaHtml}</div>
            <div class="book-title">${escapeHtml(livro.nome || '')}</div>
            <div class="book-author">${escapeHtml(livro.autor || '')}</div>
            <div class="card-footer">
                <span class="meta">${livro.anoPublicacao || ''}</span>
                <a href="#" class="detalhes-btn">Detalhes</a>
            </div>
        </div>
    `;
}

function createSuggestionItem(livro) {
    const img = livro.capaUrl
        ? `<img src="${livro.capaUrl}" alt="Capa" />`
        : `<div style="width:40px;height:56px;background:#eee;border-radius:4px;"></div>`;
    return `<div class="result-item" data-id="${livro.id}">${img}<div>${escapeHtml(livro.nome || '')}</div></div>`;
}

function doSearch(query) {
    fetch('/livros/search?nome=' + encodeURIComponent(query))
        .then(response => {
            if (!response.ok) throw new Error('Erro na busca');
            return response.json();
        })
        .then(data => {
            // suggestions
            if (data.length > 0) {
                resultsDiv.style.display = 'block';
                resultsDiv.innerHTML = '';
                data.forEach(l => resultsDiv.insertAdjacentHTML('beforeend', createSuggestionItem(l)));
            } else {
                resultsDiv.style.display = 'none';
                resultsDiv.innerHTML = '';
            }

            // atualizar carousel
            carousel.innerHTML = '';
            if (data.length === 0) {
                carousel.innerHTML = initialCarouselHTML;
            } else {
                data.forEach(livro => carousel.insertAdjacentHTML('beforeend', createCardHtml(livro)));
            }
        })
        .catch(err => {
            console.error(err);
            resultsDiv.style.display = 'none';
            resultsDiv.innerHTML = '';
        });
}

let debounceTimer = null;
searchInput.addEventListener('keyup', function () {
    const q = this.value.trim();
    clearTimeout(debounceTimer);
    debounceTimer = setTimeout(() => {
        if (q.length > 0) {
            doSearch(q);
        } else {
            resultsDiv.style.display = 'none';
            resultsDiv.innerHTML = '';
            carousel.innerHTML = initialCarouselHTML;
        }
    }, 220);
});

document.addEventListener('click', function (ev) {
    if (!ev.target.closest('#results') && !ev.target.closest('#search')) {
        resultsDiv.style.display = 'none';
    }
});

resultsDiv.addEventListener('click', function (ev) {
    const item = ev.target.closest('.result-item');
    if (!item) return;
    searchInput.value = item.textContent.trim();
    doSearch(searchInput.value);
    resultsDiv.style.display = 'none';
});

function escapeHtml(str) {
    if (!str) return '';
    return str.replace(/[&<>"']/g, function (m) {
        return {'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[m];
    });
}

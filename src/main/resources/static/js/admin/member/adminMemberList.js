document.addEventListener('DOMContentLoaded', initEventListeners);

let sortParam = 'registeredAt,desc';
let pageParam = 0;
let sizeParam = 30;

// 최초 테이블 데이터는 SSR로 그리고, 이후엔 Ajax로 갱신

function initEventListeners() {
    bindSearchForm();
    bindResetButton();
    bindSortButtons();
    bindPagingButtons();
    bindMemberDetail();
    bindSizePerPage();
    // 필요한 추가 이벤트는 여기서 계속 연결!
}

function bindMemberDetail() {
    document.getElementById('member-tbody').addEventListener('click', function(e) {
        let tr = e.target.closest('tr[data-member-id]');
        if(tr) {
            const memberId = tr.getAttribute('data-member-id');
            window.location.href = '/admin/member-detail/' + encodeURIComponent(memberId);
        }
    });
}

function bindSizePerPage() {
    document.getElementById('pageSizeSelect').addEventListener('change', function(e) {
        sizeParam = Number(e.target.value);
        pageParam = 0; // 갯수 바꾸면 첫 페이지로 이동
        fetchTable();
    });
}

// 검색폼 제출 이벤트
function bindSearchForm() {
    const form = document.getElementById('searchForm');
    if (form) {
        form.addEventListener('submit', function (e) {
            e.preventDefault();
            pageParam = 0;
            fetchTable();
        });
    }
}

// 초기화 버튼
function bindResetButton() {
    const btn = document.getElementById('resetBtn');
    if (btn) {
        btn.addEventListener('click', function () {
            document.getElementById('searchForm').reset();
            sortParam = 'registeredAt,desc';
            pageParam = 0;
            fetchTable();
        });
    }
}

// 정렬 버튼 이벤트
function bindSortButtons() {
    document.querySelectorAll('.sort-button').forEach(btn => {
        btn.addEventListener('click', function (e) {
            e.preventDefault();
            const sortValue = btn.getAttribute('data-sort');
            if (sortValue) {
                sortParam = sortValue;
                pageParam = 0;
                fetchTable();
            }
        });
    });
}

// 페이징 버튼(SSR로 그려진 버튼 + JS로 동적으로 생성된 버튼 모두 지원)
function bindPagingButtons() {
    document.getElementById('paging').addEventListener('click', function(e) {
        if (e.target.tagName === 'BUTTON' && e.target.hasAttribute('data-page')) {
            const nextPage = Number(e.target.getAttribute('data-page'));
            if (!isNaN(nextPage)) {
                pageParam = nextPage;
                fetchTable();
            }
        }
    });
}

// Ajax로 테이블/페이징 갱신
function fetchTable() {
    // 폼 값
    const form = document.getElementById('searchForm');
    const formData = new FormData(form);
    let params = new URLSearchParams(formData);
    params.append('sort', sortParam);
    params.append('page', pageParam);
    params.append('size', sizeParam);

    fetch('/api/admin/member/list?' + params)
        .then(res => res.json())
        .then(data => {
            renderTable(data.data.content);
            renderPaging(data.data);
        });
}

// 테이블 렌더
function renderTable(members) {
    const tbody = document.getElementById('member-tbody');
    tbody.innerHTML = '';
    if (members && members.length > 0) {
        members.forEach(member => {
            const tr = document.createElement('tr');
            tr.setAttribute('data-member-id', member.id);
            tr.innerHTML = `
                <td>${member.username || ''}</td>
                <td>${member.name || ''}</td>
                <td>${member.email || ''}</td>
                <td>${member.memberStatus || ''}</td>
                <td>${member.grade || ''}</td>
                <td>${member.registeredAt || ''}</td>
            `;
            tbody.appendChild(tr);
        });
    } else {
        const tr = document.createElement('tr');
        tr.innerHTML = `<td colspan="6" style="text-align:center;">데이터가 없습니다.</td>`;
        tbody.appendChild(tr);
    }
}

// 페이징 렌더
function renderPaging(pageData) {
    const paging = document.getElementById('paging');
    paging.innerHTML = '';
    const totalPages = pageData.totalPages;
    const nowPage = pageData.pageNumber;

    if (totalPages <= 1) return;

    for (let i = 0; i < totalPages; i++) {
        const btn = document.createElement('button');
        btn.type = "button";
        btn.textContent = i + 1;
        btn.setAttribute('data-page', i);
        if (i === nowPage) btn.disabled = true;
        paging.appendChild(btn);
    }
}

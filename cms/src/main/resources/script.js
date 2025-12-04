const API_URL = 'https://scaling-space-system-rqvvxgxpqvvhxg59-8080.app.github.dev';
const messageDiv = document.getElementById('message');
const tableBody = document.getElementById('tableBody');

// Завантажити дані при старті
loadMaterials();

function showMessage(text, type) {
    messageDiv.textContent = text;
    messageDiv.className = `message ${type} show`;
    setTimeout(() => {
        messageDiv.className = 'message';
    }, 3000);
}

async function loadMaterials() {
    try {
        const response = await fetch(`${API_URL}/api/materials`, {
            method: 'GET',
            mode: 'cors'
        });

        if (response.ok) {
            const materials = await response.json();
            updateTable(materials);
        } else {
            const errorText = await response.text();
            showMessage('Помилка завантаження даних: ' + errorText, 'error');
            tableBody.innerHTML = '<tr><td colspan="5" class="empty-state">Помилка: ' + errorText + '</td></tr>';
        }
    } catch (error) {
        showMessage('Помилка з\'єднання з сервером', 'error');
        tableBody.innerHTML = '<tr><td colspan="5" class="empty-state">Помилка з\'єднання з сервером: ' + error.message + '</td></tr>';
    }
}

function updateTable(materials) {
    if (materials.length === 0) {
        tableBody.innerHTML = '<tr><td colspan="5" class="empty-state">Немає матеріалів</td></tr>';
        return;
    }

    tableBody.innerHTML = materials.map((item, index) => `
        <tr>
            <td>${index + 1}</td>
            <td>${item.nazva || 'Без назви'}</td>
            <td>${item.avtor || 'Невідомо'}</td>
            <td><span class="status">${item.status || 'Чорновик'}</span></td>
            <td>${item.dataPublikacii || 'Не опублік.'}</td>
        </tr>
    `).join('');
}

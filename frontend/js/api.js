const API_BASE = "https://your-koyeb-app.koyeb.app";

function getToken() {
    return localStorage.getItem("fc_token");
}

async function apiFetch(path, options = {}) {
    const token = getToken();
    const headers = new Headers(options.headers || {});

    if (token) {
        headers.set("Authorization", `Bearer ${token}`);
    }

    if (options.body && !headers.has("Content-Type")) {
        headers.set("Content-Type", "application/json");
    }

    const response = await fetch(`${API_BASE}${path}`, {
        ...options,
        headers
    });

    if (response.status === 401) {
        localStorage.removeItem("fc_token");
        window.location.href = "index.html";
        return null;
    }

    if (!response.ok) {
        const message = await response.text();
        throw new Error(message || `Erro na requisicao: ${response.status}`);
    }

    return response;
}

export { API_BASE, apiFetch, getToken };

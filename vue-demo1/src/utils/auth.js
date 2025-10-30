const TOKEN_KEY = 'hr_token'

export function setAuthHeader(token) {
    localStorage.setItem(TOKEN_KEY, token)
}

export function getAuthHeader() {
    return localStorage.getItem(TOKEN_KEY)
}

export function removeAuthHeader() {
    localStorage.removeItem(TOKEN_KEY)
}
function toutEffacer() {
    const q = document.getElementById('formChat:question');
    const r = document.getElementById('formChat:reponse');
    if (q) q.value = '';
    if (r) r.value = '';
}

function copyToClipboard(idElement) {
    const element = document.getElementById(idElement);
    if (element) {
        navigator.clipboard.writeText(element.value);
    }
}

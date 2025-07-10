document.addEventListener('DOMContentLoaded', () => {
    const errorMsg = document.body.dataset.error;
    if (errorMsg) {
        alert(errorMsg);
    }
});
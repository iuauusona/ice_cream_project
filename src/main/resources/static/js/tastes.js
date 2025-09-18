document.addEventListener("DOMContentLoaded", function () {
    // Таймер и редирект
    let countdown = 60;
    const timerElement = document.getElementById('timer');
    const interval = setInterval(() => {
        countdown--;
        timerElement.textContent = countdown;
        if (countdown === 0) {
            clearInterval(interval);
            window.location.href = '/index'; // или 'index.html' если это файл
        }
    }, 1000);

    // Форма при клике на карточку
    window.submitForm = function(element) {
        const form = element.querySelector("form");
        form.submit();
    };

    // Сетка для карточек
    let container = document.querySelector(".products_container");
    let products = document.querySelectorAll(".product");
    let count = products.length;

    container.innerHTML = "";
    products.forEach(product => container.appendChild(product));

    let cols, rows;
    if (count === 1) {
        cols = 1; rows = 1;
    } else if (count <= 3) {
        cols = count; rows = 1;
    } else if (count === 4) {
        cols = 2; rows = 2;
    } else if (count <= 6) {
        cols = 3; rows = 2;
    } else if (count <= 8) {
        cols = 4; rows = 2;
    } else if (count <= 10) {
        cols = 5; rows = 2;
    } else {
        cols = Math.ceil(Math.sqrt(count));
        rows = Math.ceil(count / cols);
    }

    container.style.display = "grid";
    container.style.gridTemplateColumns = `repeat(${cols}, 1fr)`;
    container.style.gridTemplateRows = `repeat(${rows}, 1fr)`;
});
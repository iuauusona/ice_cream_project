function submitForm(element) {
    // Находим форму внутри блока category
    const form = element.querySelector("form");
    // Отправляем форму
    form.submit();
}

document.addEventListener("DOMContentLoaded", function() {
    let container = document.querySelector(".category_container");
    let categories = document.querySelectorAll(".category");
    let count = categories.length;

    container.innerHTML = ""; // Очистка контейнера перед заполнением
    categories.forEach(category => container.appendChild(category)); // Перезаполнение

    let cols, rows;
    if (count === 1) {
        cols = 1;
        rows = 1;
    } else if (count <= 3) {
        cols = count;
        rows = 1;
    } else if (count === 4) {
        cols = 2;
        rows = 2;
    } else if (count === 6) {
        cols = 3;
        rows = 2;
    } else if (count === 7) {
        cols = 4; // 4 элемента в первой строке
        rows = 2; // 2 строки
    } else if (count === 8) {
        cols = 4;
        rows = 2;
    } else if (count === 9) {
        cols = 5; // 5 элементов в первой строке
        rows = 2; // 2 строки
    } else if (count === 10) {
        cols = 5;
        rows = 2;
    } else {
        cols = Math.ceil(Math.sqrt(count));
        rows = Math.ceil(count / cols);
    }

    container.style.display = "grid";
    container.style.gridTemplateColumns = `repeat(${cols}, 1fr)`;
    container.style.gridTemplateRows = `repeat(${rows}, 1fr)`;
});
let timeLeft = 60;
const countdownEl = document.getElementById("countdown");
let timer = setInterval(updateCountdown, 1000);

function updateCountdown() {
    timeLeft--;
    countdownEl.textContent = timeLeft;
    if (timeLeft <= 0) {
        window.location.href = "/";
    }
}

function cancelRedirect() {
    clearInterval(timer);
}


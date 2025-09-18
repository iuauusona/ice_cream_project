document.getElementById('productImageInput').addEventListener('change', function(event) {
    const file = event.target.files[0];
    if (file) {
        const reader = new FileReader();
        reader.onload = function(e) {
            document.getElementById('imageProductPreview').src = e.target.result;
        };
        reader.readAsDataURL(file);
    }
});

const photoInput = document.getElementById("photoInput");
const preview = document.getElementById("preview");

photoInput.addEventListener("change", function() {
    const file = photoInput.files[0];
    if (file) {
        preview.src = URL.createObjectURL(file);
        preview.hidden = false;
    }

    const budget = document.getElementById("budget");
    const ideasButton = document.getElementById("ideasBtn");
    const message = document.getElementById("message");

    ideasBtn.addEventListener("click", function() {
        if (!photoInput.files[0]){
            message.textContent = "Please choose a photo first.";
        }else if (budget.value < 100){
            message.textContent = "Enter a budget of atleast 100 rs.";
        }else{
            message.textContent = "Ideas for Rs " + budget.value + "coming soon.";  
        }
    })
});
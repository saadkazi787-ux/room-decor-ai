const photoInput = document.getElementById("photoInput");
const preview = document.getElementById("preview");

photoInput.addEventListener("change", function() {
    const file = photoInput.files[0];
    if (file) {
        preview.src = URL.createObjectURL(file);
        preview.hidden = false;
    }
});
    const budget = document.getElementById("budget");
    const ideasBtn = document.getElementById("ideasBtn");
    const message = document.getElementById("message");

    ideasBtn.addEventListener("click", function() {
        ideasDiv.innerHTML = "";
        if (!photoInput.files[0]){
            message.textContent = "Please choose a photo first.";
        }else if (budget.value < 100){
            message.textContent = "Enter a budget of atleast 100 rs.";
        }else{
            message.textContent = "Sample ideas (estimated prices):";  
            showIdeas(Number(budget.value));
        }
    })

    const sampleIdeas = [
        { name: "Cable clips", price: 99 },
        { name: "Desk Organizer", price: 199 },
        { name: "Study posters", price: 149 },
        { name: "LED Study Lamps", price: 299 }
    ];
    const ideasDiv = document.getElementById("ideas");


     async function showIdeas(limit){
        let list = sampleIdeas;
        const api = location.hostname === "localhost"
    ? "http://localhost:8080"
    : "https://roomify-backend-b5t9.onrender.com";
  try {
    const response = await fetch(api + "/ideas?budget=" + limit);
    list = await response.json();
    console.log("Loaded from Java");
  } catch (error) {
    console.log("Backend not reachable, using sample list");
  }
        ideasDiv.innerHTML = "";
        let total = 0;
        for (const item of list){
            if(total + item.price <= limit){
                total = total + item.price;
                const card = document.createElement("a");
                card.textContent = item.name + " - Rs " + item.price;
                card.href = "https://www.meesho.com/search?q=" + encodeURIComponent(item.name);
                card.target = "_blank";
                card.className = "card";
                ideasDiv.appendChild(card);
            }
        }
    }

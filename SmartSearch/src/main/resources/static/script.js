const productsDiv = document.getElementById("products");
const searchInput = document.getElementById("search");

// load default products on page load
window.onload = () => {
    fetch("/api/products")
        .then(res => res.json())
        .then(showProducts);
};

// live search
searchInput.addEventListener("keyup", () => {
    const q = searchInput.value.trim();

    if (q === "") {
        fetch("/api/products")
            .then(res => res.json())
            .then(showProducts);
    } else {
        fetch("/api/search?q=" + q)
            .then(res => res.json())
            .then(showProducts);
    }
});

function showProducts(list) {
    productsDiv.innerHTML = "";

    if (list.length === 0) {
        productsDiv.innerHTML = "<p>No products found</p>";
        return;
    }

    list.forEach(p => {
        const div = document.createElement("div");
        div.className = "card";
        div.innerHTML = `<b>${p.name}</b>`;
        productsDiv.appendChild(div);
    });
}


let items = [];

const PRODUCTS_URL = "https://fakestoreapi.com/products";

async function getProducts(url) {
    try {
        let response = await fetch(url);
        let data = await response.json();

        items = data;

        displayProducts(items);
        save();

        console.log(data);

    } catch (error) {
        console.log(error);
    }
}

const mainContainer = document.querySelector(".mainContainer");

function displayProducts(products) {
    mainContainer.innerHTML = "";

    products.forEach((product) => {
        const { description, image, price } = product;

        mainContainer.innerHTML += `
        <div class="product">
            <img src="${image}" alt="">
            <p>${description}</p>
            <h4>&#8358; ${price}</h4>
        </div>
        `;
    });
}

function save() {
    localStorage.setItem("items", JSON.stringify(items));
}

function load() {
    const saved = localStorage.getItem("items");

    if (saved) {
        items = JSON.parse(saved);
        displayProducts(items);
    } else {
        getProducts(PRODUCTS_URL);
    }
}

load();

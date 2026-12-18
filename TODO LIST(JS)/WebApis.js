const PRODUCTS_URL = "https://dummyjson.com/products";



// function getProducts(url){
//     fetch(url)
//     .then((response)=>{
//         console.log(response);
//         return response.json()
//     })
//     .then((data) =>{
//         console.log(data);
//     localStorage.setItem("data", data);
// })
//     .catch((error) => {console.log(error)})
// }
// getProducts(PRODUCT_URL);
// console.log("print.....");

// function getName(){
//     console.log("Aderonke");
// }
// getName

async function getProducts(url){
    try{
        let response = await fetch(url);
        let data = await response.json();
        displayProducts(data.products);
        console.log(data.products);
    } catch(error){
        console.log(error);
    }
}

const mainContainer = document.querySelector(".mainContainer");
getProducts(PRODUCTS_URL);

function displayProducts(products){

    products.forEach((product) => {
        const {description, price, images} = product;

        mainContainer.innerHTML +=`
            <div class="product">
                <img src="${images[0]}" alt ="">
                <p>${description}</p>
                <h4>&#8358;${price}</h4>
            </div>

        `;
    });
}
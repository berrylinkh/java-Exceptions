const PRODUCT_URL ="https://dummyjson.com/products";

function getProducts(url){
    fetch(url)
    .then((response)=>{
        console.log(response);
        return response.json()
    })
    .then((data) =>{
        console.log(data);
    localStorage.setItem("data", data);
})
    .catch((error) => {console.log(error)})
}
getProducts(PRODUCT_URL);
console.log("print.....");

function getName(){
    console.log("Aderonke");
}
getName
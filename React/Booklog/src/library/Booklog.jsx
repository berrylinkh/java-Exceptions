


import styles from "./booklog.module.css"
import mockData from "./mockData.js"
import { useState, useEffect } from "react"


const Booklog = () => {

	const [books, setBooks] = useState([]);

	const deleteBook = (id)=>{
		const filteredBooks =books.filter((book)=>((book.id != id)));
		setBooks(filteredBooks);

	}

	const addBook = (title)=>{
		const exists = books.some((book)=> ((book.title!==title)));
		setBooks([...book,{title}])
	}

	useEffect(() => {
		const fetchBooks = async () => {
			try {
				const response = await mockData();
				console.log(response.books)
				setBooks(response.books);
			}catch (error) {
				console.log("Error fetching books:", error);
			}
		}
		fetchBooks();
	}, []);

    return (
        <div className= {styles.wrapper}>
	    <header>
	    	<div className={styles.pageBanner}>
	    		<h1 className={styles.title}> Book Collections</h1>
          <p>Books</p>
          <form className="searchBooks">
            <input type="text" name = "search" placeholder="Search books..." />
          </form>
	    	</div>
	    </header>
	    <div className={styles.booklog}>
	    	<h2 className="title">Books to Read</h2>
	    	<ul>
				{
					books.map(({id,title})=>(
				<li key ={id}>
	    			<span className={styles.name}>{title}</span>
	    			<span onClick={()=>deleteBook(id)}className={styles.delete}> delete</span> 
					<span onClick={() =>addBook(title)} className={styles.add}>add</span>
	    		</li>
					))
				}
	    	</ul>
	    </div>
	    <form className= {styles.addBook}>
			<span onSubmit={()=>addBook(title)} className={styles.add}></span>
		<input className= {styles.bookName} type="text" placeholder="Add a book..." />
	    	<button>Add</button>
	    </form>

    </div>
    )
}

export default Booklog;
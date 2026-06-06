class Library {
 private static int totalBooks = 0;
 private static int totalDVDs = 0;
 private Book[] books = new Book[3]; 
 private DVD[] dvds = new DVD[2]; 

 public void addItem(LibraryItem item) {
     if (item instanceof Book) {
         if (totalBooks < books.length) {
             books[totalBooks++] = (Book) item;
         }
     } else if (item instanceof DVD) {
         if (totalDVDs < dvds.length) {
             dvds[totalDVDs++] = (DVD) item;
         }
     }
 }

 public void listItems() {
     for (Book book : books) {
         if (book != null) System.out.println(book.getItemDetails());
     }
     for (DVD dvd : dvds) {
         if (dvd != null) System.out.println(dvd.getItemDetails());
     }
 }
}
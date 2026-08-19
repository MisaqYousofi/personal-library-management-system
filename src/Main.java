public class Main(){

  public static void main(String[] args){
    Book book1 = new Book("Crime And Punishment", "Fyodor Dostoevsky", "1866", "Novel");
    Book book2 = new Book("Beyond Good And Evil", "Friedrich Nietzsche", "1886", "philosophy");
    Book book3 = new Book("Kafka On The Shore", "Haruki Murakami", "2010", "Novel");

    book3.borrow();
    book1.displayInfo();
    book2.displayInfo();
    book3.displayInfo();
    book3.borrow();
    book3.isAvailable()
    book3.displayInfo();

    
  }
}

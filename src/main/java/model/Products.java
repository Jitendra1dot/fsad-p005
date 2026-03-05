package model;
 import jakarta.persistence.*;
 
 @Entity
 @Table(name ="products")
 public class Products{
	 @Id
	 @Column(name="pid")
	 int pid;
	 
	 
	 @Column(name="name")
	 String name;
	 
	 
	 //@Column maps with database column
	 
	 @Column(name="price")
	 double price;
	 public Products(int pid, String name, double price)
	 {
		 this.pid=pid;
		 this.name=name;
		 this.price=price;
		 
	 }
	 public int getPid() {
		 return pid;
	 }
	 public void setPid(int pid) {
		 this.pid = pid;
	 }
	 public String getName() {
		 return name;
	 }
	 public void setName(String name) {
		 this.name = name;
	 }
	 public double getPrice() {
		 return price;
	 }
	 public void setPrice(double price) {
		 this.price = price;
	 }
 }
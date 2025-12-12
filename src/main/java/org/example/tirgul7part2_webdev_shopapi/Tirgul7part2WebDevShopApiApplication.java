package org.example.tirgul7part2_webdev_shopapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

	// מצורפים צילומי מסך בתיקיית screenshots בmain על איך שאביה התקינה (ועם אפשרויות) את springboot לא מהטרמינל
@SpringBootApplication // מבנה
public class Tirgul7part2WebDevShopApiApplication { // מבנה

	public static void main(String[] args) {
		SpringApplication.run(Tirgul7part2WebDevShopApiApplication.class, args); // מבנה
		System.out.println("hi");
		// נרצה להגדיר את הפורט שלנו (הקלאסי זה 8080) - אח״י יהיה ניתן להשתמש באפליקציה.
		// אין דבר כזה 2 אפליקציות על אותו פורט - אי אפשר. יהיו להן פורטים שונים.
		// מה שצריך לעשות כדי באמת להצליח לקבל בקשות זה קונטרולר. בשביל זה נעשה תיקייה (מחלקה) נפרדת.
	}

}

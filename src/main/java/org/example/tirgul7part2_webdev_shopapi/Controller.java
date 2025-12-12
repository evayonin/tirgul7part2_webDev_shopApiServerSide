package org.example.tirgul7part2_webdev_shopapi;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController     // כדי שהמחלקה הזאת באמת תתפקד כמו רשת צריך לשים את הנוטציה הזאת
public class Controller {
    // עכשיו ניתן ליצור פונקצייה עם נתיבים למערכת שלנו.

    @RequestMapping("/hello") // כדי שיהיה ניתן לגשת לפונקציה מבחוץ עם הנתיב
    public void sayHello() {
        // פה ניצור את המוצרים ונשלח אותם לצד הלקוח.
        // נקשר את זה לדאטה בייס
        // כל טבלה מיוצגת על ידי מחלקה (יישות) - והמחלקה הזאת בעצם תייצג לי כל רשומה בטבלה. אני רוצה טבלת מוצרים לכן ניצור ממחלקה product.
        // כל שדה(עמודה) שיהיה לו טבלה, נייצג אותו במחלקה, כדי שישירות מהטבלה נמיר כל רשומה לproduct ואז נשלח ללקוח מערך של מוצרים.
        // ניצור במקביל ב my sql טבלת מוצר וגם מחלקת מוצר לנהל את הרשומות (האובייקטים).
        // ניצור תיקיית entity שהיא תכלול את כל הטבלאות שיהיו לנו בתכנית (גם בהמשך) - כל יישות.
        // אז בפנים יהיה את המחלקה של product.


        System.out.println("hello");
    }

    // יש פוסטמן שבודק אם הקריאות שלנו נכונות לפני שמגיעים לצד של הלקוח.
}

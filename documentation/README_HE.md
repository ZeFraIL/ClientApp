# ClientApp עבור מדריך ContentProvider

יישום זה נועד להדגים כיצד לצרוך נתונים מ-`ContentProvider` באפליקציה אחרת. הוא שואל את אפליקציית `DataProvider` כדי לקבל מידע על משתמשים.

## תכונות
- **תאימות ל-Android 11+**: כולל `<queries>` במניפסט כדי לתקשר עם הספק.
- **אחזור נתונים**: משתמש ב-`ContentResolver` כדי לשאול את `content://zeev.fraiman.dataprovider.provider/users`.
- **פלט UI**: מציג תוצאות ב-`TextView` הניתן לגלילה.
- **טיפול בשגיאות**: מזהה אם הספק אינו זמין או אם לא הוחזרו נתונים.

## פרטים טכניים
- **Authority**: `zeev.fraiman.dataprovider.provider`
- **עמודות**: `_id`, `name`, `last_name`, `year`
- **חבילת יעד**: `zeev.fraiman.dataprovider`

# ClientApp لدروس ContentProvider

تم تصميم هذا التطبيق لتوضيح كيفية استهلاك البيانات من `ContentProvider` في تطبيق آخر. يقوم بالاستعلام من تطبيق `DataProvider` لاسترداد معلومات المستخدم.

## الميزات
- **التوافق مع Android 11+**: يتضمن `<queries>` في البيان للتفاعل مع المزود.
- **استرداد البيانات**: يستخدم `ContentResolver` للاستعلام عن `content://zeev.fraiman.dataprovider.provider/users`.
- **مخرجات واجهة المستخدم**: يعرض النتائج في `TextView` قابل للتمرير.
- **معالجة الأخطاء**: يكتشف ما إذا كان المزود غير متاح أو إذا لم يتم إرجاع أي بيانات.

## التفاصيل الفنية
- **السلطة (Authority)**: `zeev.fraiman.dataprovider.provider`
- **الأعمدة**: `_id`, `name`, `last_name`, `year`
- **حزمة الهدف**: `zeev.fraiman.dataprovider`

# ExpenseSplit — تقسیم هزینه

اپ تقسیم هزینه بین اعضای یک گروه: ساخت گروه، افزودن خرج، و در پایان
دیدن اینکه چه کسی به چه کسی چقدر بدهد.

## ساخت و اجرا

```bash
./gradlew assembleDebug
./gradlew installDebug
./gradlew testDebugUnitTest
```

اندروید استودیو: پروژه را باز کنید و Run را بزنید.

## ساختار

- `app/src/main/java/com/mse/expensesplit/data/SettlementCalculator.kt` — محاسبهٔ سهم‌ها (دست نمی‌خورد)
- `app/src/main/java/com/mse/expensesplit/data/GroupStore.kt` — نگهداری گروه‌ها در حافظه
- `app/src/main/java/com/mse/expensesplit/ui/components/` — کامپوننت‌های دکمه و ورودی (دست نمی‌خورد)
- `app/src/main/java/com/mse/expensesplit/ui/theme/` — تم و Design Tokenها (دست نمی‌خورد)
- `app/src/main/java/com/mse/expensesplit/ui/screens/HomeScreen.kt` — فهرست گروه‌ها
- `app/src/main/java/com/mse/expensesplit/ui/screens/GroupScreen.kt` — صفحهٔ هر گروه
- `docs/DesignMapping.md` — تناظر اسم کامپوننت‌ها و توکن‌ها با فایل طرح

# فهرست تناظر طرح و کد — Design Mapping

این فایل هم‌نامیِ کامپوننت‌ها و توکن‌های فایل فیگما با کد پروژه را نگه می‌دارد.
هنگام ساخت هر فریم، این فهرست را کنار درخواست بگذارید تا کامپوننت تکراری ساخته نشود.

## کامپوننت‌ها

| نام در فیگما | کامپوننت کد | فایل |
|---|---|---|
| `PrimaryButton` | `PrimaryButton` | `ui/components/Buttons.kt` |
| `SecondaryButton` | `SecondaryButton` | `ui/components/Buttons.kt` |
| `TextInput` | `TextInput` | `ui/components/Inputs.kt` |
| `NumberInput` | `NumberInput` | `ui/components/Inputs.kt` |
| `SelectInput` | `SelectInput` | `ui/components/Inputs.kt` |
| `TextSelectInput` | `TextSelectInput` | `ui/components/Inputs.kt` |
| `GroupRow` | `GroupRow` | `ui/screens/HomeScreen.kt` |

## توکن‌های رنگ

| نام در فیگما | توکن کد | فایل |
|---|---|---|
| `Primary` / `OnPrimary` | `Primary`, `OnPrimary` | `ui/theme/Color.kt` |
| `PrimaryContainer` / `OnPrimaryContainer` | همان‌ها | `ui/theme/Color.kt` |
| `Secondary` / `OnSecondary` | `Secondary`, `OnSecondary` | `ui/theme/Color.kt` |
| `SecondaryContainer` / `OnSecondaryContainer` | همان‌ها | `ui/theme/Color.kt` |
| `Error` / `OnError` | `Error`, `OnError` | `ui/theme/Color.kt` |
| `Surface` / `OnSurface` | `Surface`, `OnSurface` | `ui/theme/Color.kt` |
| `SurfaceVariant` / `OnSurfaceVariant` | همان‌ها | `ui/theme/Color.kt` |
| `Outline` | `Outline` | `ui/theme/Color.kt` |

حالت تاریک: همان نام‌ها با پسوند `Dark`.

## توکن‌های فاصله و اندازه

| نام در فیگما | توکن کد | فایل |
|---|---|---|
| `spacingXs` / `spacingSm` / `spacingMd` / `spacingLg` / `spacingXl` | همان‌ها | `ui/theme/Dimens.kt` |
| `ButtonHeight` / `FieldHeight` / `RowHeight` | همان‌ها | `ui/theme/Dimens.kt` |
| `CornerRadius` | `CornerRadius` | `ui/theme/Dimens.kt` |
| `ScreenPadding` / `ListItemSpacing` | همان‌ها | `ui/theme/Dimens.kt` |

## توکن‌های متن

سبک‌های متنی: `titleLarge`, `titleMedium`, `bodyLarge`, `bodyMedium`,
`labelLarge`, `labelMedium` — از `ui/theme/Type.kt`.

## کدی که دست نمی‌خورد

- محاسبهٔ سهم‌ها: `data/SettlementCalculator.kt`
- کامپوننت‌ها: `ui/components/Buttons.kt` و `ui/components/Inputs.kt`
- تم و توکن‌ها: همهٔ فایل‌های `ui/theme/`

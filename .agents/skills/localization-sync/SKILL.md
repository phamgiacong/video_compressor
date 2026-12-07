---
name: localization-sync
description: >-
  Automatically synchronize and translate every new or updated string resource in
  app/src/main/res/values/strings.xml across all 17 localized values-<lang>/strings.xml files.
  Use whenever adding, renaming, or editing any user-facing text or string resource.
---

# Localization Sync Skill

Whenever you add or modify any user-facing text in this Android project:

1. **No hardcoded UI strings:** Always add the English key to `app/src/main/res/values/strings.xml` and reference it via `stringResource(R.string.<key>)`.
2. **Sync all 17 localized `values-*` files immediately in the same change:**
   - `values-af/strings.xml` (Afrikaans)
   - `values-ar/strings.xml` (Arabic)
   - `values-de/strings.xml` (German)
   - `values-es/strings.xml` (Spanish)
   - `values-fr/strings.xml` (French)
   - `values-ha/strings.xml` (Hausa)
   - `values-hi/strings.xml` (Hindi)
   - `values-in/strings.xml` (Indonesian)
   - `values-it/strings.xml` (Italian)
   - `values-kk/strings.xml` (Kazakh)
   - `values-ko/strings.xml` (Korean)
   - `values-pt/strings.xml` (Portuguese)
   - `values-ru/strings.xml` (Russian)
   - `values-th/strings.xml` (Thai)
   - `values-tr/strings.xml` (Turkish)
   - `values-vi/strings.xml` (Vietnamese)
   - `values-zh/strings.xml` (Chinese)
3. **Preserve XML validity:**
   - Escape apostrophes (`\'`) and ampersands (`&amp;`), and keep placeholders (`%1$s`, `%d`) identical across all languages.
   - If a key is removed or renamed in `values/strings.xml`, remove or rename it in all 17 localized files as well.
4. **Verify:** Run `./gradlew lint test assembleDebug` (or `:app:compileDebugKotlin`) after updating resources.

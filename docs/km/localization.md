[![Logisim-evolution](../img/logisim-evolution-logo.png)](https://github.com/logisim-evolution/logisim-evolution)

---

* [« ត្រឡប់ក្រោយ](developers.md)
* **ការបកប្រែភាសា**
  * [ការធ្វើបច្ចុប្បន្នភាពការបកប្រែដែលមានស្រាប់](#ការធ្វើបច្ចុប្បន្នភាពការបកប្រែដែលមានស្រាប់)
  * [ការបន្ថែមភាសាថ្មី](#ការបន្ថែមភាសាថ្មី)
  * [ការប្រើប្រាស់ trans-tool](#ការប្រើប្រាស់-trans-tool)

---

# ការធ្វើបច្ចុប្បន្នភាពការបកប្រែដែលមានស្រាប់ #

នៅក្នុងថត `src/main/resources/resources/logisim/strings/` អ្នកនឹងឃើញថតសម្រាប់ម៉ូឌុលនីមួយៗ ដែលផ្ទុកឯកសារ `*.properties` សម្រាប់ភាសានីមួយៗ (ឧទាហរណ៍ `km` សម្រាប់ភាសាខ្មែរ, `en` សម្រាប់អង់គ្លេស, `es` សម្រាប់អេស្ប៉ាញ)។

ឯកសារនីមួយៗប្រើទម្រង់ `key = value` ដែល `key` ជាអត្តសញ្ញាណរបស់សារ (មិនត្រូវកែប្រែឡើយ) និង `value` ជាអត្ថបទបកប្រែ។ បន្ទាត់ដែលចាប់ផ្តើមដោយ `#` គឺជាមតិយោបល់។ បន្ទាត់ដូចជា `# ==> key = English text` បង្ហាញថាសោនោះមិនទាន់ត្រូវបានបកប្រែទេ។ ពេលអ្នកបកប្រែរួច សូមលុប `# ==>` ចេញ។

# ការបន្ថែមភាសាថ្មី #

ដើម្បីបន្ថែមភាសាថ្មី អ្នកត្រូវបង្កើតឯកសារ `*_lang.properties` សម្រាប់ភាសារបស់អ្នក និងបន្ថែមកូដភាសាទៅក្នុង `src/main/resources/resources/logisim/settings.properties` (ភាសាខ្មែរ `km` ត្រូវបានបន្ថែមរួចរាល់ហើយ)។

---

# ការប្រើប្រាស់ trans-tool #

![Trans-tool logo](https://raw.githubusercontent.com/MarcinOrlowski/trans-tool/master/artwork/trans-tool-logo.png)

ការណែនាំរហ័សអំពីរបៀបប្រើ [trans-tool](https://github.com/MarcinOrlowski/trans-tool) ដើម្បីផ្ទៀងផ្ទាត់ការបកប្រែ Logisim។

## ការដំឡើង ##

* `trans-tool` ត្រូវការ Python 3.6+។
* បង្កើត virtual environment និងដំឡើង៖

```bash
python -m venv venv
source venv/bin/activate
pip install trans-tool
```

បង្កើតស្គ្រីប `scan.sh` ដើម្បីស្កេនឯកសារ `.properties` ទាំងអស់៖

```bash
#!/bin/bash
LANG="km"
FILES=$(find src/* -name "*.properties" | grep -E '*/[a-zA-Z]+.properties$' | grep "src/main/resources/resources/logisim/strings/")
for f in $FILES; do
    trans-tool -l "${LANG}" -b "${f}"
done
```

ដើម្បីពិនិត្យឯកសារតែមួយ (ឧទាហរណ៍ `soc.properties`)៖

```bash
trans-tool -l km -b src/main/resources/resources/logisim/strings/soc/soc.properties
```

សម្រាប់ព័ត៌មានលម្អិត សូមមើល [ឯកសារ trans-tool](https://github.com/MarcinOrlowski/trans-tool)។

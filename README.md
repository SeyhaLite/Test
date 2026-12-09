# Logisim-evolution (ភាសាខ្មែរ)

កម្មវិធីសម្រាប់រចនា និងសាកល្បងសៀគ្វីតក្កវិទ្យាឌីជីថល ដោយមានចំណុចប្រទាក់ និងមគ្គុទ្ទេសក៍ជាភាសាខ្មែរ។

## លក្ខណៈពិសេស

- ចំណុចប្រទាក់កម្មវិធីជាភាសាខ្មែរ។
- មានពុម្ពអក្សរ `Noto Sans Khmer` និង `Noto Serif Khmer` ភ្ជាប់មកជាមួយ។
- អាចប្ដូរពុម្ពអក្សរខ្មែរនៅក្នុង `Preferences`។
- មានមគ្គុទ្ទេសក៍ជំនួយ (`Help)) ជាភាសាខ្មែរ។
- គាំទ្រការរចនា និងក្លែងធ្វើសៀគ្វីឌីជីថល ព្រមទាំងមុខងាររបស់ Logisim-evolution ដើម។

## ទាញយក និងដំឡើង

ទាញយកកំណែដែលបាន Build ពីផ្ទាំង **Actions** ឬពី **Releases** នៅក្នុង GitHub repository នេះ។

- **Windows installer:** ទាញយកឯកសារ `.msi` ហើយបើកវាដើម្បីដំឡើង។
- **Windows portable:** ទាញយក `portable .zip` ពន្លាវា រួចបើក `logisim-evolution.exe` នៅក្នុងថតកម្មវិធី។ កុំផ្លាស់ទីឯកសារ EXE ចេញពីថតនេះ។
- **Linux Debian/Ubuntu:** ប្រើឯកសារ `.deb`។
- **Linux Fedora/RHEL:** ប្រើឯកសារ `.rpm`។
- **JAR:** ប្រើឯកសារ `*-all.jar` លើប្រព័ន្ធដែលមាន Java 21 ឬថ្មីជាងនេះ។

ឯកសារ `.exe` ដែលបង្កើតដោយ Build គឺជា launcher របស់ portable app-image មិនមែនជា installer ដាច់ដោយឡែកទេ។ សម្រាប់ការដំឡើងលើ Windows សូមប្រើ `.msi`។

### របៀបបង្កើតកញ្ចប់តាម GitHub Actions

1. ចូលទៅផ្ទាំង **Actions**។
2. ជ្រើសរើស **Build Khmer Release**។
3. ចុច **Run workflow**។
4. បន្ទាប់ពី job ទាំងអស់ជោគជ័យ ទាញយកកញ្ចប់ពីផ្នែក **Artifacts** របស់ workflow run។

នៅពេល Push tag ដែលមានទម្រង់ `v*` ឧទាហរណ៍ `v3.9.0` workflow នឹង Build កញ្ចប់ ហើយភ្ជាប់វាទៅ GitHub Release ដោយស្វ័យប្រវត្តិ។

## Build ពី Source Code

ត្រូវមាន JDK 21 ឬថ្មីជាងនេះ និង Git។

ដំណើរការកម្មវិធី៖

```bash
./gradlew run
```

បង្កើត JAR៖

```bash
./gradlew shadowJar
```

លើ Windows ត្រូវមាន WiX Toolset 3.x ក្នុង `PATH` ដើម្បីបង្កើត MSI៖

```powershell
.\gradlew.bat shadowJar createMsi
```

បង្កើត Windows EXE app-image និង portable ZIP៖

```powershell
.\gradlew.bat createExe createWindowsPortableZip
```

ដំណើរការតេស្ត៖

```bash
./gradlew clean genFiles generateHelpSets test
```

## អាជ្ញាប័ណ្ណ និងប្រភពដើម

កំណែនេះប្រើអាជ្ញាប័ណ្ណ **GNU General Public License v3.0 (GPL-3.0)**។ សូមមើល [LICENSE.md](LICENSE.md)។

កម្មវិធីនេះផ្អែកលើគម្រោងដើម [Logisim-evolution](https://github.com/logisim-evolution/logisim-evolution)។ សូមមើល [បញ្ជីអ្នករួមចំណែក](docs/km/credits.md) សម្រាប់ការទទួលស្គាល់ស្នាដៃដើម។

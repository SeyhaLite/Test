[![Logisim-evolution](docs/img/logisim-evolution-logo.png)](https://github.com/logisim-evolution/logisim-evolution)

---

# Logisim-evolution (ភាសាខ្មែរ) #

* **តារាងមាតិកា**
  * [លក្ខណៈពិសេស](#លក្ខណៈពិសេស)
  * [តម្រូវការប្រព័ន្ធ](#តម្រូវការប្រព័ន្ធ)
  * [ការដោះស្រាយបញ្ហា](#ការដោះស្រាយបញ្ហា)
  * **[ទាញយក](#ទាញយក)**
    * [កម្មវិធីគ្រប់គ្រងកញ្ចប់ (Package Manager)](#កម្មវិធីគ្រប់គ្រងកញ្ចប់-package-manager)
    * [កំណែសាកល្បងប្រចាំថ្ងៃ (Nightly builds)](#កំណែសាកល្បងប្រចាំថ្ងៃ-nightly-builds)
  * [រូបភាពនៃ Logisim-evolution](docs/km/pics.md)
  * [ព័ត៌មានបន្ថែម](docs/km/docs.md)
  * [របាយការណ៍កំហុស និងសំណើមុខងារ](https://github.com/logisim-evolution/logisim-evolution/issues)
  * [សម្រាប់អ្នកអភិវឌ្ឍន៍](docs/km/developers.md)
  * [របៀបចូលរួមចំណែក](docs/km/developers.md#របៀបចូលរួមចំណែក)
  * [អ្នករួមចំណែក (Credits)](docs/km/credits.md)

---

## លក្ខណៈពិសេស ##

`Logisim-evolution` គឺជាកម្មវិធីអប់រំសម្រាប់រចនា និងក្លែងធ្វើ (simulate) សៀគ្វីតក្កវិទ្យាឌីជីថល។
`Logisim-evolution` គឺ [ឥតគិតថ្លៃ](#អាជ្ញាប័ណ្ណ), [ប្រភពបើកចំហ](https://github.com/logisim-evolution) និង [ដំណើរការលើប្រព័ន្ធប្រតិបត្តិការច្រើន](#តម្រូវការប្រព័ន្ធ)។

ចំណុចសំខាន់ៗនៃគម្រោង៖

* កម្មវិធីរចនាសៀគ្វីងាយស្រួលប្រើ,
* ការក្លែងធ្វើសៀគ្វីតក្កវិទ្យា,
* ក្រាហ្វពេលវេលា (Chronogram) សម្រាប់មើលការប្រែប្រួលសញ្ញាក្នុងសៀគ្វី,
* ការរួមបញ្ចូលជាមួយបន្ទះអេឡិចត្រូនិកពិត (អាចសាកល្បងសៀគ្វីលើហាតវែរពិត),
* សមាសភាគ VHDL (អាចកំណត់ឥរិយាបថសមាសភាគជាភាសា VHDL),
* កុងសូល TCL/TK (អន្តរកម្មរវាងសៀគ្វី និងអ្នកប្រើប្រាស់),
* បណ្ណាល័យសមាសភាគដ៏ធំ (LED, TTL, កុងតាក់, SoC),
* អនុញ្ញាតឱ្យផ្ទុកបណ្ណាល័យផ្ទាល់ខ្លួន [នៅពេលចាប់ផ្តើមកម្មវិធី](docs/km/automatic_library_import.md),
* គាំទ្រ [ភាសាច្រើន](docs/km/docs.md#ការបកប្រែភាសា) រួមទាំងភាសាខ្មែរ និងពុម្ពអក្សរខ្មែរ (`Noto Sans Khmer`, `Noto Serif Khmer`),
* និងមុខងារជាច្រើនទៀត!

ការចាប់ផ្តើម (មិនចាំបាច់មានបទពិសោធន៍ជាមុន)៖

ជំហានបង្កើតសៀគ្វីដំបូង៖

| ជំហាន | អ្វីដែលអ្នកត្រូវធ្វើ | ហេតុអ្វីបានជាវាសំខាន់ |
| --- | --- | --- |
| 1 | `ឯកសារ → ថ្មី` (`File → New`) | ចាប់ផ្តើមគម្រោងថ្មីស្អាត |
| 2 | ដាក់សមាសភាគ `ច្រកចូល (Input)` ចំនួនពីរ និងទ្វារ `AND` មួយ | បង្កើតអនុគមន៍តក្កវិទ្យាសាមញ្ញ |
| 3 | បន្ថែម `ឧបករណ៍ស្ទង់ (Probe)` ឬ `LED` ជាច្រកចេញ | បង្ហាញលទ្ធផលឱ្យមើលឃើញ |
| 4 | ប្រើឧបករណ៍តភ្ជាប់ខ្សែ ដើម្បីភ្ជាប់ ច្រកចូល → ទ្វារ → ច្រកចេញ | បង្កើតផ្លូវសៀគ្វី |
| 5 | បិទ/បើកតម្លៃច្រកចូល | សង្កេតមើលឥទ្ធិពលតក្កវិទ្យាលើច្រកចេញ |
| 6 | រក្សាទុកគម្រោង | រក្សាទុកការងារសម្រាប់ប្រើពេលក្រោយ |

គំនិតសំខាន់ៗជាភាសាសាមញ្ញ៖

| គោលគំនិត | អត្ថន័យក្នុងការអនុវត្ត |
| --- | --- |
| សមាសភាគ (Component) | ដុំសំណង់ដែលអ្នកដាក់លើផ្ទាំងគូរ |
| ខ្សែភ្លើង (Wire) | ផ្លូវដែលដឹកជញ្ជូនតម្លៃ 0 ឬ 1 រវាងសមាសភាគ |
| សញ្ញា (Signal) | តម្លៃ 0/1 ដែលធ្វើដំណើរលើខ្សែ |
| សៀគ្វីរង (Subcircuit) | ក្រុមសមាសភាគដែលអ្នកកំណត់ដើម្បីប្រើឡើងវិញ |
| បណ្ណាល័យ (Library) | បណ្តុំនៃសមាសភាគដែលអ្នកអាចបន្ថែមទៅក្នុងគម្រោង |

ប្រសិនបើអ្នកជួបបញ្ហា៖

* ចុចលើសមាសភាគ ហើយអានផ្ទាំងលក្ខណៈសម្បត្តិរបស់វា។
* ប្រើ `កែសម្រួល → មិនធ្វើវិញ` (`Edit → Undo`) ដើម្បីត្រឡប់ថយក្រោយដោយសុវត្ថិភាព។
* ពិនិត្យមើលរូបភាពអេក្រង់ និងតំណឯកសារខាងក្រោមសម្រាប់ឧទាហរណ៍។

[![Logisim-evolution](docs/img/logisim-evolution-01-small.png)](docs/km/pics.md)
[![Logisim-evolution](docs/img/logisim-evolution-02-small.png)](docs/km/pics.md)
[![Logisim-evolution](docs/img/logisim-evolution-03-small.png)](docs/km/pics.md)

វិចិត្រសាលរូបភាព៖ រូបភាពតូចៗទាំងបីខាងលើភ្ជាប់ទៅរូបភាពអេក្រង់ទំហំពេញក្នុង `docs/km/pics.md`។

---

## តម្រូវការប្រព័ន្ធ ##

`Logisim-evolution` គឺជាកម្មវិធី Java ដូច្នេះវាអាចដំណើរការលើប្រព័ន្ធប្រតិបត្តិការណាមួយដែលគាំទ្រ Java Runtime Environment។
វាត្រូវការ [Java 21 (ឬថ្មីជាងនេះ)](https://adoptium.net/temurin/releases/)។

កំណត់ចំណាំអំពីភាពងាយស្រួលប្រើប្រាស់ (Accessibility)៖

* ប្រសិនបើអ្នកប្រើកម្មវិធីអានអេក្រង់ ទំព័រ `docs/` គឺជាឯកសារ Markdown សាមញ្ញ ដែលអាចអានតាមលំដាប់បានយ៉ាងល្អ។
* ប្រសិនបើអ្នកចង់បានអក្សរធំ ឬកម្រិតពណ៌ច្បាស់ជាងមុន សូមប្រើការកំណត់ការបង្ហាញរបស់ប្រព័ន្ធប្រតិបត្តិការ ឬជម្រើស Java accessibility។
* ការរុករកដោយក្តារចុចត្រូវបានគាំទ្រទូទាំងកម្មវិធី សូមមើលជំនួយក្នុងកម្មវិធីសម្រាប់ផ្លូវកាត់។
* អ្នកអាចផ្លាស់ប្តូរពុម្ពអក្សរខ្មែររបស់កម្មវិធីនៅក្នុង `ការកំណត់ → បង្អួច → ពុម្ពអក្សរកម្មវិធី` (`Preferences → Window → Application font`)។

---

## ការដោះស្រាយបញ្ហា ##

### បង្អួចទទេលើ Linux ###

ជាមួយកម្មវិធីគ្រប់គ្រងបង្អួច non-reparenting មួយចំនួន បង្អួច Logisim-evolution អាចបង្ហាញពណ៌ទទេ ទោះបីជាប៊ូតុងបញ្ជានៅតែឆ្លើយតបក៏ដោយ។ សូមសាកល្បងដំណើរការ JAR ដោយប្រើអថេរបរិស្ថានខាងក្រោម៖

```bash
env _JAVA_AWT_WM_NONREPARENTING=1 java -jar logisim-evolution-<version>-all.jar
```

សូមមើល [issue #1235](https://github.com/logisim-evolution/logisim-evolution/issues/1235) សម្រាប់ព័ត៌មានបន្ថែម។

---

## ទាញយក ##

`Logisim-evolution` មានសម្រាប់ [ទាញយកជាកញ្ចប់ដំឡើងស្រាប់](https://github.com/logisim-evolution/logisim-evolution/releases) សម្រាប់ Windows, macOS និង Linux ឬជា [កូដប្រភព](https://github.com/logisim-evolution) ដែលអ្នកអាច [បង្កើតដោយខ្លួនឯង](docs/km/developers.md)។

កញ្ចប់ដំឡើងខាងក្រោមរួមបញ្ចូល Java runtime ស្រាប់ ហើយមិនចាំបាច់ដំឡើង Java ដាច់ដោយឡែកទេ៖

* `logisim-evolution_<version>-1_amd64.deb`: កញ្ចប់ Debian (ប្រើបានសម្រាប់ Ubuntu និងប្រព័ន្ធដេរីវេ)
* `logisim-evolution-<version>-1.x86_64.rpm`: កញ្ចប់សម្រាប់ Fedora/Redhat/CentOS/SuSE Linux
* `logisim-evolution-<version>_amd64.snap`: កញ្ចប់ [Snap](https://snapcraft.io/docs) សម្រាប់ Linux
* `logisim-evolution-<version>-aarch64.msi`: កម្មវិធីដំឡើងសម្រាប់ Windows (Arm)
* `logisim-evolution-<version>-amd64.msi`: កម្មវិធីដំឡើងសម្រាប់ Windows (Intel/AMD)
* `logisim-evolution-<version>-aarch64.dmg`: កញ្ចប់ macOS សម្រាប់ Apple Silicon
* `logisim-evolution-<version>-x86_64.dmg`: កញ្ចប់ macOS សម្រាប់ Intel

ឯកសារ Java JAR [`logisim-evolution-<version>-all.jar`](https://github.com/logisim-evolution/logisim-evolution/releases) ក៏មានផងដែរ សម្រាប់ដំណើរការលើប្រព័ន្ធណាមួយដែលមាន Java។

**ចំណាំសម្រាប់អ្នកប្រើ macOS**៖
`Logisim-evolution.app` មិនទាន់មានហត្ថលេខាឌីជីថលពី Apple ទេ។ នៅពេលបើកលើកដំបូង សូមចុចកណ្តុរស្តាំលើកម្មវិធី រួចជ្រើស `Open` (ឬកំណត់ក្នុង `System Preferences -> Security & Privacy`)។

### កម្មវិធីគ្រប់គ្រងកញ្ចប់ (Package Manager) ###

| កម្មវិធីគ្រប់គ្រងកញ្ចប់ | ពាក្យបញ្ជា | កំណែបច្ចុប្បន្ន |
| --------------- | ------- | ----------------- |
| [Snap](https://snapcraft.io/logisim-evolution) | `snap install logisim-evolution` | ![Snapcraft Version](https://img.shields.io/snapcraft/v/logisim-evolution/latest/stable) |
| [Flathub](https://flathub.org/apps/details/com.github.reds.LogisimEvolution) | `flatpak install flathub com.github.reds.LogisimEvolution` | ![Flathub Version](https://img.shields.io/flathub/v/com.github.reds.LogisimEvolution) |
| [Homebrew](https://formulae.brew.sh/cask/logisim-evolution) | `brew install --cask logisim-evolution` | ![Homebrew Cask Version](https://img.shields.io/homebrew/cask/v/logisim-evolution) |
| [MacPorts](https://ports.macports.org/port/logisim-evolution/details/) | `port install logisim-evolution` | ![MacPorts Port Version](https://img.shields.io/macports/v/logisim-evolution) |
| [Chocolatey](https://community.chocolatey.org/packages/logisim-evolution) | `choco install logisim-evolution` | ![Chocolatey Version](https://img.shields.io/chocolatey/v/Logisim-evolution) |
| [winget](https://winget.run/pkg/logisim-evolution/logisim-evolution) | `winget install -e --id logisim-evolution.logisim-evolution` | ![WinGet Package Version](https://img.shields.io/winget/v/logisim-evolution.logisim-evolution) |

### កំណែសាកល្បងប្រចាំថ្ងៃ (Nightly builds) ###

អ្នកអាចទាញយកកំណែសាកល្បងថ្មីៗពី [ទំព័រ nightly workflow](https://github.com/logisim-evolution/logisim-evolution/actions/workflows/nightly.yml)។ កំណែទាំងនេះអាចមិនទាន់មានស្ថិរភាពពេញលេញទេ។

---

## អាជ្ញាប័ណ្ណ ##

* `Logisim-evolution` រក្សាសិទ្ធិ ©2001-2026 ដោយ [អ្នកអភិវឌ្ឍន៍ Logisim-evolution](docs/km/credits.md)។
* នេះជាកម្មវិធីឥតគិតថ្លៃក្រោមអាជ្ញាប័ណ្ណ [GNU General Public License v3](https://www.gnu.org/licenses/gpl-3.0.en.html)។

---

## មុខងារថ្មីៗ និងគោលការណ៍គម្រោង

- **ផ្ទាំងស្វាគមន៍ពេលដំឡើងដំបូង (Welcome Wizard)៖** ជ្រើសរើសភាសា ពុម្ពអក្សរ ទំហំអក្សរ និងរចនាបថ Theme ពេលបើកកម្មវិធីលើកដំបូង។
- **ប្តូរពុម្ពអក្សរ ទំហំ និងពណ៌ Accent ភ្លាមៗ៖** អនុវត្តទូទាំងកម្មវិធីភ្លាមៗនៅក្នុង **Preferences → Window**។
- **បើកឯកសារជំនួយរហ័ស៖** ចុចកណ្ដុរស្ដាំលើសមាសភាគ បណ្ណាល័យ ឬ **សៀគ្វី** រួចជ្រើសរើស **«បើកឯកសារជំនួយ»**។
- **សុវត្ថិភាព Offline-First (`NetworkGuard`)៖** បិទអ៊ីនធឺណិតជាលំនាំដើម និងសួរការអនុញ្ញាតជាមុនជានិច្ច។
- **Developer & Translation Studio៖** កែឈ្មោះភាសាផ្ទាល់ បង្កើតកូដភាសាថ្មី នាំចេញឯកសារសម្រាប់ GitHub និងត្រួតពិនិត្យ Memory/Performance។
- **លក្ខខណ្ឌ និងគោលការណ៍៖** សូមអាន [TERMS_AND_POLICY_km.md](TERMS_AND_POLICY_km.md) និង [SECURITY.md](SECURITY.md)។

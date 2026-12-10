[![Logisim-evolution](../img/logisim-evolution-logo.png)](https://github.com/logisim-evolution/logisim-evolution)

---

* [« ត្រឡប់ក្រោយ](developers.md)
* **គុណភាពកូដប្រភព**
  * [រចនាប័ទ្មកូដ](#រចនាប័ទ្មកូដ)
  * [ការពិនិត្យរចនាប័ទ្មកូដជាមួយ IntelliJ IDEA](#ការពិនិត្យរចនាប័ទ្មកូដជាមួយ-intellij-idea)
  * [ការប្រើប្រាស់ Gradle plugin](#ការប្រើប្រាស់-gradle-plugin)
  * [ការប្រើប្រាស់ pre-commit hooks](#ការប្រើប្រាស់-pre-commit-hooks)

---

# រចនាប័ទ្មកូដ #

`Logisim-evolution` ប្រើរចនាប័ទ្មកូដ `Google Java Style` ជាមួយឧបករណ៍វិភាគ `Checkstyle` និងឯកសារកំណត់ `checkstyle-suppressions.xml` នៅក្នុងថតឫសនៃគម្រោង។

---

# ការពិនិត្យរចនាប័ទ្មកូដជាមួយ IntelliJ IDEA #

* ចូលទៅកាន់ `Settings -> Plugins` ហើយដំឡើង [CheckStyle-IDEA plugin](https://plugins.jetbrains.com/plugin/1065-checkstyle-idea)។
* បើក `Tools -> Checkstyle` ហើយជ្រើស `Google Checks` (ឬនាំចូល `google_checks.xml` ជាមួយ `checkstyle-suppressions.xml`)។

---

# ការប្រើប្រាស់ Gradle plugin #

ដំណើរការការពិនិត្យ Checkstyle តាម Gradle៖

```bash
./gradlew checkstyleMain
```

ដើម្បីរំលងការពិនិត្យ Checkstyle ពេល build៖

```bash
./gradlew build -x checkstyleMain -x checkstyleTest
```

---

# ការប្រើប្រាស់ pre-commit hooks #

ដំឡើង [pre-commit](http://pre-commit.com) ដើម្បីពិនិត្យកូដដោយស្វ័យប្រវត្តិមុនពេល commit៖

```bash
pip install pre-commit
cp .pre-commit-config.yaml.dist .pre-commit-config.yaml
pre-commit install
```

ដើម្បីរំលង hooks សម្រាប់ commit មួយ៖

```bash
git commit -a --no-verify
```

ឬរំលង hook ជាក់លាក់៖ `SKIP=checkstyle-jar git commit -a -m "Some changes"`។

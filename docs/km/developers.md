[![Logisim-evolution](../img/logisim-evolution-logo.png)](https://github.com/logisim-evolution/logisim-evolution)

---

# សម្រាប់អ្នកអភិវឌ្ឍន៍ #

* [« ត្រឡប់ក្រោយ](../../README_km.md)
* **ផ្នែកអ្នកអភិវឌ្ឍន៍**
  * [តម្រូវការប្រព័ន្ធ](#តម្រូវការប្រព័ន្ធ)
  * [Gradle](#gradle)
  * [នាំចូលគម្រោងទៅក្នុង IDE](#នាំចូលគម្រោងទៅក្នុង-ide)
  * [ការបង្កើតកម្មវិធីពីកូដប្រភព](#ការបង្កើតកម្មវិធីពីកូដប្រភព)
  * [ការសាកល្បងកូដអភិវឌ្ឍន៍](#ការសាកល្បងកូដអភិវឌ្ឍន៍)
  * [រចនាប័ទ្មកូដ (Code style)](style.md)
  * [ការបកប្រែភាសា](localization.md)
  * [ការបង្កើតសមាសភាគ TTL](implementing_ttl_components.md)
  * [របៀបចូលរួមចំណែក](#របៀបចូលរួមចំណែក)

---

## តម្រូវការប្រព័ន្ធ ##

`Logisim-evolution` ត្រូវបានសរសេរជាភាសា Java 21។ ដើម្បីបង្កើតពីកូដប្រភព អ្នកត្រូវការ JDK (ដូចជា [OpenJDK](https://adoptopenjdk.net/)) កំណែ 21 ឬថ្មីជាងនេះ។

**ចំណាំ៖** សូមប្រាកដថាអថេរបរិស្ថាន `$JAVA_HOME` ចង្អុលទៅកាន់កំណែ JDK ត្រឹមត្រូវ។

## Gradle ##

`Logisim-evolution` ប្រើប្រាស់ប្រព័ន្ធបង្កើត [Gradle](https://gradle.org) ដែលងាយស្រួលនាំចូលទៅក្នុង [Eclipse](https://www.eclipse.org) និង [IntelliJ IDEA](https://www.jetbrains.com/idea/)។

## នាំចូលគម្រោងទៅក្នុង IDE ##

* [របៀបនាំចូលគម្រោង Gradle ទៅក្នុង Eclipse](https://www.eclipse.org/community/eclipse_newsletter/2018/february/buildship.php)
* [របៀបនាំចូលគម្រោង Gradle ទៅក្នុង IntelliJ IDEA](https://www.jetbrains.com/help/idea/gradle.html)

**ចំណាំសម្រាប់អ្នកប្រើ Eclipse៖** មុនពេលនាំចូល សូមដំណើរការកិច្ចការ Gradle `genFiles` ដើម្បីបង្កើតឯកសារ Java ដែលត្រូវការ រួចធ្វើ `Gradle/Refresh Gradle Project`។

## ការបង្កើតកម្មវិធីពីកូដប្រភព ##

ដើម្បីបង្កើត និងដំណើរការ `Logisim-evolution` តាម Gradle នៅលើ Linux ឬ macOS៖

```bash
./gradlew run
```

ឬនៅលើ Windows៖

```bash
gradlew run
```

ដើម្បីបង្កើតឯកសារ JAR (`build/libs/logisim-evolution-<version>-all.jar`)៖

```bash
./gradlew shadowJar
```

ដើម្បីដំណើរការជាមួយ JRE/JDK 21 ឬខ្ពស់ជាងនេះ៖

```bash
java -jar logisim-evolution-<version>-all.jar
```

ដើម្បីបង្កើតកម្មវិធីដំឡើងសម្រាប់ប្រព័ន្ធប្រតិបត្តិការ (រក្សាទុកក្នុង `build/dist`)៖

```bash
./gradlew createAll
```

ដើម្បីមើលកិច្ចការ Gradle ទាំងអស់ សូមដំណើរការ `./gradlew tasks --all`។

## ការសាកល្បងកូដអភិវឌ្ឍន៍ ##

ការអភិវឌ្ឍថ្មីៗទាំងអស់ធ្វើឡើងនៅលើសាខា [`main`](https://github.com/logisim-evolution/logisim-evolution/tree/main)។ ប្រសិនបើអ្នករកឃើញបញ្ហា សូម [បើកសំបុត្រ (issue)](https://github.com/logisim-evolution/logisim-evolution/issues)។

---

## របៀបចូលរួមចំណែក ##

1. បង្កើត *fork* នៃឃ្លាំងកូដ [Logisim-evolution](https://github.com/logisim-evolution/logisim-evolution)។
2. Checkout សាខា `main` រួចបង្កើតសាខាថ្មីសម្រាប់ការកែសម្រួលរបស់អ្នក។
3. កែបញ្ហា បន្ថែមមុខងារ ឬបកប្រែភាសា/ឯកសារ។
4. បង្កើត *Pull Request* ត្រឡប់ទៅកាន់សាខា `main` នៃឃ្លាំងកូដដើម ហើយប្រាកដថាគ្មានជម្លោះកូដ។

[![Logisim-evolution](../img/logisim-evolution-logo.png)](https://github.com/logisim-evolution/logisim-evolution)

---

* [« ត្រឡប់ក្រោយ](developers.md)
* **ការអនុវត្តសមាសភាគ TTL**
  * [មុនពេលសរសេរកូដ](#មុនពេលសរសេរកូដ)
  * [ជ្រើសរើសឧទាហរណ៍បច្ចុប្បន្ន](#ជ្រើសរើសឧទាហរណ៍បច្ចុប្បន្ន)
  * [កំណត់សមាសភាគ](#កំណត់សមាសភាគ)
  * [អនុវត្តការក្លែងធ្វើ និងការគូរ](#អនុវត្តការក្លែងធ្វើ-និងការគូរ)
  * [ចុះបញ្ជី និងសរសេរឯកសារសមាសភាគ](#ចុះបញ្ជី-និងសរសេរឯកសារសមាសភាគ)
  * [ការគាំទ្រ HDL](#ការគាំទ្រ-hdl)
  * [សាកល្បងការអនុវត្ត](#សាកល្បងការអនុវត្ត)
  * [ផ្ទៀងផ្ទាត់ការផ្លាស់ប្តូរ](#ផ្ទៀងផ្ទាត់ការផ្លាស់ប្តូរ)

---

សេចក្តីណែនាំនេះរៀបរាប់អំពីជំហានសម្រាប់បន្ថែមសមាសភាគ TTL ស៊េរី 74 ទៅក្នុង Logisim-evolution។

## មុនពេលសរសេរកូដ ##

* បើក issue និងឯកភាពលើវិសាលភាពនៃសមាសភាគជាមុន។
* បង្កើតសាខាថ្មីពីសាខា [`main`](https://github.com/logisim-evolution/logisim-evolution/tree/main)។
* ជ្រើសរើស datasheet ផ្លូវការពីក្រុមហ៊ុនផលិត ដើម្បីផ្ទៀងផ្ទាត់លំដាប់ជើង (pinout), តារាងពិត (truth table), កម្រិតសកម្ម, គែមនាឡិកា, ការកំណត់ឡើងវិញ និងទីតាំងជើងភ្លើង (VCC/GND)។

## ជ្រើសរើសឧទាហរណ៍បច្ចុប្បន្ន ##

* [`Ttl7400`](../../src/main/java/com/cburch/logisim/std/ttl/Ttl7400.java)៖ ឧទាហរណ៍ទ្វារតក្កវិទ្យាគ្មានស្ថានភាព (stateless)។
* [`Ttl7493`](../../src/main/java/com/cburch/logisim/std/ttl/Ttl7493.java)៖ ឧទាហរណ៍ឧបករណ៍រាប់មានស្ថានភាព និងជើងភ្លើងមិនស្តង់ដារ។
* [`Ttl74173`](../../src/main/java/com/cburch/logisim/std/ttl/Ttl74173.java)៖ ឧទាហរណ៍រេជីស្ទ័រមានការបញ្ជា active-low និងច្រកចេញបីស្ថានភាព។
* [`Ttl7493Test`](../../src/test/java/com/cburch/logisim/std/ttl/Ttl7493Test.java)៖ ឧទាហរណ៍តេស្ត JUnit។

## កំណត់សមាសភាគ ##

ដាក់ថ្នាក់កូដក្នុង `com.cburch.logisim.std.ttl` ហើយពង្រីកពី [`AbstractTtlGate`](../../src/main/java/com/cburch/logisim/std/ttl/AbstractTtlGate.java)។

* កំណត់ `_ID` ថេរជាលេខឧបករណ៍ (ឧទាហរណ៍ `"7493"`)។
* បញ្ជូនលេខជើងរូបវន្ត (រាប់ពី 1) ទៅកាន់ constructor នៃ `AbstractTtlGate` និងបញ្ជាក់ជើង VCC/GND ប្រសិនបើខុសពីទីតាំងស្តង់ដារ។

## អនុវត្តការក្លែងធ្វើ និងការគូរ ##

អនុវត្តឥរិយាបថឌីជីថលក្នុង `propagateTtl(InstanceState)` ដោយប្រើ `state.setPort(port, value, delay)` និងរក្សាទុកស្ថានភាពក្នុង `InstanceData` (តាមរយៈ `InstanceState.getData()` / `setData()`) មិនមែនក្នុង field របស់ factory ទេ។

## ចុះបញ្ជី និងសរសេរឯកសារសមាសភាគ ##

1. បន្ថែម `FactoryDescription` ក្នុង [`TtlLibrary`](../../src/main/java/com/cburch/logisim/std/ttl/TtlLibrary.java)។
2. បន្ថែមសោ `TTL<device-number>` ក្នុង [`std.properties`](../../src/main/resources/resources/logisim/strings/std/std.properties) និង `std_km.properties`។
3. បន្ថែមការពិពណ៌នាទៅក្នុងទំព័រជំនួយ TTL (`src/main/resources/doc/km/html/libs/ttl/index.html`)។
4. បន្ថែមការកត់ត្រាការផ្លាស់ប្តូរក្នុង [`CHANGES.md`](../../CHANGES.md)។

## ការគាំទ្រ HDL ##

បញ្ជូន `null` ជា generator ប្រសិនបើមិនរួមបញ្ចូលការគាំទ្រ HDL។ ប្រសិនបើរួមបញ្ចូល សូមពិនិត្យ `checkForGatedClocks()` និង `clockPinIndex()` ឱ្យបានត្រឹមត្រូវ។

## សាកល្បងការអនុវត្ត ##

បង្កើតថ្នាក់តេស្តក្នុង `src/test/java/com/cburch/logisim/std/ttl` ដែលគ្របដណ្តប់លើលំដាប់ជើង, របៀប VCC/GND លាក់និងបង្ហាញ, តារាងពិត, និងស្ថានភាព `UNKNOWN`/`ERROR`។

## ផ្ទៀងផ្ទាត់ការផ្លាស់ប្តូរ ##

```bash
./gradlew test --tests com.cburch.logisim.std.ttl.Ttl7493Test
./gradlew compileJava checkstyleMain checkstyleTest
./gradlew check
```

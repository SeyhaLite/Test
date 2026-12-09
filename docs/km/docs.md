[![Logisim-evolution](../img/logisim-evolution-logo.png)](https://github.com/logisim-evolution/logisim-evolution)

---

# ព័ត៌មានបន្ថែម #

* [« ត្រឡប់ក្រោយ](../../README_km.md)
* **ព័ត៌មានបន្ថែម**
  * [ដែនកំណត់](#ដែនកំណត់)
  * [ប្រវត្តិរបស់ Logisim](#ប្រវត្តិគម្រោង)
  * [ឯកសារខាងក្រៅ](#ឯកសារខាងក្រៅ)
  * [ការគាំទ្រឯកសារចាស់](#ការគាំទ្រឯកសារចាស់)
  * [ការបកប្រែភាសា](#ការបកប្រែភាសា)
  * [កម្មវិធីជំនួសផ្សេងទៀត](#កម្មវិធីជំនួស)

---

## ដែនកំណត់ ##

ទោះបីជា `Logisim-evolution` ស័ក្តិសមសម្រាប់គម្រោងសៀគ្វីឌីជីថលភាគច្រើនក៏ដោយ អ្នកគួរដឹងអំពីដែនកំណត់សំខាន់ៗដូចខាងក្រោម៖

* ជើងទ្វេទិស (Bidirectional pins) មិនទាន់ត្រូវបានគាំទ្រដោយម៉ាស៊ីនក្លែងធ្វើបច្ចុប្បន្នទេ។
* តាមលំនាំដើម ធាតុអង្គចងចាំត្រូវបានកំណត់ទៅ 0 នៅពេលការក្លែងធ្វើចាប់ផ្តើម។ អ្នកអាចផ្លាស់ប្តូរវាបាននៅក្នុងម៉ឺនុយ `គម្រោង -> ជម្រើស...` (`Project -> Options...`) ដោយជ្រើស `ធាតុអង្គចងចាំចាប់ផ្តើមក្នុងស្ថានភាពមិនស្គាល់/ចៃដន្យ`។
* ត្រង់ស៊ីស្ទ័រមានការក្លែងធ្វើឌីជីថលសាមញ្ញ ដែលរចនាឡើងជាចម្បងសម្រាប់បង្ហាញពីរបៀបបង្កើតទ្វារតក្កវិទ្យាប៉ុណ្ណោះ។

## ប្រវត្តិគម្រោង ##

Logisim គឺជាឧបករណ៍អប់រំសម្រាប់រចនា និងក្លែងធ្វើសៀគ្វីតក្កវិទ្យាឌីជីថល ដែលបង្កើតដំបូងដោយ [បណ្ឌិត Carl Burch](http://www.cburch.com/logisim/) រហូតដល់ឆ្នាំ 2011។
ក្រោយមក ក្រុមសាកលវិទ្យាល័យវិទ្យាសាស្ត្រអនុវត្តនៅប្រទេសស្វីស ([BFH](http://www.bfh.ch), [HEPIA](http://hepia.hesge.ch), [HEIG-VD](http://www.heig-vd.ch)) បានបន្តអភិវឌ្ឍកំណែថ្មីក្រោមឈ្មោះ `Logisim-evolution` ដោយបន្ថែមមុខងារជាច្រើនដូចជា Chronogram, ការភ្ជាប់បន្ទះ FPGA, កុងសូល TCL/TK ជាដើម។

**យើងស្វាគមន៍ [ការចូលរួមចំណែក](developers.md#របៀបចូលរួមចំណែក) ពីសហគមន៍!**

## ឯកសារខាងក្រៅ ##

* សៀវភៅណែនាំ [Intro to Logisim ជាភាសាអង់គ្លេស](http://reds-data.heig-vd.ch/logisim-evolution/IntroToLogisimEnglish.pdf) ឬ [ជាភាសាបារាំង](http://reds-data.heig-vd.ch/logisim-evolution/tutoLogisim.pdf)។
* សៀវភៅសិក្សា [CIS221 Text](https://github.com/grself/CIS221_Text/raw/master/dl.pdf), [សៀវភៅអនុវត្ត](https://github.com/grself/CIS221_Lab_Manual/raw/master/dl_lab.pdf) និង [ឆានែល YouTube](http://bit.ly/2KLMcoc)។
* ឧទាហរណ៍សៀគ្វីសម្រាប់រៀនស្ថាបត្យកម្មកុំព្យូទ័រ៖ [Computer Organization in Logisim](https://github.com/mkayaalp/computer-organization-logisim)។

## ការគាំទ្រឯកសារចាស់ ##

យើងមិនអាចធានាភាពឆបគ្នា 100% ជាមួយឯកសារ Logisim ចាស់បុរាណទេ ព្រោះរូបរាងសមាសភាគមួយចំនួនបានផ្លាស់ប្តូរ។ អ្នកប្រហែលជាត្រូវកែសម្រួលសៀគ្វីបន្តិចបន្តួចនៅពេលបើកក្នុង `Logisim-evolution`។

# ការបកប្រែភាសា #

`Logisim-evolution` គាំទ្រភាសាច្រើន រួមទាំងភាសាខ្មែរ (`km`)។ ប្រសិនបើអ្នករកឃើញកំហុសក្នុងការបកប្រែ សូមជួយកែសម្រួលក្នុងឯកសារ `.properties` និងផ្ញើ Pull Request។

---

# កម្មវិធីជំនួស #

* [Digital](https://github.com/hneemann/Digital) បង្កើតដោយសាស្ត្រាចារ្យ Helmut Neemann។
* [Logisim-Evolution (Holy Cross Edition)](https://github.com/kevinawalsh/logisim-evolution)។
* [Logisim ដោយ Joseph Lawrance et al.](https://github.com/lawrancej/logisim)។
* [logisim-iitd](https://code.google.com/p/logisim-iitd)។
* [Logisim សម្រាប់វគ្គសិក្សា CS3410, Cornell University](http://www.cs.cornell.edu/courses/cs3410/2015sp/)។

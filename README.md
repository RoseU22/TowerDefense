# TowerDefense
Vienkārša torņu aizsardzības spēle, kas izveidota ar **Java** un **Swing (JFrame)**. 

---

## Kas spēlē ir
- Vairāki torņu veidi ar atšķirīgiem bojājumiem, ātrumu un darbības rādiusu.
- Dažādi ienaidnieki.
- Ienaidnieku waves, kas kļūst arvien grūtāki.
- Naudas sistēma.
- Dzīvību sistēma.
- Labākie rezultāti tiek saglabāti teksta failā.
- Sākuma izvēlne un spēles beigu ekrāns.

---

## Kā tas strādā
- `Timer` atjaunina spēli apmēram 60 reizes sekundē.
- Ienaidnieki seko ceļa punktu (*waypoints*) sarakstam.
- Torņi atrod tuvāko ienaidnieku savā rādiusā un šauj uz to.
- Trāpījumi tiek pārbaudīti pēc attāluma starp šāviņu un ienaidnieku.
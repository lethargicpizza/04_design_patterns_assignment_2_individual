# Inlämningsrapport

Information

- **OBS!!!** Ändra absolut inte på rubrikerna i denna fil!!!!
- Skriv utförligt så er reflektioner blir tydliga så att det går att bilda sig en uppfattning om hur ni tänker och er motiveringar till val ni gör mm.

## Inledning

### Beskriv kort ditt Adventure Awaits-projekt och din betygsambition (G/VG/Bonus)

Adventure Awaits är ett klassiskt konsolprogram där man som hjälte slåss med olika monster för att skaffa vapen-uppgraderingar och samla poäng. Dessa poäng gör att man sedan når nya nivåer och när den 10e nivån har nåtts har man vunnit spelet. Jag satsar på VG.

--- Skriv ovanför och ta inte bort denna raden ---

### Vilka SOLID-brott identifierade du i den ursprungliga kodbasen?

Shop-klassen var stor och hade alldeles för många uppgifter, vilket är brott mot SRP. Dessutom var det svårt att lägga till nya funktioner utan att behöva lägga till omfattande kod-fragment, det bröt mot OCP. Detsamma gäller vapen-systemet, nu är det utbyggt så möjligheterna att bygga ut det har blivit allt större.  
GameEngine var en stor klass och gjorde alldeles för mycket jobb, därför har jag skrivit om en del kod och förenklat.  
På flera ställen gjordes det mycket hårdkodade utskrifter, dessa är nu samlade i en och samma klass. Dessa är lösta med Observer.
I hela projektet fanns det magic numbers lite här och var, det är inte OK, eftersom hårdkodade värden inte säger så mycket för någon annan som ska lära koden. Men nu har dessa värden fått tydliga namn genom att deklareras som konstanter.

--- Skriv ovanför och ta inte bort denna raden ---

## Planering och genomförande

### Hur planerade du implementationen av designmönstren (Command, Decorator, Observer)?

* Någon "planering" har jag aldrig haft, jag har istället använt befintlig kod och identifierat problemen
* När man ser ett problem måste man göra en avvägning och se vilket designmönster som passar bäst
* Man ska vara väldigt försiktig med hur man ändrar befintlig kod, det gäller att testa många gånger innan man ger sig på något större
* Stegvis refaktorering - ingen ny funktionalitet utan stegvisa undersökningar av befintlig kod innan man fattar beslut om ifall den är värd att röra
* Gör en commit per logisk ändring och säkerställ alltid att inget annat slutat fungera efter att man har gjort förändringen, då blir det inte lika mycket att felsöka när man jobbar med nästa logiska ändring.
* Testa ofta

--- Skriv ovanför och ta inte bort denna raden ---

## Utmaningar och lösningar

### Vilka tekniska utmaningar mötte du vid implementation av designmönstren och refaktorering av legacy-kod?

* Även om mycket justerades på genomgången fanns det en hel del kvar att undersöka. Det fanns oanvända metoder som man lika gärna kunde ta bort.
* Det krävdes omfattande refaktorering eftersom vissa klasser var större än vad de borde och kodbasen var relativt stor. Man kommer inte ifrån att man måste lägga upp fler klasser/filer vid en sån här refaktorering.
* Jag upplevde att uppgiften blev mer omfattande och komplex än vad våra nuvarande kunskaper riktigt matchar i skrivande stund, vilket gjorde arbetet utmanande.

--- Skriv ovanför och ta inte bort denna raden ---

### Hur löste du integrationen mellan de olika designmönstren (t.ex. Shop Commands + Weapon Decorators)?

* ShopCommand skapades som ett interface, därefter fick varje Command en egen klass som implementerade ShopCommand.
* Ingen hårdkodning av meny-alternativen i Shop, relevant information tas fram från en List. Eftersom alla klasser/Command implementerade ett interface räcker det med ett anrop och det kunde ersätta hela switch-satsen.
* Varje Enchantment fick varsin klass som ärver från den abstrakta klassen WeaponDecorator

--- Skriv ovanför och ta inte bort denna raden ---

## Reflektion och utvärdering

### Vad lärde du dig om designmönster och SOLID-principer genom denna uppgift?

Jag har upplevt hurpass förvånas värt bra dessa principer är. Tidigare har jag bara skrivit enklare program, men nu handlar det om att anpassa projektet så att det blir någonting större. Visst, det blir kanske fler klasser nu, men mycket blir vunnet i framtiden  när man slipper gå in i befintlig kod och skriva nya static-metoder och hårdkoda nya värden. Man ska aldrig försöka "överanvända AI" när man ska göra ingrepp i en befintlig kodbas, det kan bli felaktiga lösningar som inte stämmer överrens med ursprungliga programmet om man litar på GPT fullt ut. Vilket kan leda till att det blir mycket buggar eller att hela projektet blir kvaddat. Det är trotsallt en själv som fattar besluten och bär ansvaret för koden.

--- Skriv ovanför och ta inte bort denna raden ---

### Vad skulle du göra annorlunda om du fick göra om uppgiften, och hur kan du använda dessa erfarenheter i framtida projekt?

Jag har fått en mycket bättre förståelse till varför designmönster behövs och lärt mig att det löser problem med kod som är svårt för någon annan att kunna tolka utan att göra gissningar. Nu har jag också fått ännu mer erfarenhet att förbättra befintlig kodbas och att refaktorering är någonting man gör **stegvis**, för att inte något annat ska sluta fungera och det blir svåröverskådligt om man får problem senare.  

--- Skriv ovanför och ta inte bort denna raden ---
